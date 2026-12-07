// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.turret;

import java.util.OptionalDouble;

import frc.robot.Constants;

import com.ctre.phoenix6.configs.FeedbackConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.ControlRequest;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import org.wpilib.system.Timer;
import frc.robot.utility.Dashboard;
import org.wpilib.command2.SubsystemBase;
import frc.robot.RobotStateMachine;
import frc.robot.utility.RangeFinder;

/**
 * Flywheel subsystem that controls the shooter motors.
 */
public class Flywheel extends SubsystemBase {
  /** Creates a new Turret. */
  TalonFX m_topMotor = new TalonFX(FlywheelConstants.kShooterMotorTopID, Constants.MECHANISM_CAN_BUS);
  VelocityVoltage m_request = new VelocityVoltage(0).withSlot(0);
  public boolean snurboEnable = false;
  public double speedModifier = 1;
  private double speedMultiplier = 0;
  public double rotationMultiplier = 0;
  private double reqSpeed;
  private double speedWithinToleranceSince = -1;
  private OptionalDouble manualSpeedOverride = OptionalDouble.empty();
  private boolean speedStable = false;

  TalonFX m_bottomMotor = new TalonFX(FlywheelConstants.kShooterMotorBottomID, Constants.MECHANISM_CAN_BUS);
  private RobotStateMachine robotStateMachine;

  TalonFXConfiguration talonFXConfigs;

  // TODO: Add a constant Spin to the motors to not have to fight static friction

  public Flywheel(RobotStateMachine robotStateMachine) {
    this.robotStateMachine = robotStateMachine;
    talonFXConfigs = new TalonFXConfiguration().withFeedback(new FeedbackConfigs().withSensorToMechanismRatio(FlywheelConstants.SENSOR_RATIO))
        .withMotorOutput(new MotorOutputConfigs().withInverted(InvertedValue.Clockwise_Positive));

    // // set slot 0 gains
    var slot0Configs = talonFXConfigs.Slot0;
    slot0Configs.kS = FlywheelConstants.slot0_kS; // Add 0.25 V output to overcome static friction
    slot0Configs.kV = FlywheelConstants.slot0_kV; // A velocity target of 1 rps results in 0.12 V output
    slot0Configs.kA = FlywheelConstants.slot0_kA; // An acceleration of 1 rps/s requires 0.01 V output
    slot0Configs.kP = FlywheelConstants.slot0_kP; // A position error of 2.5 rotations results in 12 V output
    slot0Configs.kI = FlywheelConstants.slot0_kI; // no output for integrated error
    slot0Configs.kD = FlywheelConstants.slot0_kD;

    m_topMotor.getConfigurator().apply(talonFXConfigs);
    m_bottomMotor.getConfigurator().apply(talonFXConfigs);
    m_bottomMotor.setControl(new Follower(FlywheelConstants.kShooterMotorTopID, MotorAlignmentValue.Aligned));
  }

  @Override
  public void periodic() {
    RobotStateMachine.ShotSolution shotSolution = robotStateMachine.getShotSolution();

    if (snurboEnable) {
      speedModifier = 0.15;
    } else {
      speedModifier = 1.0;
    }
    if (!robotStateMachine.isFacingHub()) {
      rotationMultiplier = 2;
    } else {
      rotationMultiplier = 0;
    }

    if (manualSpeedOverride.isPresent()) {
      setSpeed(manualSpeedOverride.getAsDouble());
    } else if (robotStateMachine.isActive() /*
                                      * && robotStateMachine.checkZone() ==
                                      * FieldZone.ALLIANCE
                                      */) {

      if (shotSolution.getDistance() > 0.0) {
        setSpeed(shotSolution.getFlywheelSpeed());
      }
    }
    updateSpeedReadiness();

    // if (m_loop == 20){
      // m_loop = 0;
      Dashboard.putNumber("Left Motor Speed", m_topMotor.getVelocity().getValueAsDouble());
      Dashboard.putNumber("Shot Multiplier", speedMultiplier);
      Dashboard.putNumber("Rotation Multiplier", rotationMultiplier);

      Dashboard.putBoolean("Up to Speed", isUpToSpeed());
      Dashboard.putNumber("reqSpeed", reqSpeed);
      Dashboard.putBoolean("Flywheel Manual Override", manualSpeedOverride.isPresent());
      Dashboard.putNumber("actSpeed", getSpeed());
      Dashboard.putBoolean("isUnderTrench", robotStateMachine.underTrench());
      Dashboard.putNumber("rot new testing", robotStateMachine.getConvertedTurretPosition());
      Dashboard.putNumber("rot adder",
          RangeFinder.getRotAdder(robotStateMachine.getConvertedTurretPosition()));
      Dashboard.putNumber("rot old testing", robotStateMachine.getTurretPose().getRotation().getDegrees());
    // }
    // m_loop++;
    // This method will be called once per scheduler run
  }

