package frc.robot.subsystems.vision;

import org.wpilib.fields.Field;
import org.wpilib.fields.Fields;
import org.wpilib.math.linalg.Matrix;
import org.wpilib.math.linalg.VecBuilder;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Rotation3d;
import org.wpilib.math.geometry.Translation3d;
import org.wpilib.math.numbers.N1;
import org.wpilib.math.numbers.N3;
import org.wpilib.math.util.UnitConversions;
import org.photonvision.simulation.SimCameraProperties;

public final class VisionConstants {
  public static final boolean ENABLE_VISION = false;
  private VisionConstants() {}

  // The layout of the AprilTags on the field
  public static final Field kTagLayout = Fields.FRC_2026_REBUILT_WELDED.loadField();

  // The standard deviations of our vision estimated poses, which affect
  // correction rate
  // ! (Fake values. Experiment and determine estimation noise on an actual
  // robot.)
  public static final Matrix<N3, N1> kSingleTagStdDevs = VecBuilder.fill(.5, .5, UnitConversions.degreesToRadians(20));
  public static final Matrix<N3, N1> kMultiTagStdDevs = VecBuilder.fill(.5, .5, UnitConversions.degreesToRadians(5));

  public static final String LEFT_CAM_NAME = "left";
  public static final Translation3d LEFT_CAM_POSITION = new Translation3d(-0.2984, 0.3175, 0.3175);
  public static final Rotation3d LEFT_CAM_ROTATION = new Rotation3d(0.0, -Math.PI / 12, Math.PI / 2);
  public static final String BACK_LEFT_NAME = "back_left";
  public static final Translation3d BACK_LEFT_POSITION = new Translation3d(-0.31115, 0.266, 0.3937);
  public static final Rotation3d BACK_LEFT_ROTATION = new Rotation3d(0.0, -Math.PI / 12, Math.PI);
  public static final String BACK_RIGHT_NAME = "back_right";
  public static final Translation3d BACK_RIGHT_POSITION = new Translation3d(-0.31115, -0.1524, 0.3937);
  public static final Rotation3d BACK_RIGHT_ROTATION = new Rotation3d(0.0, -Math.PI / 12, Math.PI);
  public static final String RIGHT_CAM_NAME = "right";
  public static final Translation3d RIGHT_CAM_POSITION = new Translation3d(-0.2984, -0.19685, 0.3175);
  public static final Rotation3d RIGHT_CAM_ROTATION = new Rotation3d(0.0, -Math.PI / 12, -Math.PI / 2);
  public static final Translation3d SIM_POSITION = new Translation3d(0.1, 0, 0.5);
  public static final Rotation3d SIM_ROTATION = new Rotation3d(0, Math.toRadians(-15), 0);

  public static SimCameraProperties simulationProperties() {
    var properties = new SimCameraProperties();
    properties.setCalibration(640, 480, Rotation2d.fromDegrees(100));
    properties.setCalibError(0.25, 0.08);
    properties.setFPS(60);
    properties.setAvgLatencyMs(35);
    properties.setLatencyStdDevMs(5);
    return properties;
  }
}
