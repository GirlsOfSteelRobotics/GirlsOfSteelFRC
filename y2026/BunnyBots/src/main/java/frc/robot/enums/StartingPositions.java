package frc.robot.enums;

import com.gos.lib.pathing.MaybeFlippedPose2d;
import frc.robot.choreo_gen.ChoreoVars.Poses;
import org.wpilib.math.geometry.Pose2d;
import frc.robot.choreo_gen.ChoreoVars;

public enum StartingPositions {
    OVEN(ChoreoVars.Poses.oven),
    PANTRY1(Poses.pantryBase),
    PANTRY2(ChoreoVars.Poses.pantry1),
    PANTRY3(ChoreoVars.Poses.pantry2),
    PANTRY4(ChoreoVars.Poses.pantry3),
    PANTRY5(ChoreoVars.Poses.pantry4),
    STARTKITCHENCENTERLINE(ChoreoVars.Poses.startKitchenCenterLine),
    STARTKITCHENOVEN(ChoreoVars.Poses.startKitchenOven),
    STARTKITCHENPANTRY(ChoreoVars.Poses.startKitchenPantry);

    public MaybeFlippedPose2d m_pose;

    StartingPositions(Pose2d pose) {
        m_pose = new MaybeFlippedPose2d(pose);


    }
}
