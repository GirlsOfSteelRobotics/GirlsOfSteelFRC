package frc.robot;


import com.gos.lib.properties.TunableTransform3d;
import org.wpilib.math.geometry.Rotation3d;
import org.wpilib.math.geometry.Transform3d;
import org.wpilib.math.geometry.Translation3d;
import org.wpilib.math.util.Units;


public class RobotExtrinsic {

    public static final double ROBOT_WIDTH = Units.inchesToMeters(23);
    public static final double ROBOT_LENGTH = Units.inchesToMeters(31);


    public static final TunableTransform3d BACK_RIGHT_CAMERA = new TunableTransform3d(false, "CameraExtrinsics/BackRightCamera", new Transform3d(
        new Translation3d(
            Units.inchesToMeters(-6),
            Units.inchesToMeters(-12.5),
            Units.inchesToMeters(7.5)),
        new Rotation3d(
            Math.toRadians(0),
            Math.toRadians(-10),
            Math.toRadians(-157)) //tbd
        ));
    public static final TunableTransform3d FRONT_RIGHT_CAMERA = new TunableTransform3d(false, "CameraExtrinsics/FrontRightCamera", new Transform3d(
        new Translation3d(
            Units.inchesToMeters(6.5),
            Units.inchesToMeters(-12),
            Units.inchesToMeters(7.5)),
        new Rotation3d(
            Math.toRadians(0),
            Math.toRadians(-10),
            Math.toRadians(-157)) //tbd
    ));
    public static final TunableTransform3d BACK_LEFT_CAMERA = new TunableTransform3d(false, "CameraExtrinsics/BackLeftCamera", new Transform3d(
        new Translation3d(
            Units.inchesToMeters(-7),
            Units.inchesToMeters(12.5),
            Units.inchesToMeters(7.5)),
        new Rotation3d(
            Math.toRadians(0),
            Math.toRadians(-10),
            Math.toRadians(-157)) //tbd
    ));
    public static final TunableTransform3d FRONT_LEFT_CAMERA = new TunableTransform3d(false, "CameraExtrinsics/FrontLeftCamera", new Transform3d(
        new Translation3d(
            Units.inchesToMeters(8),
            Units.inchesToMeters(12.5),
            Units.inchesToMeters(7.5)),
        new Rotation3d(
            Math.toRadians(0),
            Math.toRadians(-10),
            Math.toRadians(-157)) //tbd
    ));

}
