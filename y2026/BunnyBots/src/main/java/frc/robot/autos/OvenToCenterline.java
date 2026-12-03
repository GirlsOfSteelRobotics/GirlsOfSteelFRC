package frc.robot.autos;

import com.gos.lib.pathing.ChoreoUtils;
import org.wpilib.command2.Commands;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;

import static com.gos.lib.pathing.PathPlannerUtils.followChoreoPath;

public class OvenToCenterline extends GosAuto {
    public OvenToCenterline(ChassisSubsystem chassisSubsystem) {
        super(StartingPositions.OVEN);

        addCommands(Commands.runOnce(() -> chassisSubsystem.resetPose(ChoreoUtils.getPathStartingPose("startOvenCenterLine").getPose())));
        addCommands(followChoreoPath("OvenToCenterLine"));
        addCommands(chassisSubsystem.createStopCommand());
        addCommands(commands.scorePantry());

    }


}
