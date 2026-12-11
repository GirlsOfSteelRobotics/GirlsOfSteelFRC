package frc.robot.subsystems;

import com.gos.lib.led.driverstation.DriverStationLedDriver;
import frc.robot.Constants;
import frc.robot.autos.AutoFactory;
import frc.robot.led_patterns.DisabledPatterns;
import frc.robot.led_patterns.DriverStationPatterns;
import frc.robot.led_patterns.EnabledPatterns;
import org.wpilib.command2.SubsystemBase;
import org.wpilib.driverstation.internal.DriverStationBackend;
import org.wpilib.hardware.led.AddressableLED;
import org.wpilib.hardware.led.AddressableLEDBuffer;

public class LEDSubsystem extends SubsystemBase {
    private static final int MAX_INDEX_LED = 59;
    private final AddressableLEDBuffer m_addressMe;
    protected final AddressableLED m_led;

    private final EnabledPatterns m_enabledPatterns;
    private final DriverStationPatterns m_driverStationPatterns;
    private final DisabledPatterns m_disabledPatterns;

    public LEDSubsystem(ChassisSubsystem chassis, ElevatorSubsystem elevator, PantryCommand pantryCommand, OuttakeSubsystem outtake, AutoFactory autoFactory) {

        m_addressMe = new AddressableLEDBuffer(MAX_INDEX_LED);
        m_led = new AddressableLED(Constants.LED_PORT);

        m_led.setLength(m_addressMe.getLength());
        m_led.setData((m_addressMe));

        m_enabledPatterns = new EnabledPatterns(m_addressMe, chassis, pantryCommand);
        m_driverStationPatterns = new DriverStationPatterns(new DriverStationLedDriver(Constants.LED_JOYSTICK), outtake);
        m_disabledPatterns = new DisabledPatterns(m_addressMe, autoFactory);
    }

    @Override
    public void periodic() {
        clearLEDs();
        if (DriverStationBackend.isEnabled()) {
            m_enabledPatterns.writeLEDs();
        }
        if (DriverStationBackend.isDisabled()) {
            m_disabledPatterns.writeLEDs();
        }

        m_led.setData(m_addressMe);
        m_driverStationPatterns.writeLEDs();
    }


    public void clearLEDs() {
        for (int i = 0; i < MAX_INDEX_LED; i++) {
            m_addressMe.setRGB(i, 0, 0, 0);
        }

    }
}

