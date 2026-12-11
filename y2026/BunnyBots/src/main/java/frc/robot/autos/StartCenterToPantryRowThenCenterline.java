package frc.robot.autos;

import com.gos.lib.pathing.ChoreoUtils;
import frc.robot.commands.CombinedCommands;
import frc.robot.enums.AutoActions;
import frc.robot.enums.ElevatorHeights;
import org.wpilib.command2.Commands;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;

import java.util.List;

import static com.gos.lib.pathing.PathPlannerUtils.followChoreoPath;

public class StartCenterToPantryRowThenCenterline extends GosAuto {
    public StartCenterToPantryRowThenCenterline(ChassisSubsystem chassisSubsystem, CombinedCommands commands, StartingPositions firstPosition, StartingPositions secondPosition, ElevatorHeights height) {
        super(StartingPositions.STARTKITCHENPANTRY, List.of(AutoActions.PANTRY, AutoActions.CENTERLINE));

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("KitchenToPantry" + firstPosition.ordinal()).getPose())));
        addCommands(followChoreoPath("KitchenToPantry" + firstPosition.ordinal()));
        addCommands(chassisSubsystem.createStopCommand());
        addCommands(commands.scorePantry(height));
        addCommands(commands.goDown());

        addCommands(followChoreoPath("Pantry" + firstPosition.ordinal() + "ToPantry" + secondPosition.ordinal()));

        addCommands(chassisSubsystem.createStopCommand());
        addCommands(commands.scorePantry(height));
        addCommands(commands.goDown());

        addCommands(followChoreoPath("Pantry" + secondPosition.ordinal() + "ToCenterLine"));
    }
}
