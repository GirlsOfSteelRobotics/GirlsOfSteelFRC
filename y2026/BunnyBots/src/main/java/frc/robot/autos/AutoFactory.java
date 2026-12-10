package frc.robot.autos;

import frc.robot.commands.CombinedCommands;
import frc.robot.enums.ElevatorHeights;
import frc.robot.subsystems.ChassisSubsystem;
import frc.robot.subsystems.ElevatorSubsystem;
import org.wpilib.tunable.Selectable;
import org.wpilib.tunable.Tunables;

public class AutoFactory {
    private final Selectable<GosAuto> m_chooser;

    public AutoFactory(ChassisSubsystem chassisSubsystem, ElevatorSubsystem elevatorSubsystem, CombinedCommands commands) {
        m_chooser = new Selectable<>();

        m_chooser.add("Mid Kitchen -> Center Line", new StartCenterToCenterLine(chassisSubsystem));
        m_chooser.add("Mid Kitchen -> H1, P2 -> Center Line", new StartCenterToPantryPos2ThenCenterline(chassisSubsystem, commands, ElevatorHeights.SHELF1));
        m_chooser.add("Mid Kitchen -> H2, P2 -> Center Line", new StartCenterToPantryPos2ThenCenterline(chassisSubsystem, commands, ElevatorHeights.SHELF2));
        m_chooser.add("Mid Kitchen -> H3, P2 -> Center Line", new StartCenterToPantryPos2ThenCenterline(chassisSubsystem, commands, ElevatorHeights.SHELF3));
        m_chooser.add("Mid Kitchen -> Oven -> Center Line", new StartCenterToOvenThenCenterline(chassisSubsystem, commands));
        m_chooser.add("Oven -> Centerline", new StartOvenToCenterline(chassisSubsystem, commands));
        m_chooser.add("H1, P2 -> Center Line", new StartPantry2ToCenterline(chassisSubsystem, ElevatorHeights.SHELF1, commands));
        m_chooser.add("H2, P2 -> Center Line", new StartPantry2ToCenterline(chassisSubsystem, ElevatorHeights.SHELF2, commands));
        m_chooser.add("H3, P2 -> Center Line", new StartPantry2ToCenterline(chassisSubsystem, ElevatorHeights.SHELF3, commands));
        m_chooser.add("H1, P5 -> Center Line", new StartPantry5ToCenterline(chassisSubsystem, ElevatorHeights.SHELF1, commands));
        m_chooser.add("H2, P5 -> Center Line", new StartPantry5ToCenterline(chassisSubsystem, ElevatorHeights.SHELF2, commands));
        m_chooser.add("H3, P5 -> Center Line", new StartPantry5ToCenterline(chassisSubsystem, ElevatorHeights.SHELF3, commands));

        Tunables.publish("Autos", m_chooser);
    }

    public GosAuto getSelectedAuto() {
        return m_chooser.getSelected();
    }
}
