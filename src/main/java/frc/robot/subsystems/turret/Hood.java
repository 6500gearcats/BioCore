// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.turret;

import frc.robot.Constants;

import com.ctre.phoenix6.configs.CANcoderConfiguration;
import com.ctre.phoenix6.configs.MagnetSensorConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.SensorDirectionValue;

import org.wpilib.math.util.MathUtil;
import org.wpilib.driverstation.MatchState;
import org.wpilib.driverstation.RobotState;
import org.wpilib.driverstation.Alliance;
import org.wpilib.driverstation.MatchType;
import org.wpilib.driverstation.DriverStationErrors;
import frc.robot.utility.Dashboard;
import org.wpilib.command2.SubsystemBase;
import frc.robot.RobotStateMachine;

import com.ctre.phoenix6.configs.FeedbackConfigs;
import com.ctre.phoenix6.configs.SoftwareLimitSwitchConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.signals.FeedbackSensorSourceValue;

/** Controls the turret hood and reports its absolute angle sensor. */
public class Hood extends SubsystemBase {
  private final TalonFX m_motor = new TalonFX(HoodConstants.kTurretHoodID, Constants.MECHANISM_CAN_BUS);
  private final CANcoder m_encoder = new CANcoder(HoodConstants.kTurretHoodEncoderID, Constants.MECHANISM_CAN_BUS);
  private double m_commandedSpeed = 0.0;
  private double targetPosition = 0.0;
  private RobotStateMachine robotStateMachine;

  private final PositionVoltage positionRequest = new PositionVoltage(0).withSlot(0);
  public Hood(RobotStateMachine robotStateMachine) {
    this.robotStateMachine = robotStateMachine;

    CANcoderConfiguration encoderConfig = new CANcoderConfiguration()
        .withMagnetSensor(new MagnetSensorConfigs()
            .withSensorDirection(SensorDirectionValue.Clockwise_Positive)
            .withAbsoluteSensorDiscontinuityPoint(
                HoodConstants.kHoodEncoderDiscontinuityPointRotations)
            .withMagnetOffset(-HoodConstants.kHoodEncoderZeroRotations));
    m_encoder.getConfigurator().apply(encoderConfig);

    TalonFXConfiguration motorConfig = new TalonFXConfiguration()
            .withFeedback(new FeedbackConfigs()
                    .withFeedbackRemoteSensorID(HoodConstants.kTurretHoodEncoderID)
                    .withFeedbackSensorSource(FeedbackSensorSourceValue.RemoteCANcoder)
                    // The CANcoder is directly measuring the hood mechanism.
                    .withSensorToMechanismRatio(HoodConstants.SENSOR_RATIO))
            .withSoftwareLimitSwitch(new SoftwareLimitSwitchConfigs()
                    .withForwardSoftLimitEnable(true)
                    .withForwardSoftLimitThreshold(
                            HoodConstants.kHoodMaxPositionRotations)
                    .withReverseSoftLimitEnable(true)
                    .withReverseSoftLimitThreshold(
                            HoodConstants.kHoodMinPositionRotations)
//                            ).withSlot0(new Slot0Configs().withKS(1.0).withKP(1.0));
                            ).withSlot0(new Slot0Configs().withKS(HoodConstants.STATIC_GAIN).withKV(HoodConstants.VELOCITY_GAIN).withKP(HoodConstants.POSITION_GAIN));
    m_motor.getConfigurator().apply(motorConfig);

    // Seed motor feedback and the first target from the calibrated absolute angle.
    var absolutePositionSignal = m_encoder.getAbsolutePosition().waitForUpdate(0.5);
    if (absolutePositionSignal.getStatus().isOK()) {
      targetPosition = absolutePositionSignal.getValueAsDouble();
      m_motor.setPosition(targetPosition);
    } else {
      targetPosition = m_motor.getPosition().getValueAsDouble();
      DriverStationErrors.reportError("Failed to initialize hood position from absolute encoder: "
          + absolutePositionSignal.getStatus(), false);
    }
  }

