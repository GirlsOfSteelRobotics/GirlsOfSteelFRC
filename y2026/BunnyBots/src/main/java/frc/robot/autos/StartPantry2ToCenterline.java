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

public class StartPantry2ToCenterline extends GosAuto {
    public StartPantry2ToCenterline(ChassisSubsystem chassisSubsystem, ElevatorHeights elevatorHeights, CombinedCommands commands) {
        super(StartingPositions.PANTRY1, List.of(AutoActions.PANTRY, AutoActions.CENTERLINE));

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("Pantry2ToCenterLine").getPose())));
        addCommands(commands.scorePantry(elevatorHeights));
        addCommands(commands.goDown());
        addCommands(followChoreoPath("Pantry2ToCenterLine"));
        addCommands(chassisSubsystem.createStopCommand());
    }
}
