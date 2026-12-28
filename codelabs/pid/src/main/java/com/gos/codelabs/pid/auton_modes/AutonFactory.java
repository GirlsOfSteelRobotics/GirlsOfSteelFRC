package com.gos.codelabs.pid.auton_modes;

import org.wpilib.command2.Command;
import org.wpilib.tunable.Selectable;
import org.wpilib.tunable.Tunables;

public class AutonFactory {

    private final Selectable<Command> m_sendableChooser;

    @SuppressWarnings("PMD.UnusedFormalParameter")
    public AutonFactory() {
        m_sendableChooser = new Selectable<>();

        Tunables.publish("Auto Chooser", m_sendableChooser);
    }

    public Command getAutonMode() {
        return m_sendableChooser.getSelected();
    }
}
