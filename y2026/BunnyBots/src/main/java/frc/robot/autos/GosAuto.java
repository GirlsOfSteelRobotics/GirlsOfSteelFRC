package frc.robot.autos;

import frc.robot.enums.AutoActions;
import frc.robot.enums.StartingPositions;
import org.wpilib.command2.SequentialCommandGroup;

import java.util.List;


public class GosAuto extends SequentialCommandGroup {
    private final StartingPositions m_startingPosition;
    private final List<AutoActions> m_autoActions;

    public GosAuto(StartingPositions startingPositions, List<AutoActions> autoactions) {
        m_startingPosition = startingPositions;
        m_autoActions = autoactions;
    }

    public StartingPositions getStartingLocation() {
        return m_startingPosition;
    }

    public List<AutoActions> getAutoActions() {
        return m_autoActions;
    }
}
