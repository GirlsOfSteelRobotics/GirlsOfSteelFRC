package frc.robot.autos;

import com.gos.lib.pathing.ChoreoUtils;
import frc.robot.commands.CombinedCommands;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;
import org.wpilib.command2.Commands;

import static com.gos.lib.pathing.PathPlannerUtils.followChoreoPath;

public class KitchenToRamp extends GosAuto {
    public KitchenToRamp(ChassisSubsystem chassisSubsystem) {
        super(StartingPositions.STARTKITCHENCENTERLINE);

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("KitchenToRamp").getPose())));
        addCommands(followChoreoPath("KitchenToRamp"));
        addCommands(chassisSubsystem.createStopCommand());
    }
}
