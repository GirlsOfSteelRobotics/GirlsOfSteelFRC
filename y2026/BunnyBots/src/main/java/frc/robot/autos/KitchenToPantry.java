package frc.robot.autos;

import com.gos.lib.pathing.ChoreoUtils;
import frc.robot.commands.CombinedCommands;
import frc.robot.enums.ElevatorHeights;
import org.wpilib.command2.Commands;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;

import static com.gos.lib.pathing.PathPlannerUtils.followChoreoPath;

public class KitchenToPantry extends GosAuto {
    public KitchenToPantry(ChassisSubsystem chassisSubsystem, CombinedCommands commands, ElevatorHeights height) {
        super(StartingPositions.STARTKITCHENPANTRY);

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("KitchenToPantry").getPose())));
        addCommands(followChoreoPath("KitchenToPantry"));
        addCommands(chassisSubsystem.createStopCommand());
        addCommands(commands.scorePantry(height));
        addCommands(commands.goDown());
    }
}
