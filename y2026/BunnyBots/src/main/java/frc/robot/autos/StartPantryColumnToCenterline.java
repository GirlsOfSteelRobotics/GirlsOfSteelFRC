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

public class StartPantryColumnToCenterline extends GosAuto {
    public StartPantryColumnToCenterline(ChassisSubsystem chassisSubsystem, CombinedCommands commands, ElevatorHeights firstHeight, ElevatorHeights secondHeight, StartingPositions position) {
        super(position, List.of(AutoActions.PANTRY, AutoActions.CENTERLINE));

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("Pantry" + position.ordinal() + "ToCenterLine").getPose())));

        addCommands(chassisSubsystem.createStopCommand());
        addCommands(commands.scorePantry(firstHeight));
        addCommands(commands.scorePantry(secondHeight));
        addCommands(commands.goDown());

        addCommands(followChoreoPath("Pantry" + position.ordinal() + "ToCenterLine"));
        addCommands(chassisSubsystem.createStopCommand());
    }
}
