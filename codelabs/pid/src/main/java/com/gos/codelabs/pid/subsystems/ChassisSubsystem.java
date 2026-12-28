package com.gos.codelabs.pid.subsystems;

import org.wpilib.hardware.bus.CANPort;
import com.gos.codelabs.pid.Constants;
import com.gos.codelabs.pid.Constants.DrivetrainConstants;
import com.gos.lib.properties.pid.PidProperty;
import com.gos.lib.rev.properties.pid.RevPidPropertyBuilder;
import com.revrobotics.spark.SparkLowLevel.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkClosedLoopController.ArbFFUnits;
import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.kinematics.DifferentialDriveOdometry;
import org.wpilib.math.util.Units;
import org.wpilib.hardware.imu.OnboardIMU;
import org.wpilib.framework.RobotBase;
import org.wpilib.drive.DifferentialDrive;
import org.wpilib.smartdashboard.Field2d;
import org.wpilib.telemetry.Telemetry;
import org.wpilib.command2.SubsystemBase;
import org.snobotv2.module_wrappers.rev.RevEncoderSimWrapper;
import org.snobotv2.module_wrappers.rev.RevMotorControllerSimWrapper;
import org.snobotv2.module_wrappers.wpi.OnboardIMUWrapper;
import org.snobotv2.sim_wrappers.DifferentialDrivetrainSimWrapper;

@SuppressWarnings("PMD.TooManyFields")
public class ChassisSubsystem extends SubsystemBase {

    private static final ClosedLoopSlot PID_SLOT_VELOCITY = ClosedLoopSlot.kSlot0;
    private static final ClosedLoopSlot PID_SLOT_SMART_MOTION = ClosedLoopSlot.kSlot1;
    private static final ClosedLoopSlot PID_SLOT_POSITION = ClosedLoopSlot.kSlot2;

    public static final double DEFAULT_ALLOWABLE_POSITION_ERROR = Units.inchesToMeters(.5);

    private final SparkMax m_leftDriveA;
    private final SparkMax m_rightDriveA;
    private final RelativeEncoder m_leftEncoder;
    private final RelativeEncoder m_rightEncoder;
    private final SparkClosedLoopController m_leftPid;
    private final SparkClosedLoopController m_rightPid;
    private final PidProperty m_leftVelocityPidProperty;
    private final PidProperty m_rightVelocityPidProperty;
    private final PidProperty m_leftSmartMotionPidProperty;
    private final PidProperty m_rightSmartMotionPidProperty;
    private final PidProperty m_leftPositionPidProperty;
    private final PidProperty m_rightPositionPidProperty;

    private final DifferentialDrive m_differentialDrive;
    private final DifferentialDriveOdometry m_odometry;
    private final Field2d m_field;

    private final OnboardIMU m_gyro;

    private DifferentialDrivetrainSimWrapper m_simulator;

