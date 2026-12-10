package frc.robot.autos;

import com.gos.lib.pathing.ChoreoUtils;
import frc.robot.commands.CombinedCommands;
import org.wpilib.command2.Commands;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;

import static com.gos.lib.pathing.PathPlannerUtils.followChoreoPath;

public class StartOvenToCenterline extends GosAuto {
    public StartOvenToCenterline(ChassisSubsystem chassisSubsystem, CombinedCommands combinedCommands) {
        super(StartingPositions.OVEN);

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("OvenToCenterLine").getPose())));
        addCommands(followChoreoPath("OvenToCenterLine"));
        addCommands(chassisSubsystem.createStopCommand());
        addCommands(combinedCommands.scoreOven());
    }
}
