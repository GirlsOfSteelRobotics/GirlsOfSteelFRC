package com.gos.codelabs.pid.commands;

import com.gos.codelabs.pid.subsystems.PunchSubsystem;
import org.wpilib.command2.Command;

public class MovePunchCommand extends Command {

    private final PunchSubsystem m_punch;
    private final boolean m_extendPunch;

    public MovePunchCommand(PunchSubsystem punch, boolean extendPunch) {
        m_punch = punch;
        m_extendPunch = extendPunch;

        addRequirements(m_punch);
    }

    @Override
    public void execute() {
        if (m_extendPunch) {
            m_punch.extend();
        } else {
            m_punch.retract();
        }
    }
}
