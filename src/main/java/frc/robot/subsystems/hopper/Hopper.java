// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.hopper;

import frc.robot.Constants;

import com.ctre.phoenix6.hardware.TalonFX;

import org.wpilib.command2.SubsystemBase;

/**
 * Hopper subsystem that controls the indexer and kicker motors.
 */
public class Hopper extends SubsystemBase {
  /** Creates a new Hopper. */
  TalonFX m_hopperMotor = new TalonFX(HopperConstants.kIndexerMotorID, Constants.MECHANISM_CAN_BUS);
  TalonFX m_kickerMotor = new TalonFX(HopperConstants.kKickerMotorID, Constants.MECHANISM_CAN_BUS);

  public Hopper() {
  }

  @Override
  public void periodic() {
  }

  /**
   * Starts both hopper and kicker motors.
   *
   * @param hopperSpeed speed for the hopper motor
   * @param kickerSpeed speed for the kicker motor
   */
  public void startAllMotors(double hopperSpeed, double kickerSpeed) {
    m_hopperMotor.setThrottle(hopperSpeed);
    m_kickerMotor.setThrottle(-kickerSpeed);
  }

  public void stopAllMotors() {
    m_hopperMotor.setThrottle(0);
    m_kickerMotor.setThrottle(0);
  }

  public void setHopperSpeed(double speed) {
    m_hopperMotor.setThrottle(speed);
  }

  public void setKickerMotorSpeed(double speed) {
    m_kickerMotor.setThrottle(-speed);
  }
}