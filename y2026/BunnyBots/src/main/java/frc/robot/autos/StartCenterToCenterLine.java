package frc.robot.autos;

import com.gos.lib.pathing.ChoreoUtils;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;
import org.wpilib.command2.Commands;

import static com.gos.lib.pathing.PathPlannerUtils.followChoreoPath;

public class StartCenterToCenterLine extends GosAuto {
    public StartCenterToCenterLine(ChassisSubsystem chassisSubsystem) {
        super(StartingPositions.STARTKITCHENCENTERLINE);

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("KitchenToCenterLine").getPose())));
        addCommands(followChoreoPath("KitchenToCenterLine"));
        addCommands(chassisSubsystem.createStopCommand());
    }
}
