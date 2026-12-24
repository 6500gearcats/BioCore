package frc.robot;

import frc.robot.generated.TunerConstants;

import static org.junit.jupiter.api.Assertions.*;

import org.wpilib.command2.button.CommandXboxController;
import org.wpilib.simulation.XboxControllerSim;
import java.util.concurrent.atomic.AtomicInteger;
import org.wpilib.command2.Commands;
import com.ctre.phoenix6.swerve.SwerveRequest;
import org.wpilib.hardware.hal.HAL;
import org.wpilib.hardware.hal.RobotMode;
import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.kinematics.SwerveModulePosition;
import org.wpilib.driverstation.RobotState;
import com.ctre.phoenix6.swerve.SwerveModuleConstants.DriveMotorArrangement;
import com.ctre.phoenix6.swerve.SwerveModuleConstants.SteerFeedbackType;
import com.ctre.phoenix6.swerve.SwerveModuleConstants.SteerMotorArrangement;
import org.wpilib.simulation.DriverStationSim;
import org.wpilib.command2.CommandScheduler;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.math.kinematics.SwerveDriveKinematics;
import org.wpilib.system.Timer;
import org.wpilib.telemetry.DiscardTelemetryBackend;
import org.wpilib.telemetry.TelemetryRegistry;
import java.util.Optional;
import frc.robot.subsystems.vision.PoseEstimate;
import frc.robot.subsystems.vision.Vision;
import frc.robot.subsystems.vision.VisionEstimate;
import frc.robot.subsystems.vision.VisionIO;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class BaselineTest {
  private static SwerveDriveKinematics testKinematics() {
    return new SwerveDriveKinematics(new Translation2d(.3, .3), new Translation2d(.3, -.3),
        new Translation2d(-.3, .3), new Translation2d(-.3, -.3));
  }

  @Test
  void trogdorUsesCalibratedModulesAndPigeon() {
    assertEquals(30, TunerConstants.DrivetrainConstants.PigeonId);
    var modules = java.util.List.of(TunerConstants.FrontLeft, TunerConstants.FrontRight,
        TunerConstants.BackLeft, TunerConstants.BackRight);
    double[] offsets = {0.0810546875, 0.03759765625, 0.21826171875, 0.080322265625};
    int[] driveIds = {3, 0, 2, 1};
    for (int i = 0; i < modules.size(); i++) {
      var module = modules.get(i);
      assertEquals(SteerFeedbackType.FusedCANcoder, module.FeedbackSource);
      assertEquals(DriveMotorArrangement.TalonFX_Integrated_KrakenX60, module.DriveMotorType);
      assertEquals(SteerMotorArrangement.TalonFX_Integrated_KrakenX44, module.SteerMotorType);
      assertEquals(driveIds[i], module.DriveMotorId);
      assertEquals(driveIds[i] + 4, module.SteerMotorId);
      assertEquals(driveIds[i] + 8, module.EncoderId);
      assertEquals(offsets[i], module.EncoderOffset, 1e-10);
      assertEquals(i < 2 ? 0.276225 : -0.276225, module.LocationX, 1e-9);
      assertEquals(i % 2 == 0 ? 0.276225 : -0.276225, module.LocationY, 1e-9);
    }
  }

  @Test
  void snurboScalesTranslationAndTurnOnlyWhileHeld() {
    var drive = new SwerveRequest.FieldCentric();
    var idle = new SwerveRequest.Idle();
    for (boolean held : new boolean[] {false, true, false}) {
      RobotContainer.driverRequest(true, held, -1, 1, -1, 4, drive, idle);
      double scale = held ? 0.15 : 1;
      assertEquals(4 * scale, drive.VelocityX, 1e-9);
      assertEquals(-4 * scale, drive.VelocityY, 1e-9);
      assertEquals(1.5 * Math.PI * scale, drive.RotationalRate, 1e-9);
    }
    assertSame(idle, RobotContainer.driverRequest(false, true, -1, 1, -1, 4, drive, idle));
  }

  @BeforeAll
  static void initializeHal() {
    assertTrue(HAL.initialize());
    RobotState.observeUserProgramStarting();
    TelemetryRegistry.registerBackend("", new DiscardTelemetryBackend());
  }

  @Test
  void heldStickOnlyDrivesInEnabledTeleop() {
    var idle = new SwerveRequest.Idle();
    var drive = new SwerveRequest.FieldCentric();
    try {
      DriverStationSim.setDsAttached(true);
      for (int mode = 0; mode < 3; mode++) {
        DriverStationSim.setEnabled(mode != 0);
        DriverStationSim.setRobotMode(mode == 1 ? RobotMode.AUTONOMOUS : RobotMode.TELEOPERATED);
        DriverStationSim.notifyNewData();
        var output = RobotContainer.driverRequest(RobotState.isTeleopEnabled(), false,
            -1, 1, 0.05, 4, drive, idle);
        assertSame(mode == 2 ? drive : idle, output);
      }
      assertEquals(4, drive.VelocityX);
      assertEquals(-4, drive.VelocityY);
      assertEquals(0, drive.RotationalRate);
    } finally {
      DriverStationSim.resetData();
      DriverStationSim.notifyNewData();
    }
  }

  @Test
  void startButtonResetsHeadingInTeleop() {
    var scheduler = CommandScheduler.getInstance();
    var controller = new CommandXboxController(0);
    var simulatedController = new XboxControllerSim(controller.getController());
    var resets = new AtomicInteger();
    RobotContainer.bindHeadingReset(controller,
        Commands.runOnce(resets::incrementAndGet));
    try {
      DriverStationSim.setDsAttached(true);
      DriverStationSim.setEnabled(true);
      DriverStationSim.setRobotMode(RobotMode.AUTONOMOUS);
      simulatedController.setMenuButton(true);
      DriverStationSim.notifyNewData();
      scheduler.run();
      assertEquals(0, resets.get());
      simulatedController.setMenuButton(false);
      DriverStationSim.setRobotMode(RobotMode.TELEOPERATED);
      DriverStationSim.notifyNewData();
      scheduler.run();
      simulatedController.setMenuButton(true);
      DriverStationSim.notifyNewData();
      scheduler.run();
      assertEquals(1, resets.get());
    } finally {
      scheduler.getDefaultButtonLoop().clear();
      DriverStationSim.resetData();
      DriverStationSim.notifyNewData();
    }
  }

  @Test
  void wheelOdometryContinuesFromResetPoseWithoutCameraFrames() {
    var wheels = new SwerveModulePosition[4];
    for (int i = 0; i < wheels.length; i++) {
      wheels[i] = new SwerveModulePosition();
    }
    var cameras = RobotContainer.createCameras(false);
    assertEquals(0, cameras.length);
    var vision = new Vision(testKinematics(), () -> Rotation2d.ZERO, () -> wheels, Pose2d::new, cameras);
    try {
      var start = new Pose2d(3, 4, Rotation2d.CCW_90DEG);
      vision.resetVisionPose(start);
      assertEquals(start, vision.getEstimatedPose());
      for (var wheel : wheels) {
        wheel.distance = 1;
      }
      vision.periodic();
      assertEquals(3, vision.getEstimatedPose().getX(), 1e-6);
      assertEquals(5, vision.getEstimatedPose().getY(), 1e-6);
    } finally {
      CommandScheduler.getInstance().unregisterSubsystem(vision);
    }
  }

  @Test
  void timestampedCameraObservationCorrectsPoseAndOdometryContinues() {
    var camera = new TestCamera();
    var wheels = new SwerveModulePosition[4];
    java.util.Arrays.setAll(wheels, i -> new SwerveModulePosition());
    var vision = new Vision(testKinematics(), () -> Rotation2d.ZERO, () -> wheels, Pose2d::new, camera);
    try {
      vision.periodic();
      var observation = new PoseEstimate();
      observation.pose = new Pose2d(2, 0, Rotation2d.ZERO);
      observation.timestampSeconds = Timer.getTimestamp();
      camera.nextEstimate = Optional.of(new VisionEstimate(observation));
      vision.periodic();
      double correctedX = vision.getEstimatedPose().getX();
      assertTrue(correctedX > 0 && correctedX < 2);
      for (var wheel : wheels) {
        wheel.distance = 1;
      }
      vision.periodic();
      assertEquals(correctedX + 1, vision.getEstimatedPose().getX(), 1e-6);
      assertEquals(vision.getEstimatedPose(), vision.m_field.getRobotPose());
      assertEquals(Pose2d.ZERO, vision.m_field.getObject("Simulated drivetrain").getPose());
    } finally {
      CommandScheduler.getInstance().unregisterSubsystem(vision);
    }
  }

  private static final class TestCamera implements VisionIO {
    Optional<VisionEstimate> nextEstimate = Optional.empty();

    public Optional<VisionEstimate> getVisionEst() {
      var result = nextEstimate;
      nextEstimate = Optional.empty();
      return result;
    }

    public String getName() { return "test"; }
    public boolean isConnected() { return true; }
    public boolean forPoseEstimation() { return true; }
    public boolean hasTargets() { return false; }
    public boolean hasChossenTarget(int id) { return false; }
    public double getBestYaw() { return 0; }
    public double getBestPitch() { return 0; }
    public double getBestRange() { return 0; }
    public double getChosenTargetYaw(int id) { return 0; }
    public double getChosenTargetPitch(int id) { return 0; }
    public double getChosenTargetSkew(int id) { return 0; }
    public double getChosenTargetRange(int id) { return 0; }
  }
}
