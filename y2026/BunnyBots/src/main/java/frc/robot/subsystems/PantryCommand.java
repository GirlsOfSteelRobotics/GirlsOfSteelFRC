package frc.robot.subsystems;

import com.gos.lib.tunables.CommandTab;
import frc.robot.enums.ElevatorHeights;
import frc.robot.enums.StartingPositions;
import org.wpilib.command2.Command;
import org.wpilib.command2.SubsystemBase;
import org.wpilib.telemetry.Telemetry;

public class PantryCommand extends SubsystemBase {
    private ElevatorHeights m_pantryHeight = ElevatorHeights.SHELF1;
    private StartingPositions m_pantryPosition = StartingPositions.PANTRY1;

    public void increasePantryPosition() {
        int currentOrdinal = m_pantryPosition.ordinal();
        if (currentOrdinal < 5) {
            createChangePantryPositionCommand(StartingPositions.values()[currentOrdinal + 1]);
        }
    }

    public void decreasePantryPosition() {
        int currentOrdinal = m_pantryPosition.ordinal();
        if (currentOrdinal > 1) {
            createChangePantryPositionCommand(StartingPositions.values()[currentOrdinal - 1]);
        }
    }

    public Command createIncreasePantryPosition() {
        return runOnce(this::increasePantryPosition);
    }

    public Command createDecreasePantryPosition() {
        return runOnce(this::decreasePantryPosition);
    }

    public Command createChangePantryHeightCommand(ElevatorHeights height) {
        return runOnce(() -> m_pantryHeight = height).ignoringDisable(true);
    }

    public Command createChangePantryPositionCommand(StartingPositions position) {
        return runOnce(() -> m_pantryPosition = position).ignoringDisable(true);
    }


    public ElevatorHeights getPantryHeight() {
        return m_pantryHeight;
    }

    public StartingPositions getPantryPosition() {
        return m_pantryPosition;
    }

    @Override
    public void periodic() {
        Telemetry.log("Current Pantry Height", m_pantryHeight.toString());
        Telemetry.log("Current Pantry Position", m_pantryPosition.toString());
    }

    public void selectPantryHeight() {
        CommandTab tab = new CommandTab("Pantry Height");
        tab.add("H1", createChangePantryHeightCommand(ElevatorHeights.SHELF1));
        tab.add("H2", createChangePantryHeightCommand(ElevatorHeights.SHELF2));
        tab.add("H3", createChangePantryHeightCommand(ElevatorHeights.SHELF3));
    }

    public void selectPantryPosition() {
        CommandTab tab = new CommandTab("Pantry Position");
        tab.add("P1", createChangePantryPositionCommand(StartingPositions.PANTRY1));
        tab.add("P2", createChangePantryPositionCommand(StartingPositions.PANTRY2));
        tab.add("P3", createChangePantryPositionCommand(StartingPositions.PANTRY3));
        tab.add("P4", createChangePantryPositionCommand(StartingPositions.PANTRY4));
        tab.add("P5", createChangePantryPositionCommand(StartingPositions.PANTRY5));
    }
}