    @SuppressWarnings("PMD.CloseResource")
    public ChassisSubsystem() {

        m_leftDriveA = new SparkMax(CANPort.CAN_S0, Constants.CAN_CHASSIS_LEFT_A, MotorType.kBrushless);
        SparkMax leftDriveB = new SparkMax(CANPort.CAN_S0, Constants.CAN_CHASSIS_LEFT_B, MotorType.kBrushless);

        SparkMaxConfig leftDriveAConfig = new SparkMaxConfig();
        SparkMaxConfig leftDriveBConfig = new SparkMaxConfig();
        leftDriveBConfig.follow(m_leftDriveA);

        m_rightDriveA = new SparkMax(CANPort.CAN_S0, Constants.CAN_CHASSIS_RIGHT_A, MotorType.kBrushless);
        SparkMax rightDriveB = new SparkMax(CANPort.CAN_S0, Constants.CAN_CHASSIS_RIGHT_B, MotorType.kBrushless);
        SparkMaxConfig rightDriveAConfig = new SparkMaxConfig();
        SparkMaxConfig rightDriveBConfig = new SparkMaxConfig();
        rightDriveBConfig.follow(m_rightDriveA);
        rightDriveAConfig.inverted(true);

        m_leftEncoder = m_leftDriveA.getEncoder();
        m_rightEncoder = m_rightDriveA.getEncoder();
        m_leftPid = m_leftDriveA.getClosedLoopController();
        m_rightPid = m_rightDriveA.getClosedLoopController();
        m_leftVelocityPidProperty = setupVelocityPidConstants(m_leftDriveA, leftDriveAConfig);
        m_rightVelocityPidProperty = setupVelocityPidConstants(m_rightDriveA, rightDriveAConfig);
        m_leftSmartMotionPidProperty = setupSmartMotionPidConstants(m_leftDriveA, leftDriveAConfig);
        m_rightSmartMotionPidProperty = setupSmartMotionPidConstants(m_rightDriveA, rightDriveAConfig);
        m_leftPositionPidProperty = setupPositionPidConstants(m_leftDriveA, leftDriveAConfig);
        m_rightPositionPidProperty = setupPositionPidConstants(m_rightDriveA, rightDriveAConfig);

        m_gyro = new OnboardIMU(OnboardIMU.MountOrientation.FLAT);

        m_differentialDrive = new DifferentialDrive(m_leftDriveA, m_rightDriveA);

        m_odometry = new DifferentialDriveOdometry(new Rotation2d(), 0, 0);
        m_field = new Field2d();

        if (RobotBase.isSimulation()) {
            m_simulator = new DifferentialDrivetrainSimWrapper(
                    DrivetrainConstants.createSim(),
                    new RevMotorControllerSimWrapper(m_leftDriveA, DrivetrainConstants.DRIVE_GEARBOX),
                    new RevMotorControllerSimWrapper(m_rightDriveA, DrivetrainConstants.DRIVE_GEARBOX),
                    RevEncoderSimWrapper.create(m_leftDriveA),
                    RevEncoderSimWrapper.create(m_rightDriveA),
                    new OnboardIMUWrapper(m_gyro));
            m_simulator.setRightInverted(false);
        }

        m_leftDriveA.configure(leftDriveAConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        leftDriveB.configure(leftDriveBConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        m_rightDriveA.configure(rightDriveAConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        rightDriveB.configure(rightDriveBConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    private PidProperty setupVelocityPidConstants(SparkMax motor, SparkMaxConfig config) {
        return new RevPidPropertyBuilder("Chassis.vel", false, motor, config, PID_SLOT_VELOCITY)
                .addP(0)
                .addFF(0)
                .build();
    }

    private PidProperty setupPositionPidConstants(SparkMax motor, SparkMaxConfig config) {
        return new RevPidPropertyBuilder("Chassis.pos", false, motor, config, PID_SLOT_POSITION)
                .addP(0)
                .addD(0)
                .build();
    }

    private PidProperty setupSmartMotionPidConstants(SparkMax motor, SparkMaxConfig config) {
        return new RevPidPropertyBuilder("Chassis.sm", false, motor, config, PID_SLOT_SMART_MOTION)
                .addP(0)
                .addFF(0)
                .addMaxAcceleration(0)
                .addMaxVelocity(0)
                .build();
    }

    public void setThrottle(double speed) {
        setSpeedAndSteer(speed, 0);
    }

    public void setSpin(double spin) {
        setSpeedAndSteer(0, spin);
    }

    public void setSpeedAndSteer(double speed, double steer) {
        m_differentialDrive.arcadeDrive(speed, steer);
    }

    public void stop() {
        setSpeedAndSteer(0, 0);
    }

    @Override
    public void periodic() {
        Telemetry.log("Field", m_field);

        m_odometry.update(
                m_gyro.getRotation2d(),
                getLeftDistance(),
                getRightDistance());
        m_field.setRobotPose(m_odometry.getPose());

        m_leftVelocityPidProperty.updateIfChanged();
        m_rightVelocityPidProperty.updateIfChanged();
        m_leftSmartMotionPidProperty.updateIfChanged();
        m_rightSmartMotionPidProperty.updateIfChanged();
        m_leftPositionPidProperty.updateIfChanged();
        m_rightPositionPidProperty.updateIfChanged();

        Telemetry.log("Left Drive", m_leftDriveA.getThrottle());
        Telemetry.log("Right Drive", m_rightDriveA.getThrottle());
        Telemetry.log("Left Distance", getLeftDistance());
        Telemetry.log("Right Distance", getRightDistance());
        Telemetry.log("Left Velocity", getLeftVelocity());
        Telemetry.log("Right Velocity", getRightVelocity());
    }

    @Override
    public void simulationPeriodic() {
        m_simulator.update();
    }

    public double getHeading() {
        return m_gyro.getRotation2d().getDegrees();
    }

    public double getLeftDistance() {
        return m_leftEncoder.getPosition().get();
    }

    public double getRightDistance() {
        return m_rightEncoder.getPosition().get();
    }

    public double getLeftVelocity() {
        return m_leftEncoder.getVelocity().get();
    }

    public double getRightVelocity() {
        return m_rightEncoder.getVelocity().get();
    }

    public double getAverageDistance() {
        return (getLeftDistance() + getRightDistance()) / 2;
    }

    public void driveDistanceCustomControl(double goal) {
        // TODO implement
        m_differentialDrive.feed();
    }

    public void driveDistancePositionControl(double leftDistance, double rightDistance) {
        m_leftPid.setSetpoint(leftDistance, ControlType.kPosition, PID_SLOT_POSITION);
        m_rightPid.setSetpoint(rightDistance, ControlType.kPosition, PID_SLOT_POSITION);
        m_differentialDrive.feed();

        Telemetry.log("Left Position Goal", leftDistance);
        Telemetry.log("Right Position Goal", rightDistance);
    }

    public void driveDistanceSmartMotionControl(double leftDistance, double rightDistance) {
        m_leftPid.setSetpoint(leftDistance, ControlType.kMAXMotionPositionControl, PID_SLOT_SMART_MOTION);
        m_rightPid.setSetpoint(rightDistance, ControlType.kMAXMotionPositionControl, PID_SLOT_SMART_MOTION);
        m_differentialDrive.feed();

        Telemetry.log("Left SM Goal", leftDistance);
        Telemetry.log("Right SM Goal", rightDistance);
    }

    public void driveWithVelocity(double leftVelocity, double rightVelocity) {
        driveWithVelocity(leftVelocity, rightVelocity, 0, 0);
    }

    public void driveWithVelocity(double leftVelocity, double rightVelocity, double leftAccelMpss, double rightAccelMpss) {

        double staticFrictionLeft = Constants.DrivetrainConstants.KS_VOLTS * Math.signum(leftVelocity);
        double staticFrictionRight = Constants.DrivetrainConstants.KS_VOLTS * Math.signum(rightVelocity);
        double accelerationLeft = Constants.DrivetrainConstants.KA_VOLT_SECONDS_SQUARED_PER_METER * Math.signum(leftAccelMpss);
        double accelerationRight = Constants.DrivetrainConstants.KA_VOLT_SECONDS_SQUARED_PER_METER * Math.signum(rightAccelMpss);

        double arbLeft = staticFrictionLeft + accelerationLeft;
        double arbRight = staticFrictionRight + accelerationRight;

        ArbFFUnits arbUnit = ArbFFUnits.kVoltage;

        m_leftPid.setSetpoint(leftVelocity, ControlType.kVelocity, PID_SLOT_VELOCITY, arbLeft, arbUnit);
        m_rightPid.setSetpoint(rightVelocity, ControlType.kVelocity, PID_SLOT_VELOCITY, arbRight, arbUnit);
        m_differentialDrive.feed();

        Telemetry.log("Left Velocity Goal", leftVelocity);
        Telemetry.log("Right Velocity Goal", rightVelocity);
    }

    public Pose2d getPose() {
        return m_odometry.getPose();
    }

    public void resetOdometry(Pose2d pose) {
        m_leftEncoder.setPosition(0);
        m_rightEncoder.setPosition(0);
        m_odometry.resetPosition(m_gyro.getRotation2d(), m_leftEncoder.getPosition().get(), m_rightEncoder.getPosition().get(), pose);
        m_simulator.resetOdometry(pose);
    }
}
