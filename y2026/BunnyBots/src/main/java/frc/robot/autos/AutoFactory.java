package frc.robot.autos;

import frc.robot.commands.CombinedCommands;
import frc.robot.enums.ElevatorHeights;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;
import org.wpilib.tunable.Selectable;
import org.wpilib.tunable.Tunables;

public class AutoFactory {
    private final Selectable<GosAuto> m_chooser;

    public AutoFactory(ChassisSubsystem chassisSubsystem, CombinedCommands commands) {
        m_chooser = new Selectable<>();

        m_chooser.add("Mid Kitchen -> (H3, P1) & (H3, P2) -> Center Line", new StartCenterToPantryRowThenCenterline(chassisSubsystem, commands, StartingPositions.PANTRY1, StartingPositions.PANTRY2, ElevatorHeights.SHELF3));
        m_chooser.add("Mid Kitchen -> (H3, P5) & (H3, P4) -> Center Line", new StartCenterToPantryRowThenCenterline(chassisSubsystem, commands, StartingPositions.PANTRY5, StartingPositions.PANTRY4, ElevatorHeights.SHELF3));

        m_chooser.add("Mid Kitchen -> (H3, P1) & (H2, P1) -> Center Line", new StartCenterToPantryColumnThenCenterline(chassisSubsystem, commands, ElevatorHeights.SHELF3, ElevatorHeights.SHELF2, StartingPositions.PANTRY1));
        m_chooser.add("Mid Kitchen -> (H2, P5) & (H1, P5) -> Center Line", new StartCenterToPantryColumnThenCenterline(chassisSubsystem, commands, ElevatorHeights.SHELF2, ElevatorHeights.SHELF1, StartingPositions.PANTRY5));

        m_chooser.add("Mid Kitchen -> Center Line", new StartCenterToCenterLine(chassisSubsystem));
        m_chooser.add("Mid Kitchen -> Oven -> Center Line", new StartCenterToOvenThenCenterline(chassisSubsystem, commands));
        m_chooser.add("Oven -> Centerline", new StartOvenToCenterline(chassisSubsystem, commands));

        m_chooser.add("(H3, P1) & (H3, P2) -> Center Line", new StartPantryRowToCenterline(chassisSubsystem, commands, StartingPositions.PANTRY1, StartingPositions.PANTRY2, ElevatorHeights.SHELF3));
        m_chooser.add("(H3, P5) & (H3, P4) -> Center Line", new StartPantryRowToCenterline(chassisSubsystem, commands, StartingPositions.PANTRY5, StartingPositions.PANTRY4, ElevatorHeights.SHELF3));

        m_chooser.add("(H3, P1) & (H2, P1) -> Center Line", new StartPantryColumnToCenterline(chassisSubsystem, commands, ElevatorHeights.SHELF3, ElevatorHeights.SHELF2, StartingPositions.PANTRY1));
        m_chooser.add("(H2, P5) & (H1, P5) -> Center Line", new StartPantryColumnToCenterline(chassisSubsystem, commands, ElevatorHeights.SHELF2, ElevatorHeights.SHELF1, StartingPositions.PANTRY5));

        Tunables.publish("Autos", m_chooser);
    }

    public GosAuto getSelectedAuto() {
        return m_chooser.getSelected();
    }
}
