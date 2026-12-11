package frc.robot.autos;

import com.gos.lib.pathing.ChoreoUtils;
import frc.robot.commands.CombinedCommands;
import frc.robot.enums.AutoActions;
import org.wpilib.command2.Commands;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;

import java.util.List;

import static com.gos.lib.pathing.PathPlannerUtils.followChoreoPath;

public class StartOvenToCenterline extends GosAuto {
    public StartOvenToCenterline(ChassisSubsystem chassisSubsystem, CombinedCommands combinedCommands) {
        super(StartingPositions.OVEN, List.of(AutoActions.OVEN, AutoActions.CENTERLINE));

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("OvenToCenterLine").getPose())));
        addCommands(combinedCommands.scoreOven());
        addCommands(followChoreoPath("OvenToCenterLine"));
        addCommands(chassisSubsystem.createStopCommand());
    }
}
