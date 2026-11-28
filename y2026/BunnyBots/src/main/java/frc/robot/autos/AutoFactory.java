package frc.robot.autos;


import org.wpilib.telemetry.Telemetry;

public class AutoFactory {
    private final Selectable<GosAuto> m_chooser;

    public AutoFactory(ChassisSubsystem chassisSubsystem) {
        m_chooser = new SendableChooser<>();

        m_chooser.addOption("Kitchen -> Center Line", new KitchenToCenterLine(chassisSubsystem));

        Telemetry.log("Autos", m_chooser);
    }

    public GosAuto getSelectedAuto() {
        return m_chooser.getSelected();
    }
}
