package frc.robot.autos;

import com.gos.lib.pathing.ChoreoUtils;
import frc.robot.commands.CombinedCommands;
import frc.robot.enums.ElevatorHeights;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;
import org.wpilib.command2.Commands;

import static com.gos.lib.pathing.PathPlannerUtils.followChoreoPath;

public class KitchenToOven extends GosAuto {
    public KitchenToOven(ChassisSubsystem chassisSubsystem, CombinedCommands commands) {
        super(StartingPositions.STARTKITCHENOVEN);

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("startKitchenOven").getPose())));
        addCommands(followChoreoPath("KitchenToOven"));
        addCommands(chassisSubsystem.createStopCommand());
        addCommands(commands.scoreOven());

    }

}
