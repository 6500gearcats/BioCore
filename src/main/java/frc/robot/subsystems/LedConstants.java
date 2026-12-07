package frc.robot.subsystems;

import com.ctre.phoenix6.CANBus;

public final class LedConstants {
  private LedConstants() {}

  public static final int END_INDEX = 185;
  public static final int CAN_ID = 50;
  public static final CANBus CAN_BUS = new CANBus("Default Name");
}
