package frc.robot;

import frc.robot.subsystems.vision.VisionConstants;
import com.ctre.phoenix6.SignalLogger;
import org.wpilib.net.PortForwarder;
import org.wpilib.system.DataLogManager;
import org.wpilib.framework.TimedRobot;
import org.wpilib.command2.CommandScheduler;

public class Robot extends TimedRobot {
  private final RobotContainer container;

  public Robot() {
    DataLogManager.start();
    if (isReal()) {
      SignalLogger.setPath(DataLogManager.getLogDir());
    }
    container = new RobotContainer();
    if (VisionConstants.ENABLE_VISION) {
      PortForwarder.add(5800, "photonvision.local", 5800);
    }
    SignalLogger.start();
  }

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();
  }

  @Override
  public void autonomousStart() {
    container.resetHeading();
  }

  @Override
  public void utilityStart() {
    CommandScheduler.getInstance().cancelAll();
  }
}
