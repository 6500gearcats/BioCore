# Graph Report - BioCore  (2026-12-06)

## Corpus Check
- 77 files · ~37,259 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 137 file(s) not represented in the graph (top: .path 109, .auto 11, .traj 9)
- WARNING: 137 of 215 files seen (64%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 786 nodes · 1666 edges · 48 communities (13 shown, 35 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 95 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `7d028829`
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
- BaselineTest.java
- SysIDUtil.java
- RobotStateMachine.java
- ClimbPole
- TestCamera
- Repository Guidelines
- PhotonVisionIO
- Vision
- FieldZone
- RobotContainer
- RangeFinder
- TunerSwerveDrivetrain
- BuildConstants
- ShooterValuesSenable
- ControllerRumble
- RobotContainer.java
- HopperConstants
- IntakeConstants
- VisionEstimate
- FlywheelConstants
- HoodConstants
- CoolSnurbo
- Flywheel
- RunHopperBack
- ShootFuel
- UpToSpeedHopperShoot
- VisionCamera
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
9. `Hopper` - 24 edges
10. `TunerConstants` - 23 edges

## Surprising Connections (you probably didn't know these)
- `2.3 Bucket C — Deleted on `leto_old_notused`, still edited on `leto_main` (highest semantic risk)` --references--> `VisionIO`  [INFERRED]
  plans/leto_merge_plan.md → src/main/java/frc/robot/subsystems/vision/VisionIO.java
- `3.4.1 PhotonVisionIO.java — parallel evolution of the same feature` --references--> `VisionTrialLogger`  [INFERRED]
  plans/leto_merge_plan.md → src/main/java/frc/robot/subsystems/vision/photonvision/PhotonVisionIO.java
- `1. Why this is not a normal `git merge`` --references--> `RangeFinder`  [INFERRED]
  plans/leto_merge_plan.md → src/main/java/frc/robot/utility/RangeFinder.java
- `Testing Guidelines` --references--> `BaselineTest`  [INFERRED]
  AGENTS.md → src/test/java/frc/robot/BaselineTest.java
- `2.2 Bucket B — `leto_main`-only additions (must be ported onto `leto_old_notused`'s tree)` --references--> `FieldZone`  [INFERRED]
  plans/leto_merge_plan.md → src/main/java/frc/robot/RobotStateMachine.java

## Import Cycles
- None detected.

## Communities (48 total, 35 thin omitted)

### Community 1 - "TunerConstants"
Cohesion: 0.04
Nodes (27): 0.1 Scope and direction, 0.2 This is a planning document only, 0.3 Process conventions to carry into execution, 0.4 Reference points (as of 2026-09-16 — see §0.5 for what has moved since), 0.5 `leto_main` has moved since this plan was written (noted 2026-10-10), 0. Ground rules, 1. Why this is not a normal `git merge`, 2.1 Bucket A — `leto_old_notused`-only additions (accept as-is; `leto_main` has no equivalent) (+19 more)

### Community 2 - "Turret"
Cohesion: 0.08
Nodes (5): 3.4.4 Turret.java — hardware-calibration behavior most at risk of silent loss, AlignTurretToHub, MoveTurret, SetTurretAngle, Turret

### Community 3 - "RobotStateMachine"
Cohesion: 0.06
Nodes (5): RobotStateMachine, RobotState, ACTIVE, INACTIVE, ShotSolution

### Community 4 - "Hood.java"
Cohesion: 0.06
Nodes (3): Constants, LedCANdle, LedConstants

### Community 5 - "Phoenix Tuner X: A Beginner's Guide to Configuring an FRC Robot"
Cohesion: 0.05
Nodes (37): A device doesn't appear in Tuner, Actually moving a motor, Before you start, CAN bus utilization, Decide this first: Tuner or code?, Device shows as not licensed when it should be, Faults, and why sticky ones matter, Firmware or version mismatch errors (+29 more)

### Community 7 - "Intake"
Cohesion: 0.13
Nodes (3): HomeIntake, RunIntake, Intake

### Community 8 - "Hood"
Cohesion: 0.11
Nodes (3): Hood, VisionTrialLogger, Dashboard

### Community 11 - "Hopper"
Cohesion: 0.18
Nodes (3): 2.2 Bucket B — `leto_main`-only additions (must be ported onto `leto_old_notused`'s tree), RunHopper, Hopper

### Community 14 - "SysIDUtil.java"
Cohesion: 0.07
Nodes (4): StaggerHopper, UncoolSnurbo, Robot, SysIDUtil

### Community 19 - "Repository Guidelines"
Cohesion: 0.25
Nodes (7): Build, Test, and Development Commands, Coding Style & Naming Conventions, Commit & Pull Request Guidelines, graphify, Project Structure & Module Organization, Repository Guidelines, Testing Guidelines

### Community 22 - "FieldZone"
Cohesion: 0.13
Nodes (12): 3.4.1 PhotonVisionIO.java — parallel evolution of the same feature, 3.4.2 RobotStateMachine.java — handle last, 3.4.3 RobotContainer.java — 25 NamedCommands to reconcile, 3.4.5 Named-command / auto-file cross-reference (Bucket B + §3.4.3 combined), 3.4.6 CAN ID / hardware constants — TunerConstants reconciliation, 3. Deep-dive on the highest-risk items, FieldZone, ALLIANCE (+4 more)

### Community 25 - "RangeFinder"
Cohesion: 0.26
Nodes (3): ShootingSequence, ShootingSequenceUTS, RangeFinder

### Community 33 - "VisionEstimate"
Cohesion: 0.21
Nodes (3): PoseEstimate, RawFiducial, VisionEstimate

## Knowledge Gaps
- **7 isolated node(s):** `ACTIVE`, `INACTIVE`, `ALLIANCE`, `NEUTRAL_TOP`, `NEUTRAL_CENTER` (+2 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 251 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **35 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `RobotStateMachine` connect `RobotStateMachine` to `Turret`, `Hood.java`, `Flywheel`, `RunHopperBack`, `ShootFuel`, `UpToSpeedHopperShoot`, `CommandSwerveDrivetrain`, `Hood`, `Hopper`, `RobotStateMachine.java`, `Vision`, `FieldZone`, `RobotContainer`, `RangeFinder`?**
  _High betweenness centrality (0.182) - this node is a cross-community bridge._
- **What connects `ACTIVE`, `INACTIVE`, `ALLIANCE` to the rest of the system?**
  _7 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `VisionIO` be split into smaller, more focused modules?**
  _Cohesion score 0.14166666666666666 - nodes in this community are weakly interconnected._
- **Why does `Vision` connect `Vision` to `VisionIO`, `RobotStateMachine`, `Hood.java`, `CommandSwerveDrivetrain`, `PhotonVisionSimIO`, `BaselineTest`, `BaselineTest.java`, `RobotStateMachine.java`, `org.wpilib.math.numbers.N3`, `RobotContainer`, `RobotContainer.java`?**
  _High betweenness centrality (0.088) - this node is a cross-community bridge._
- **Should `TunerConstants` be split into smaller, more focused modules?**
  _Cohesion score 0.044444444444444446 - nodes in this community are weakly interconnected._
- **Why does `VisionIO` connect `VisionIO` to `TunerConstants`, `VisionEstimate`, `PhotonVisionSimIO`, `PhotonVisionIO.java`, `BaselineTest.java`, `org.wpilib.math.numbers.N3`, `TestCamera`, `PhotonVisionIO`, `Vision`, `RobotContainer.java`?**
  _High betweenness centrality (0.065) - this node is a cross-community bridge._
- **Should `Turret` be split into smaller, more focused modules?**
  _Cohesion score 0.08115942028985507 - nodes in this community are weakly interconnected._