package frc.robot.autos;

import com.gos.lib.pathing.ChoreoUtils;
import frc.robot.commands.CombinedCommands;
import frc.robot.enums.AutoActions;
import frc.robot.enums.ElevatorHeights;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;
import org.wpilib.command2.Commands;

import java.util.List;

import static com.gos.lib.pathing.PathPlannerUtils.followChoreoPath;

public class StartPantry5ToCenterline extends GosAuto {
    public StartPantry5ToCenterline(ChassisSubsystem chassisSubsystem, ElevatorHeights elevatorHeights, CombinedCommands commands) {
        super(StartingPositions.PANTRY1, List.of(AutoActions.PANTRY, AutoActions.CENTERLINE));

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("Pantry5ToCenterLine").getPose())));
        addCommands(commands.scorePantry(elevatorHeights));
        addCommands(commands.goDown());
        addCommands(followChoreoPath("Pantry5ToCenterLine"));
        addCommands(chassisSubsystem.createStopCommand());
    }
}
