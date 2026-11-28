package frc.robot.autos;

import frc.robot.subsystems.ChassisSubsystem;
import org.wpilib.telemetry.Telemetry;
import org.wpilib.tunable.Selectable;

public class AutoFactory {
    private final Selectable<GosAuto> m_chooser;

    public AutoFactory(ChassisSubsystem chassisSubsystem) {
        m_chooser = new Selectable<>();

        m_chooser.add("Kitchen -> Center Line", new KitchenToCenterLine(chassisSubsystem));

        Telemetry.log("Autos", m_chooser);
    }

    public GosAuto getSelectedAuto() {
        return m_chooser.getSelected();
    }
}
