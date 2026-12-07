package frc.robot.utility;

import org.wpilib.networktables.NetworkTable;
import org.wpilib.networktables.NetworkTableInstance;

/** Keeps existing dashboard controls and scalar telemetry on their NetworkTables keys. */
public final class Dashboard {
  private static final NetworkTable TABLE = NetworkTableInstance.getDefault().getTable("SmartDashboard");

  private Dashboard() {}

  public static void putNumber(String key, double value) {
    TABLE.getEntry(key).setDouble(value);
  }

  public static double getNumber(String key, double defaultValue) {
    return TABLE.getEntry(key).getDouble(defaultValue);
  }

  public static void putBoolean(String key, boolean value) {
    TABLE.getEntry(key).setBoolean(value);
  }

  public static boolean getBoolean(String key, boolean defaultValue) {
    return TABLE.getEntry(key).getBoolean(defaultValue);
  }

  public static void putString(String key, String value) {
    TABLE.getEntry(key).setString(value);
  }

  public static String getString(String key, String defaultValue) {
    return TABLE.getEntry(key).getString(defaultValue);
  }
}
