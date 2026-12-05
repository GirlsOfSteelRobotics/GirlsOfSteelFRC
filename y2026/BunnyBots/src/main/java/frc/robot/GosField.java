package frc.robot;

import com.gos.lib.field.BaseGosField;
import org.wpilib.math.geometry.Pose2d;
import org.wpilib.smartdashboard.FieldObject2d;

public class GosField extends BaseGosField {
    protected final FieldObject2d m_oldPoseEstimator;

    public GosField() {
        super(FieldConstants.FIELD);

        m_oldPoseEstimator = m_field2d.getObject("OldPoseEstimator");
    }

    public void setOldPoseEstimator(Pose2d pose) {
        m_oldPoseEstimator.setPose(pose);
    }
}