  @Override
  public void periodic() {
    RobotStateMachine.ShotSolution shotSolution = robotStateMachine.getShotSolution();

    var positionSignal = m_encoder.getAbsolutePosition();
    double absolutePositionRotations = positionSignal.getValueAsDouble();
    // double posSignal = m_encoder.getPosition().getValueAsDouble();
    boolean encoderConnected = positionSignal.getStatus().isOK();

    if (!encoderConnected || isMotionBlocked(m_commandedSpeed, absolutePositionRotations)) {
      stop();
    }
    m_motor.setControl(positionRequest.withPosition(shotSolution.getHoodRotation()));

    Dashboard.putNumber("Hood Absolute Position (rotations)", absolutePositionRotations);
    Dashboard.putNumber("Hood m_commandedSpeed", m_commandedSpeed);
    // Dashboard.putNumber("Hood Position (rotations)", posSignal);
    Dashboard.putNumber("Hood Absolute Position (degrees)", absolutePositionRotations * 360.0);
    Dashboard.putNumber("Hood motor Position", targetPosition);
    Dashboard.putBoolean("Hood QuadratureEncoder Connected", encoderConnected);
    Dashboard.putBoolean("Hood At Lower Limit", isAtLowerLimit(absolutePositionRotations));
    Dashboard.putBoolean("Hood At Upper Limit", isAtUpperLimit(absolutePositionRotations));
  }

  /** Runs the hood motor at the requested duty cycle. */
  public void setSpeed(double speed) {
    // var positionSignal = m_encoder.getAbsolutePosition();
    double limitedSpeed = Math.clamp(speed, -1.0, 1.0);
    // if (!positionSignal.getStatus().isOK()
    //     || isMotionBlocked(limitedSpeed, positionSignal.getValueAsDouble())) {
    //   limitedSpeed = 0.0;
    // }

    m_commandedSpeed = limitedSpeed;
    m_motor.setThrottle(limitedSpeed);
  }

  /** Stops the hood motor. */
  public void stop() {
    m_commandedSpeed = 0.0;
    m_motor.stopMotor();
  }

  private boolean isMotionBlocked(double speed, double positionRotations) {
    // return (speed < 0.0 && isAtLowerLimit(positionRotations))
    //     || (speed > 0.0 && isAtUpperLimit(positionRotations));
    return false;
  }

  private boolean isAtLowerLimit(double positionRotations) {
    return positionRotations <= HoodConstants.kHoodMinPositionRotations;
  }

  private boolean isAtUpperLimit(double positionRotations) {
    return positionRotations >= HoodConstants.kHoodMaxPositionRotations;
  }

  /** Returns the zeroed absolute hood position in rotations. */
  public double getAbsolutePositionRotations() {
    return m_encoder.getAbsolutePosition().getValueAsDouble();
  }

  /** Returns the zeroed absolute hood position in degrees. */
  public double getAbsolutePositionDegrees() {
    return getAbsolutePositionRotations() * 360.0;
  }

  public void moveDownOneStep(){
    targetPosition -= HoodConstants.HOOD_INCREMENT;
    if (targetPosition <= HoodConstants.kHoodMinPositionRotations){
        Dashboard.putBoolean("Hood move down blocked", true);
        targetPosition = HoodConstants.kHoodMinPositionRotations;
    }else{
        Dashboard.putBoolean("Hood move down blocked", false);
    }
    Dashboard.putNumber("Hood targetPosition", targetPosition);
    m_motor.setControl(positionRequest.withPosition(targetPosition));
  }
  public void moveUpOneStep(){
    targetPosition += HoodConstants.HOOD_INCREMENT;
    if (targetPosition >= HoodConstants.kHoodMaxPositionRotations){
        Dashboard.putBoolean("Hood move up blocked", true);
        targetPosition = HoodConstants.kHoodMaxPositionRotations;
    }else{
        Dashboard.putBoolean("Hood move up blocked", false);
    }
    Dashboard.putNumber("Hood targetPosition", targetPosition);
    m_motor.setControl(positionRequest.withPosition(targetPosition));
  }
};
