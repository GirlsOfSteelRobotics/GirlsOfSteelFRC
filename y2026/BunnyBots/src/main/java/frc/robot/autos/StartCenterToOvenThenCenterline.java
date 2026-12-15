package frc.robot.autos;

import com.gos.lib.pathing.ChoreoUtils;
import frc.robot.commands.CombinedCommands;
import frc.robot.enums.AutoActions;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;
import org.wpilib.command2.Commands;
import org.wpilib.command2.WaitCommand;

import java.util.List;

import static com.gos.lib.pathing.PathPlannerUtils.followChoreoPath;

public class StartCenterToOvenThenCenterline extends GosAuto {
    public StartCenterToOvenThenCenterline(ChassisSubsystem chassisSubsystem, CombinedCommands commands) {
        super(StartingPositions.STARTKITCHENOVEN, List.of(AutoActions.OVEN, AutoActions.CENTERLINE));

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("KitchenToOven").getPose())));
        addCommands(new WaitCommand(10));
        addCommands(followChoreoPath("KitchenToOven"));
        addCommands(chassisSubsystem.createStopCommand());
        addCommands(commands.scoreOven());
        addCommands(followChoreoPath("OvenToCenterLine_copy1"));

    }

}
