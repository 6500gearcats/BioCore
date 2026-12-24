# Graph Report - BioCore  (2026-12-24)

## Corpus Check
- 79 files · ~37,712 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 136 file(s) not represented in the graph (top: .path 109, .auto 11, .traj 9)
- WARNING: 136 of 216 files seen (63%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 807 nodes · 1670 edges · 53 communities (13 shown, 40 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 96 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `62bb49bd`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Robot.java
- TunerConstants
- Turret
- RunHopper
- Phoenix Tuner X: A Beginner's Guide to Configuring an FRC Robot
- Hood
- Intake
- PhotonVisionSimIO
- PhotonVisionIO.java
- RobotStateMachine
- SysIDUtil.java
- ClimbPole
- LedCANdle
- TestCamera
- Repository Guidelines
- Telemetry.java
- org.wpilib.command2.SubsystemBase
- Leto_old_notused → leto_main Branch Integration Plan
- CommandSwerveDrivetrain
- RobotContainer.java
- RangeFinder
- ShootFuel
- BuildConstants
- ShooterValuesSenable
- ControllerRumble
- RobotStateMachine.java
- HopperConstants
- IntakeConstants
- FlywheelConstants
- HoodConstants
- AlignTest.java
- Flywheel
- VendorCompatibilityTest.java
- CoolSnurbo
- org.wpilib.command2.SequentialCommandGroup
- FieldZone
- BaselineTest
- Hopper
- ShotSolution
- BioCore
- DriveConstants
- RobotState

## God Nodes (most connected - your core abstractions)
1. `RobotStateMachine` - 81 edges
2. `Turret` - 43 edges
3. `Flywheel` - 33 edges
4. `PhotonVisionIO` - 32 edges
5. `PhotonVisionSimIO` - 31 edges
6. `CommandSwerveDrivetrain` - 31 edges
7. `TunerConstants` - 24 edges
8. `Vision` - 23 edges
9. `Hood` - 20 edges
10. `VisionIO` - 20 edges

## Surprising Connections (you probably didn't know these)
- `Testing Guidelines` --references--> `BaselineTest`  [INFERRED]
  AGENTS.md → src/test/java/frc/robot/BaselineTest.java
- `3.4.1 PhotonVisionIO.java — parallel evolution of the same feature` --references--> `VisionTrialLogger`  [INFERRED]
  plans/leto_merge_plan.md → src/main/java/frc/robot/subsystems/vision/photonvision/PhotonVisionIO.java
- `1. Why this is not a normal `git merge`` --references--> `RangeFinder`  [INFERRED]
  plans/leto_merge_plan.md → src/main/java/frc/robot/utility/RangeFinder.java
- `Stage checklist` --references--> `TunerConstants`  [INFERRED]
  plans/LETO_MERGE_PROGRESS.md → src/main/java/frc/robot/generated/TunerConstants.java
- `2.3 Bucket C — Deleted on `leto_old_notused`, still edited on `leto_main` (highest semantic risk)` --references--> `VisionIO`  [INFERRED]
  plans/leto_merge_plan.md → src/main/java/frc/robot/subsystems/vision/VisionIO.java

## Import Cycles
- None detected.

## Communities (53 total, 40 thin omitted)

### Community 1 - "TunerConstants"
Cohesion: 0.07
Nodes (3): TunerConstants, TunerSwerveDrivetrain, LedConstants

### Community 2 - "Turret"
Cohesion: 0.06
Nodes (8): 2.4 Bucket D — Modified on both sides (real reconciliation, not deletion), 3.4.4 Turret.java — hardware-calibration behavior most at risk of silent loss, AlignTurretToHub, MoveTurret, SetTurretAngle, OIConstants, Turret, VisionTrialLogger

### Community 3 - "RunHopper"
Cohesion: 0.16
Nodes (3): 2.2 Bucket B — `leto_main`-only additions (must be ported onto `leto_old_notused`'s tree), RunHopper, RunHopperBack

### Community 5 - "Phoenix Tuner X: A Beginner's Guide to Configuring an FRC Robot"
Cohesion: 0.05
Nodes (37): A device doesn't appear in Tuner, Actually moving a motor, Before you start, CAN bus utilization, Decide this first: Tuner or code?, Device shows as not licensed when it should be, Faults, and why sticky ones matter, Firmware or version mismatch errors (+29 more)

### Community 7 - "Intake"
Cohesion: 0.13
Nodes (3): HomeIntake, RunIntake, Intake

### Community 9 - "PhotonVisionSimIO"
Cohesion: 0.05
Nodes (7): 2.1 Bucket A — `leto_old_notused`-only additions (accept as-is; `leto_main` has no equivalent), 2.3 Bucket C — Deleted on `leto_old_notused`, still edited on `leto_main` (highest semantic risk), 2. File-by-file classification, Main, PhotonVisionSimIO, Vision, VisionIO

### Community 10 - "PhotonVisionIO.java"
Cohesion: 0.06
Nodes (6): PhotonVisionIO, VisionCamera, PoseEstimate, RawFiducial, VisionConstants, VisionEstimate

### Community 19 - "Repository Guidelines"
Cohesion: 0.25
Nodes (7): Build, Test, and Development Commands, Coding Style & Naming Conventions, Commit & Pull Request Guidelines, graphify, Project Structure & Module Organization, Repository Guidelines, Testing Guidelines

### Community 22 - "Leto_old_notused → leto_main Branch Integration Plan"
Cohesion: 0.07
Nodes (27): 0.1 Scope and direction, 0.2 This is a planning document only, 0.3 Process conventions to carry into execution, 0.4 Reference points (as of 2026-09-16 — see §0.5 for what has moved since), 0.5 `leto_main` has moved since this plan was written (noted 2026-10-10), 0. Ground rules, 1. Why this is not a normal `git merge`, 3.4.1 PhotonVisionIO.java — parallel evolution of the same feature (+19 more)

### Community 25 - "RangeFinder"
Cohesion: 0.27
Nodes (3): ShootingSequence, ShootingSequenceUTS, RangeFinder

### Community 42 - "FieldZone"
Cohesion: 0.29
Nodes (6): FieldZone, ALLIANCE, NEUTRAL_BOTTOM, NEUTRAL_CENTER, NEUTRAL_TOP, OPPONENT

### Community 50 - "BioCore"
Cohesion: 0.40
Nodes (4): BioCore, Download and install, Required WPILib version, Verify the build

### Community 52 - "RobotState"
Cohesion: 0.67
Nodes (3): RobotState, ACTIVE, INACTIVE

## Knowledge Gaps
- **7 isolated node(s):** `ALLIANCE`, `NEUTRAL_BOTTOM`, `NEUTRAL_CENTER`, `NEUTRAL_TOP`, `OPPONENT` (+2 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 257 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **40 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `RobotStateMachine` connect `RobotStateMachine` to `Turret`, `RunHopper`, `Hood.java`, `Hood`, `PhotonVisionSimIO`, `PhotonVisionIO.java`, `org.wpilib.driverstation.RobotState`, `Telemetry.java`, `org.wpilib.command2.SubsystemBase`, `CommandSwerveDrivetrain`, `RobotContainer.java`, `RangeFinder`, `ShootFuel`, `RobotStateMachine.java`, `Flywheel.java`, `Flywheel`, `.updateTargetPose`, `FieldZone`, `Hopper`, `ShotSolution`, `RobotState`?**
  _High betweenness centrality (0.175) - this node is a cross-community bridge._
- **What connects `ALLIANCE`, `NEUTRAL_BOTTOM`, `NEUTRAL_CENTER` to the rest of the system?**
  _7 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `TunerConstants` be split into smaller, more focused modules?**
  _Cohesion score 0.06890756302521009 - nodes in this community are weakly interconnected._
- **Why does `Turret` connect `Turret` to `Flywheel.java`, `RunHopper`, `Hood.java`, `RobotStateMachine`, `SysIDUtil.java`, `org.wpilib.command2.SubsystemBase`, `RangeFinder`, `RobotStateMachine.java`?**
  _High betweenness centrality (0.067) - this node is a cross-community bridge._
- **Should `Turret` be split into smaller, more focused modules?**
  _Cohesion score 0.0601404741000878 - nodes in this community are weakly interconnected._
- **Why does `Vision` connect `PhotonVisionSimIO` to `RobotContainer.java`, `PhotonVisionIO.java`, `RobotStateMachine`, `org.wpilib.driverstation.RobotState`, `Telemetry.java`, `org.wpilib.command2.SubsystemBase`, `RobotContainer.java`, `RobotStateMachine.java`?**
  _High betweenness centrality (0.063) - this node is a cross-community bridge._
- **Should `Phoenix Tuner X: A Beginner's Guide to Configuring an FRC Robot` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._