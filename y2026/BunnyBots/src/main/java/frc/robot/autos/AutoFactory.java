package frc.robot.autos;

import frc.robot.commands.CombinedCommands;
import frc.robot.enums.ElevatorHeights;
import frc.robot.subsystems.ChassisSubsystem;
import frc.robot.subsystems.ElevatorSubsystem;
import org.wpilib.telemetry.Telemetry;
import org.wpilib.tunable.Selectable;
import org.wpilib.tunable.Tunables;

public class AutoFactory {
    private final Selectable<GosAuto> m_chooser;

    public AutoFactory(ChassisSubsystem chassisSubsystem, ElevatorSubsystem elevatorSubsystem, CombinedCommands commands) {
        m_chooser = new Selectable<>();

        m_chooser.add("Kitchen -> Center Line", new KitchenToCenterLine(chassisSubsystem));
        m_chooser.add("shelf 1", new KitchenToPantry(chassisSubsystem, commands, ElevatorHeights.SHELF1));
        m_chooser.add("shelf 2", new KitchenToPantry(chassisSubsystem, commands, ElevatorHeights.SHELF2));
        m_chooser.add("shelf 3", new KitchenToPantry(chassisSubsystem, commands, ElevatorHeights.SHELF3));
        m_chooser.add("oven height", new KitchenToOven(chassisSubsystem, commands));
        m_chooser.add("Kitchen -> Ramp", new KitchenToRamp(chassisSubsystem));
        m_chooser.add("Oven -> Centerline", new OvenToCenterline(chassisSubsystem));

        Tunables.publish("Autos", m_chooser);
    }

    public GosAuto getSelectedAuto() {
        return m_chooser.getSelected();
    }
}
