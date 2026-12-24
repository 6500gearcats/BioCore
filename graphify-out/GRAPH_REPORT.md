# Graph Report - BioCore  (2026-12-24)

## Corpus Check
- 77 files · ~37,364 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 136 file(s) not represented in the graph (top: .path 109, .auto 11, .traj 9)
- WARNING: 136 of 214 files seen (64%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 787 nodes · 1673 edges · 46 communities (10 shown, 36 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 95 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `89e2be5b`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- VisionIO
- TunerConstants
- Turret
- RobotStateMachine
- Hood.java
- Phoenix Tuner X: A Beginner's Guide to Configuring an FRC Robot
- CommandSwerveDrivetrain
- Intake
- Hood
- PhotonVisionSimIO
- PhotonVisionIO.java
- Hopper
- SysIDUtil.java
- org.wpilib.math.geometry.Pose2d
- ClimbPole
- LedCANdle
- TestCamera
- Repository Guidelines
- Robot.java
- org.wpilib.command2.SequentialCommandGroup
- Leto_old_notused → leto_main Branch Integration Plan
- RobotContainer.java
- RangeFinder
- TunerSwerveDrivetrain
- BuildConstants
- ShooterValuesSenable
- ControllerRumble
- robotbase
- HopperConstants
- IntakeConstants
- RunHopper
- FlywheelConstants
- HoodConstants
- AlignTest.java
- Flywheel
- ShootFuel
- UpToSpeedHopperShoot
- BaselineTest
- DriveConstants

## God Nodes (most connected - your core abstractions)
1. `RobotStateMachine` - 81 edges
2. `Turret` - 43 edges
3. `Flywheel` - 40 edges
4. `CommandSwerveDrivetrain` - 34 edges
5. `PhotonVisionIO` - 32 edges
6. `PhotonVisionSimIO` - 31 edges
7. `Vision` - 26 edges
8. `VisionIO` - 26 edges
9. `TunerConstants` - 24 edges
10. `Hopper` - 24 edges

## Surprising Connections (you probably didn't know these)
- `2.3 Bucket C — Deleted on `leto_old_notused`, still edited on `leto_main` (highest semantic risk)` --references--> `VisionIO`  [INFERRED]
  plans/leto_merge_plan.md → src/main/java/frc/robot/subsystems/vision/VisionIO.java
- `3.4.1 PhotonVisionIO.java — parallel evolution of the same feature` --references--> `VisionTrialLogger`  [INFERRED]
  plans/leto_merge_plan.md → src/main/java/frc/robot/subsystems/vision/photonvision/PhotonVisionIO.java
- `1. Why this is not a normal `git merge`` --references--> `RangeFinder`  [INFERRED]
  plans/leto_merge_plan.md → src/main/java/frc/robot/utility/RangeFinder.java
- `Testing Guidelines` --references--> `BaselineTest`  [INFERRED]
  AGENTS.md → src/test/java/frc/robot/BaselineTest.java
- `3.4.2 RobotStateMachine.java — handle last` --references--> `FieldZone`  [INFERRED]
  plans/leto_merge_plan.md → src/main/java/frc/robot/RobotStateMachine.java

## Import Cycles
- None detected.

## Communities (46 total, 36 thin omitted)

### Community 1 - "TunerConstants"
Cohesion: 0.08
Nodes (8): Decision log, Findings during execution, Leto_old_notused Merge — Progress Tracker, Open questions (blocking) — mirrors plan §6, Snapshot at plan creation (2026-09-16), Stage checklist, Update, 2026-10-10, TunerConstants

### Community 2 - "Turret"
Cohesion: 0.08
Nodes (5): 3.4.4 Turret.java — hardware-calibration behavior most at risk of silent loss, AlignTurretToHub, MoveTurret, SetTurretAngle, Turret

### Community 3 - "RobotStateMachine"
Cohesion: 0.06
Nodes (12): 2.2 Bucket B — `leto_main`-only additions (must be ported onto `leto_old_notused`'s tree), RobotStateMachine, FieldZone, ALLIANCE, NEUTRAL_BOTTOM, NEUTRAL_CENTER, NEUTRAL_TOP, OPPONENT (+4 more)

### Community 4 - "Hood.java"
Cohesion: 0.08
Nodes (3): Constants, LedConstants, Dashboard

### Community 5 - "Phoenix Tuner X: A Beginner's Guide to Configuring an FRC Robot"
Cohesion: 0.05
Nodes (37): A device doesn't appear in Tuner, Actually moving a motor, Before you start, CAN bus utilization, Decide this first: Tuner or code?, Device shows as not licensed when it should be, Faults, and why sticky ones matter, Firmware or version mismatch errors (+29 more)

### Community 7 - "Intake"
Cohesion: 0.13
Nodes (3): HomeIntake, RunIntake, Intake

### Community 10 - "PhotonVisionIO.java"
Cohesion: 0.07
Nodes (4): PhotonVisionIO, VisionCamera, VisionConstants, VisionEstimate

### Community 15 - "org.wpilib.math.geometry.Pose2d"
Cohesion: 0.07
Nodes (5): TurretConstants, PoseEstimate, RawFiducial, Vision, Telemetry

### Community 19 - "Repository Guidelines"
Cohesion: 0.25
Nodes (7): Build, Test, and Development Commands, Coding Style & Naming Conventions, Commit & Pull Request Guidelines, graphify, Project Structure & Module Organization, Repository Guidelines, Testing Guidelines

### Community 22 - "Leto_old_notused → leto_main Branch Integration Plan"
Cohesion: 0.07
Nodes (25): 0.1 Scope and direction, 0.2 This is a planning document only, 0.3 Process conventions to carry into execution, 0.4 Reference points (as of 2026-09-16 — see §0.5 for what has moved since), 0.5 `leto_main` has moved since this plan was written (noted 2026-10-10), 0. Ground rules, 1. Why this is not a normal `git merge`, 2.1 Bucket A — `leto_old_notused`-only additions (accept as-is; `leto_main` has no equivalent) (+17 more)

## Knowledge Gaps
- **7 isolated node(s):** `ACTIVE`, `INACTIVE`, `ALLIANCE`, `NEUTRAL_TOP`, `NEUTRAL_CENTER` (+2 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 251 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **36 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `RobotStateMachine` connect `RobotStateMachine` to `RunHopper`, `Turret`, `Hood.java`, `Flywheel`, `CommandSwerveDrivetrain`, `ShootFuel`, `UpToSpeedHopperShoot`, `Hood`, `Hopper`, `org.wpilib.math.geometry.Pose2d`, `RobotContainer.java`, `RangeFinder`?**
  _High betweenness centrality (0.181) - this node is a cross-community bridge._
- **What connects `ACTIVE`, `INACTIVE`, `ALLIANCE` to the rest of the system?**
  _7 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `VisionIO` be split into smaller, more focused modules?**
  _Cohesion score 0.13725490196078433 - nodes in this community are weakly interconnected._
- **Why does `Vision` connect `org.wpilib.math.geometry.Pose2d` to `VisionIO`, `RobotStateMachine`, `Hood.java`, `CommandSwerveDrivetrain`, `PhotonVisionSimIO`, `PhotonVisionIO.java`, `BaselineTest`, `BaselineTest.java`, `RobotContainer.java`?**
  _High betweenness centrality (0.086) - this node is a cross-community bridge._
- **Should `TunerConstants` be split into smaller, more focused modules?**
  _Cohesion score 0.08 - nodes in this community are weakly interconnected._
- **Why does `Turret` connect `Turret` to `RobotStateMachine`, `Hood.java`, `ShootFuel`, `Hood`, `SysIDUtil.java`, `org.wpilib.math.geometry.Pose2d`, `RangeFinder`?**
  _High betweenness centrality (0.063) - this node is a cross-community bridge._
- **Should `Turret` be split into smaller, more focused modules?**
  _Cohesion score 0.08115942028985507 - nodes in this community are weakly interconnected._