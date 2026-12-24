package frc.robot;

import static org.junit.jupiter.api.Assertions.*;

import com.pathplanner.lib.config.RobotConfig;
import org.junit.jupiter.api.Test;
import org.photonvision.estimation.TargetModel;
import org.wpilib.hardware.hal.HAL;

class VendorCompatibilityTest {
  @Test
  void loadsAprilTagGeometry() {
    assertEquals(4, TargetModel.kAprilTag36h11.vertices.size());
  }

  @Test
  void loadsPathPlannerSettings() throws Exception {
    assertTrue(HAL.initialize());
    assertEquals(4, RobotConfig.fromGUISettings().numModules);
  }
}
