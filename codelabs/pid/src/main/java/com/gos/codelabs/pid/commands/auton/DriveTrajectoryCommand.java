package com.gos.codelabs.pid.commands.auton;

import com.gos.codelabs.pid.Constants;
import com.gos.codelabs.pid.subsystems.ChassisSubsystem;
import org.wpilib.math.controller.LTVUnicycleController;
import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.kinematics.DifferentialDriveWheelVelocities;
import org.wpilib.math.trajectory.DrivetrainSplineTrajectory;
import org.wpilib.command2.Command;
import org.snobotv2.coordinate_gui.commands.BaseLtvCoordinateGuiCommand;

import java.util.function.Supplier;

public class DriveTrajectoryCommand extends BaseLtvCoordinateGuiCommand {

    private static final double LOOP_PERIOD = 0.02;

    private final ChassisSubsystem m_chassis;

    public static Command createWithVelocity(ChassisSubsystem drivetrain, Supplier<DrivetrainSplineTrajectory> trajectorySupplier, boolean resetPosition) {

        DriveTrajectoryCommand runThenStop = new DriveTrajectoryCommand(trajectorySupplier, drivetrain);
        if (resetPosition) {
            Command resetPositionCommand = new SetRobotPoseCommand(drivetrain, runThenStop.getInitialPose());
            return resetPositionCommand.andThen(runThenStop); // NOPMD
        }

        return runThenStop;
    }

    public DriveTrajectoryCommand(Supplier<DrivetrainSplineTrajectory> trajectorySupplier, ChassisSubsystem chassis) {
        super(trajectorySupplier.get(),
                new LTVUnicycleController(LOOP_PERIOD),
                Constants.DrivetrainConstants.DRIVE_KINEMATICS,
                chassis);

        this.m_chassis = chassis;
    }

    public Pose2d getInitialPose() {
        return m_trajectory.start().pose;
    }

    @Override
    protected Pose2d getPose() {
        return m_chassis.getPose();
    }

    @Override
    protected void setVelocity(double leftVelocityMps, double rightVelocityMps, double leftAccelMpss, double rightAccelMpss) {
        m_chassis.driveWithVelocity(m_goalVelocityLeft, m_goalVelocityRight, leftAccelMpss, rightAccelMpss);
    }

    @Override
    protected DifferentialDriveWheelVelocities getCurrentWheelVelocities() {
        return new DifferentialDriveWheelVelocities(m_chassis.getLeftVelocity(), m_chassis.getRightVelocity());
    }

    @Override
    public String getName() {
        return "FollowTrajectory";
    }
}
