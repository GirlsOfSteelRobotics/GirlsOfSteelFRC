package com.gos.codelabs.pid;

import com.gos.codelabs.pid.auton_modes.TrajectoryFactory;
import com.gos.codelabs.pid.commands.ElevatorToPositionCommand;
import com.gos.codelabs.pid.commands.MovePunchCommand;
import com.gos.codelabs.pid.commands.ShooterRpmCommand;
import com.gos.codelabs.pid.commands.auton.DriveStraightDistanceCustomControlCommand;
import com.gos.codelabs.pid.commands.auton.DriveStraightDistancePositionControlCommand;
import com.gos.codelabs.pid.commands.auton.DriveStraightDistanceSmartMotionControlCommand;
import com.gos.codelabs.pid.commands.auton.SetRobotPoseCommand;
import com.gos.codelabs.pid.commands.tuning.FindChassisTurningCompensationCommand;
import com.gos.codelabs.pid.commands.tuning.FindElevatorGravityCompensationCommand;
import com.gos.codelabs.pid.commands.tuning.FindShooterFFGainCommand;
import com.gos.codelabs.pid.commands.tuning.TuneChassisVelocityCommand;
import com.gos.codelabs.pid.commands.tuning.TuneShooterRpmCommand;
import com.gos.codelabs.pid.subsystems.ChassisSubsystem;
import com.gos.codelabs.pid.subsystems.ElevatorSubsystem;
import com.gos.codelabs.pid.subsystems.PunchSubsystem;
import com.gos.codelabs.pid.subsystems.ShooterSubsystem;
import com.gos.lib.tunables.CommandTab;
import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.util.Units;
import org.wpilib.telemetry.Telemetry;
import org.wpilib.command2.Command;

public class CommandTester {

    private final CommandTab m_tab = new CommandTab("Command Tester");

    public CommandTester(RobotContainer robotContainer) {

        // Alias for readability
        ElevatorSubsystem elevator = robotContainer.getElevator();
        ShooterSubsystem shooter = robotContainer.getShooter();
        PunchSubsystem punch = robotContainer.getPunch();

        // =============================
        // Teleop
        // =============================

        // Elevator
        addCommand("Lift To Position Low", new ElevatorToPositionCommand(elevator, ElevatorSubsystem.Positions.LOW));
        addCommand("Lift To Position Mid", new ElevatorToPositionCommand(elevator, ElevatorSubsystem.Positions.MID));
        addCommand("Lift To Position High", new ElevatorToPositionCommand(elevator, ElevatorSubsystem.Positions.HIGH));

        // Punch
        addCommand("Test Extend Punch", new MovePunchCommand(punch, true));
        addCommand("Test Retract Punch", new MovePunchCommand(punch, false));

        // Shooter
        addCommand("Shooter RPM 1500", new ShooterRpmCommand(shooter, 1500));
        addCommand("Shooter RPM 2000", new ShooterRpmCommand(shooter, 2000));

        // =============================
        // Autonomous
        // =============================

        // Tuning
        ChassisSubsystem chassis = robotContainer.getChassis();
        addCommand("Tuning.ChassisTurningComp", new FindChassisTurningCompensationCommand(chassis));
        addCommand("Tuning.ChassisVelocity", new TuneChassisVelocityCommand(chassis));
        addCommand("Tuning.ElevatorGravityComp", new FindElevatorGravityCompensationCommand(elevator));
        addCommand("Tuning.ShooterFF", new FindShooterFFGainCommand(shooter));
        addCommand("Tuning.ShooterRPM", new TuneShooterRpmCommand(shooter));

        // Position Driving
        double driveDistanceCommand = 180;
        addCommand("Drive Distance (Custom) Forwards", new DriveStraightDistanceCustomControlCommand(chassis, Units.inchesToMeters(driveDistanceCommand)));
        addCommand("Drive Distance (Custom) Backwards", new DriveStraightDistanceCustomControlCommand(chassis, Units.inchesToMeters(-driveDistanceCommand)));
        addCommand("Drive Distance (Position) Forwards", new DriveStraightDistancePositionControlCommand(chassis, Units.inchesToMeters(driveDistanceCommand)));
        addCommand("Drive Distance (Position) Backwards", new DriveStraightDistancePositionControlCommand(chassis, Units.inchesToMeters(-driveDistanceCommand)));
        addCommand("Drive Distance (SM) Forwards", new DriveStraightDistanceSmartMotionControlCommand(chassis, Units.inchesToMeters(driveDistanceCommand)));
        addCommand("Drive Distance (SM) Backwards", new DriveStraightDistanceSmartMotionControlCommand(chassis, Units.inchesToMeters(-driveDistanceCommand)));

        // Trajectory Driving
        addCommand("SetStartingPosition (-90)", new SetRobotPoseCommand(chassis, new Pose2d(2, 5, Rotation2d.fromDegrees(-90))));
        addCommand("SetStartingPosition (0)", new SetRobotPoseCommand(chassis, new Pose2d(2, 5, Rotation2d.fromDegrees(0))));
        addCommand("SetStartingPosition (90)", new SetRobotPoseCommand(chassis, new Pose2d(2, 5, Rotation2d.fromDegrees(90))));
        addCommand("Trajectory.Straight Forward", TrajectoryFactory.getTestStraightForwardTestTrajectory(chassis));
        addCommand("Trajectory.Straight Backwards", TrajectoryFactory.getTestStraightBackwardsTestTrajectory(chassis));
        addCommand("Trajectory.Across Field", TrajectoryFactory.getTestStraightAcrossFieldTrajectory(chassis));
        addCommand("Trajectory.S-Curve", TrajectoryFactory.getTestSCurveTrajectory(chassis));

    }

    private void addCommand(String name, Command command) {
        Command namedCommand =  command.andThen(() -> Telemetry.log("Auton Running", false));
        namedCommand.setName(name);
        m_tab.add(namedCommand);
    }
}
