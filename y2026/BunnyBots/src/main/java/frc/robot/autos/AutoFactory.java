package frc.robot.autos;

import org.wpilib.telemetry.Telemetry;
import org.wpilib.tunable.Selectable;

public class AutoFactory {
    private final Selectable<GosAuto> m_chooser;

    public AutoFactory() {
        m_chooser = new Selectable<>();

        Telemetry.log("Autos", m_chooser);
    }

    public GosAuto getSelectedAuto() {
        return m_chooser.getSelected();
    }
}