  /** Selects an exact speed in RPS until manual mode is cleared. */
  public void setManualSpeed(double speed) {
    manualSpeedOverride = OptionalDouble.of(speed);
    setSpeed(speed);
  }

  public void setManualSpeedIncrement(double increment) {
    double newSpeed = manualSpeedOverride.orElse(getReqSpeed()) + increment;
    manualSpeedOverride = OptionalDouble.of(newSpeed);
    setSpeed(newSpeed);
  }

  public void clearManualSpeed() {
    manualSpeedOverride = OptionalDouble.empty();
  }

  public void setSpeed(double speed) {
    // Stop requests still take effect even when a manual preset is selected.
    double speedValue = 0;
    if (speed > 0) {
      if (manualSpeedOverride.isPresent()) {
        speed = manualSpeedOverride.getAsDouble();
        speedValue = speed;
      } else {
        speedValue = speed + RangeFinder.getRotAdder(robotStateMachine.getConvertedTurretPosition());
//                + (2 * speedMultiplier)
//            + RangeFinder.getRotAdder(robotStateMachine.getConvertedTurretPosition());
        //  if (robotStateMachine.underTrench()) {
        //   double trenchCorr = robotStateMachine.ductTapeCorrection ? 4 : 0;
            //speedValue = speedValue + 10;
            // 6 + (2 * speedMultiplier) + rotationMultiplier + trenchCorr;
        //  }
      }
    }
    reqSpeed = speedValue;
    Dashboard.putNumber("flywheel initial speed", speed);
    Dashboard.putNumber("flywheel new speed", speedValue);
    m_topMotor.setControl(m_request.withVelocity(speedValue));
  }

  /*
   * Gets Speed in RPS
   */
  public double getSpeed() {
    return m_topMotor.getVelocity().getValueAsDouble();
  }

  public double getReqSpeed() {
    return reqSpeed;
  }

  public boolean isUpToSpeed() {
    return speedStable;
  }

  private void updateSpeedReadiness() {
    double speedError = Math.abs(reqSpeed - getSpeed());
    if (speedError <= FlywheelConstants.SPEED_TOLERANCE_RPS) {
      if (speedWithinToleranceSince < 0) {
        speedWithinToleranceSince = Timer.getTimestamp();
      }
      speedStable = Timer.getTimestamp() - speedWithinToleranceSince >= FlywheelConstants.SPEED_STABLE_TIME_SECONDS;
    } else {
      speedWithinToleranceSince = -1;
      speedStable = false;
    }

    // Force for testing
    speedStable = true;
  }

  public void stopMotor() {
    m_topMotor.setThrottle(0);
    m_bottomMotor.setThrottle(0);
  }

  public void incrementMultiplierUp() {
    speedMultiplier++;
  }

  public void incrementMultiplierDown() {
    speedMultiplier--;
  }

  public void setControl(ControlRequest req) {
    m_topMotor.setControl(req);
    // m_motor2.setControl(req);
  }

  public void updateMotorConfigs() {
    // var slot = talonFXConfigs.Slot0;
    // slot.kV = Dashboard.getNumber("shooter kV", 0);
    // slot.kA = Dashboard.getNumber("shooter kA", 0);
    // slot.kP = Dashboard.getNumber("shooter kP", 0);
    // slot.kI = Dashboard.getNumber("shooter kI", 0);
    // slot.kD = Dashboard.getNumber("shooter kD", 0);
    // m_motor.getConfigurator().apply(slot);
  }
}
