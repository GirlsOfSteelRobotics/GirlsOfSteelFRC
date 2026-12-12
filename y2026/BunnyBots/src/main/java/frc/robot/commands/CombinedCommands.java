package frc.robot.commands;

import com.gos.lib.properties.GosDoubleProperty;
import frc.robot.enums.ElevatorHeights;
import frc.robot.subsystems.ElevatorSubsystem;
import frc.robot.subsystems.OuttakeSubsystem;
import org.wpilib.command2.Command;

public class CombinedCommands {
    private final ElevatorSubsystem m_elevatorSubsystem;
    private final OuttakeSubsystem m_outtakeSubsystem;
    private static final GosDoubleProperty OUTTAKE_RUN_TIME_TO_SCORE = new GosDoubleProperty(false, "OuttakeRunTimeToScore", 1);

    public CombinedCommands(ElevatorSubsystem elevator, OuttakeSubsystem outtake) {
        m_elevatorSubsystem = elevator;
        m_outtakeSubsystem = outtake;

    }

    public Command scorePantry(ElevatorHeights height) {
        return m_elevatorSubsystem.createMoveElevatorToHeightCommand(height).until(m_elevatorSubsystem::isAtGoalHeight)
            .andThen(m_outtakeSubsystem.createOuttakeScorePantryCommand().withTimeout(OUTTAKE_RUN_TIME_TO_SCORE.getValue()));

    }

    public Command scoreOven() {
        return m_elevatorSubsystem.createMoveElevatorToHeightCommand(ElevatorHeights.OVENHEIGHT).until(m_elevatorSubsystem::isAtGoalHeight)
            .andThen(m_outtakeSubsystem.createOuttakeScoreOvenCommand()
            .withTimeout(OUTTAKE_RUN_TIME_TO_SCORE.getValue()));
    }

    public Command goDown() {
        return m_elevatorSubsystem.createMoveElevatorToHeightCommand(ElevatorHeights.OVENHEIGHT).until(m_elevatorSubsystem::isAtGoalHeight);
    }
}
