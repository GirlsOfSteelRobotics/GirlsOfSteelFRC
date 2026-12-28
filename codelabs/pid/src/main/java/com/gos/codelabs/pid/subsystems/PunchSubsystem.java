package com.gos.codelabs.pid.subsystems;

import org.wpilib.hardware.bus.CANPort;
import com.gos.codelabs.pid.Constants;
import com.gos.codelabs.pid.SmartDashboardNames;
import org.wpilib.networktables.NetworkTable;
import org.wpilib.networktables.NetworkTableEntry;
import org.wpilib.networktables.NetworkTableInstance;
import org.wpilib.hardware.pneumatic.PneumaticsModuleType;
import org.wpilib.hardware.pneumatic.Solenoid;
import org.wpilib.command2.SubsystemBase;

public class PunchSubsystem extends SubsystemBase {

    private final Solenoid m_punchSolenoid;

    private final NetworkTableEntry m_isPunchExtendedEntry;

    public PunchSubsystem() {
        m_punchSolenoid = new Solenoid(CANPort.CAN_S0, PneumaticsModuleType.CTRE_PCM, Constants.SOLENOID_PUNCH);

        NetworkTable table = NetworkTableInstance.getDefault().getTable(SmartDashboardNames.SUPER_STRUCTURE_TABLE_NAME + "/" + SmartDashboardNames.PUNCH_TABLE_NAME);
        m_isPunchExtendedEntry = table.getEntry(SmartDashboardNames.PUNCH_IS_EXTENDED);
    }

    @Override
    public void periodic() {
        m_isPunchExtendedEntry.setBoolean(isExtended());
    }

    public boolean isExtended() {
        return m_punchSolenoid.get();
    }

    public void extend() {
        m_punchSolenoid.set(true);
    }

    public void retract() {
        m_punchSolenoid.set(false);
    }
}
