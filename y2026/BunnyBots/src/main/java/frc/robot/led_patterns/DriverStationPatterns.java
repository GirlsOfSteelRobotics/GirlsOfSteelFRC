package frc.robot.led_patterns;

import com.gos.lib.led.driverstation.DriverStationLedDriver;
import frc.robot.subsystems.OuttakeSubsystem;

public class DriverStationPatterns {
    private static final DriverStationLedDriver.BitField IS_CONNECTED_BIT = DriverStationLedDriver.BitField.ARDUINO_BIT_0;
    private static final DriverStationLedDriver.BitField CARROT1 = DriverStationLedDriver.BitField.ARDUINO_BIT_1;
    private static final DriverStationLedDriver.BitField CARROT2 = DriverStationLedDriver.BitField.ARDUINO_BIT_2;
    private static final DriverStationLedDriver.BitField CARROT3 = DriverStationLedDriver.BitField.ARDUINO_BIT_3;
    private final DriverStationLedDriver m_ledDriver;
    private final OuttakeSubsystem m_outtake;

    public DriverStationPatterns(DriverStationLedDriver ledDriver, OuttakeSubsystem outtake) {
        m_ledDriver = ledDriver;
        m_outtake = outtake;
    }

    public void writeLEDs() {
        m_ledDriver.setBit(IS_CONNECTED_BIT, true);

        m_ledDriver.setBit(CARROT1, m_outtake.carrotOne());
        m_ledDriver.setBit(CARROT2, m_outtake.carrotTwo());
        m_ledDriver.setBit(CARROT3, m_outtake.carrotThree());

        m_ledDriver.write();
    }
}
