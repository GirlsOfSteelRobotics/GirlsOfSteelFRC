package frc.robot.autos;

import com.gos.lib.pathing.ChoreoUtils;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;
import org.wpilib.command2.Commands;

import static com.gos.lib.pathing.PathPlannerUtils.followChoreoPath;

public class KitchenToOven extends GosAuto {
    public KitchenToOven(ChassisSubsystem chassisSubsystem) {
        super(StartingPositions.STARTKITCHENOVEN);

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("startKitchenOven").getPose())));
        addCommands(followChoreoPath("KitchenToOven"));
        addCommands(chassisSubsystem.createStopCommand());


    }

}
