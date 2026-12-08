package frc.robot.subsystems;

import com.gos.lib.logging.LoggingUtil;
import com.gos.lib.properties.GosDoubleProperty;
import org.wpilib.command2.SubsystemBase;
import org.wpilib.hardware.bus.CANPort;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.gos.lib.tunables.CommandTab;
import org.wpilib.command2.Command;
import frc.robot.Constants;
import org.wpilib.hardware.discrete.DigitalInput;

public class OuttakeSubsystem extends SubsystemBase {
    private final SparkFlex m_motor;
    private final GosDoubleProperty m_scoreOvenSpeed = new GosDoubleProperty(Constants.DEFAULT_CONSTANT_PROPERTIES, "Outtake: Score Oven Speed", 0.67);
    private final GosDoubleProperty m_scorePantrySpeed = new GosDoubleProperty(Constants.DEFAULT_CONSTANT_PROPERTIES, "Outtake: Score Pantry Speed", 0.45);
    private final GosDoubleProperty m_reverseSpeed = new GosDoubleProperty(Constants.DEFAULT_CONSTANT_PROPERTIES, "Outtake: Reverse Speed", -1);
    private final DigitalInput m_beamBreak1;
    private final DigitalInput m_beamBreak2;
    private final DigitalInput m_beamBreak3;

    private final LoggingUtil m_loggingUtil;

    private boolean m_carrotChange;
    private int m_numCarrotsLastLoop;

    public OuttakeSubsystem() {
        m_motor = new SparkFlex(CANPort.CAN_S1, Constants.OUTTAKE_MOTOR, MotorType.kBrushless);
        SparkMaxConfig followMotorConfig = new SparkMaxConfig();
        followMotorConfig.idleMode(IdleMode.kCoast);
        followMotorConfig.smartCurrentLimit(60);
        m_motor.configure(followMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        m_beamBreak1 = new DigitalInput(Constants.BEAM_BREAK1);
        m_beamBreak2 = new DigitalInput(Constants.BEAM_BREAK2);
        m_beamBreak3 = new DigitalInput(Constants.BEAM_BREAK3);

        m_loggingUtil = new LoggingUtil("Outtake");
        m_loggingUtil.addDouble("Carrots Last Loop", () -> m_numCarrotsLastLoop);
        m_loggingUtil.addBoolean("Was a carrot scored?", this::scoredOneCarrot);
        m_loggingUtil.addBoolean("Carrot in position 1", this::carrotOne);
        m_loggingUtil.addBoolean("Carrot in position 2", this::carrotTwo);
        m_loggingUtil.addBoolean("Carrot in position 3", this::carrotThree);
    }

    public boolean carrotOne() {
        return !m_beamBreak1.get();
    }

    public boolean carrotTwo() {
        return !m_beamBreak2.get();
    }

    public boolean carrotThree() {
        return !m_beamBreak3.get();
    }

    public void scoreOven() {
        m_motor.setThrottle(m_scoreOvenSpeed.getValue());
    }

    public void scorePantry() {
        m_motor.setThrottle(m_scorePantrySpeed.getValue());
    }

    public void reverse() {
        m_motor.setThrottle(m_reverseSpeed.getValue());
    }

    public void stop() {
        m_motor.stopMotor();
    }

    public int getCarrotNumbers() {
        int countCarrots = 0;
        if (!m_beamBreak1.get()) {
            countCarrots++;
        }
        if (!m_beamBreak2.get()) {
            countCarrots++;
        }
        if (!m_beamBreak3.get()) {
            countCarrots++;
        }
        return countCarrots;
    }

    public boolean scoredOneCarrot() {
        return m_carrotChange;
    }

    public void addOuttakeDebugCommands() {
        CommandTab tab = new CommandTab("Outtake");
        tab.add(createOuttakeScoreOvenCommand());
        tab.add(createOuttakeScorePantryCommand());
        tab.add(createOuttakeReverseCommand());
    }

    public Command createOuttakeScoreOvenCommand() {
        return runEnd(this::scoreOven, this::stop).withName("Score oven");
    }

    public Command createOuttakeScorePantryCommand() {
        return runEnd(this::scorePantry, this::stop).until(this::scoredOneCarrot).withName("Score pantry");
    }

    public Command createOuttakeReverseCommand() {
        return runEnd(this::reverse, this::stop).withName("Reverse");
    }

    @Override
    public void periodic() {
        m_carrotChange = getCarrotNumbers() < m_numCarrotsLastLoop;
        m_numCarrotsLastLoop = getCarrotNumbers();


    }
}
