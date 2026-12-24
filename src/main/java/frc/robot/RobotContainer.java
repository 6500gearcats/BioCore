package frc.robot;

import static org.wpilib.units.Units.MetersPerSecond;
import static frc.robot.subsystems.DriveConstants.DRIVER_DEADBAND;
import static frc.robot.subsystems.DriveConstants.MAX_ANGULAR_RATE;
import static frc.robot.subsystems.DriveConstants.SNURBO_SCALE;
import static frc.robot.subsystems.vision.VisionConstants.*;

import com.ctre.phoenix6.swerve.SwerveModule.DriveRequestType;
import com.ctre.phoenix6.swerve.SwerveRequest;
import org.wpilib.math.util.MathUtil;
import org.wpilib.driverstation.RobotState;
import org.wpilib.framework.RobotBase;
import org.wpilib.command2.Command;
import org.wpilib.command2.button.CommandXboxController;
import org.wpilib.command2.button.RobotModeTriggers;
import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.vision.Vision;
import frc.robot.subsystems.vision.VisionIO;
import frc.robot.subsystems.vision.photonvision.PhotonVisionIO;
import frc.robot.subsystems.vision.photonvision.PhotonVisionSimIO;

public class RobotContainer {
  private final CommandSwerveDrivetrain drivetrain = TunerConstants.createDrivetrain();
  private final CommandXboxController driver = new CommandXboxController(Constants.OIConstants.kDriverControllerPort);
  private final double maxSpeed = TunerConstants.kSpeedAt12Volts.in(MetersPerSecond);
  private final SwerveRequest.FieldCentric drive = new SwerveRequest.FieldCentric()
      .withDriveRequestType(DriveRequestType.OpenLoopVoltage)
      .withDeadband(maxSpeed * DRIVER_DEADBAND)
      .withRotationalDeadband(MAX_ANGULAR_RATE * DRIVER_DEADBAND);
  private final SwerveRequest.Idle idle = new SwerveRequest.Idle();

  public RobotContainer() {
    Vision vision = new Vision(drivetrain.getKinematics(), drivetrain.rotationSupplier(), drivetrain.modulePositionsSupplier(),
        drivetrain.poseSupplier(), createCameras(ENABLE_VISION));
    drivetrain.configureAutoBuilder(vision::getEstimatedPose, vision::resetVisionPose);
    drivetrain.registerTelemetry(new Telemetry(maxSpeed)::telemeterize);
    drivetrain.setDefaultCommand(drivetrain.applyRequest(() -> driverRequest(RobotState.isTeleopEnabled(),
        driver.getController().getRightBumperButton(), driver.getLeftY(), driver.getLeftX(), driver.getRightX(), maxSpeed, drive, idle)));
    RobotModeTriggers.disabled().whileTrue(drivetrain.applyRequest(() -> idle).ignoringDisable(true));
    bindHeadingReset(driver, drivetrain.runOnce(this::resetHeading));
  }

  static void bindHeadingReset(CommandXboxController controller, Command reset) {
    controller.menu().and(RobotState::isTeleopEnabled).onTrue(reset);
  }

  void resetHeading() {
    drivetrain.seedFieldCentric();
  }

  static SwerveRequest driverRequest(boolean teleop, boolean snurbo, double forward, double strafe, double turn,
      double maxSpeed, SwerveRequest.FieldCentric drive, SwerveRequest.Idle idle) {
    if (!teleop) {
      return idle;
    }
    double scale = snurbo ? SNURBO_SCALE : 1.0;
    return drive.withVelocityX(MathUtil.applyDeadband(-forward, DRIVER_DEADBAND) * maxSpeed * scale)
        .withVelocityY(MathUtil.applyDeadband(-strafe, DRIVER_DEADBAND) * maxSpeed * scale)
        .withRotationalRate(MathUtil.applyDeadband(-turn, DRIVER_DEADBAND) * MAX_ANGULAR_RATE * scale);
  }

  static VisionIO[] createCameras(boolean enabled) {
    if (!enabled) {
      return new VisionIO[0];
    }
    if (RobotBase.isSimulation()) {
      return new VisionIO[] {new PhotonVisionSimIO("photonvision", true, simulationProperties(),
          SIM_POSITION, SIM_ROTATION)};
    }
    return new VisionIO[] {
        new PhotonVisionIO(RIGHT_CAM_NAME, true, RIGHT_CAM_POSITION, RIGHT_CAM_ROTATION),
        new PhotonVisionIO(BACK_RIGHT_NAME, true, BACK_RIGHT_POSITION, BACK_RIGHT_ROTATION),
        new PhotonVisionIO(BACK_LEFT_NAME, true, BACK_LEFT_POSITION, BACK_LEFT_ROTATION),
        new PhotonVisionIO(LEFT_CAM_NAME, true, LEFT_CAM_POSITION, LEFT_CAM_ROTATION)
    };
  }
}
