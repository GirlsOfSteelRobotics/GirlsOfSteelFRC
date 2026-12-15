// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.gos.lib.pathing.ChoreoFileVersionPatch;
import frc.robot.autos.AutoFactory;
import frc.robot.commands.CombinedCommands;
import frc.robot.enums.ElevatorHeights;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.LEDSubsystem;
import frc.robot.subsystems.PantryCommand;
import org.wpilib.command2.button.CommandXboxController;
import org.wpilib.hardware.hal.AllianceStationID;
import org.wpilib.framework.RobotBase;
import org.wpilib.simulation.DriverStationSim;
import frc.robot.commands.JoystickFieldRelativeDriveCommand;
import frc.robot.commands.MoveElevatorWithJoystickCommand;
import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.ChassisSubsystem;
import frc.robot.subsystems.ElevatorSubsystem;
import org.wpilib.command2.Command;
import org.wpilib.command2.button.CommandNiDsXboxController;
import org.wpilib.command2.button.Trigger;
import frc.robot.subsystems.OuttakeSubsystem;
import frc.robot.subsystems.SuperStructureViz;


/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
    // The robot's subsystems and commands are defined here...
    private final ElevatorSubsystem m_elevatorSubsystem;
    private final OuttakeSubsystem m_outtakeSubsystem;
    private final ChassisSubsystem m_chassisSubsystem;
    private final AutoFactory m_autoFactory;
    private final CombinedCommands m_combinedCommands;

    private final SuperStructureViz m_superStructureViz; // NOPMD(UnusedPrivateField)
    private final LEDSubsystem m_ledSubsystem;  // NOPMD(UnusedPrivateField)
    private final PantryCommand m_pantryCommand;

    private final CommandXboxController m_driverController =
        new CommandXboxController(Constants.DRIVER_CONTROLLER_PORT);
    private final CommandXboxController m_operatorController =
        new CommandXboxController(Constants.OPERATOR_CONTROLLER_PORT);

    /**
     * The container for the robot. Contains subsystems, OI devices, and commands.
     */
    public RobotContainer() {
        // Must happen before anything loads a path or flips a pose
        FieldConstants.configurePathFlipping();

        // TODO(2027) Remove once PathPlannerLib can load Choreo 2026 trajectories
        ChoreoFileVersionPatch.apply();

        // Configure the trigger bindings
        m_chassisSubsystem = TunerConstants.createDrivetrain();
        m_outtakeSubsystem = new OuttakeSubsystem();
        m_elevatorSubsystem = new ElevatorSubsystem();
        m_combinedCommands = new CombinedCommands(m_elevatorSubsystem, m_outtakeSubsystem);

        m_autoFactory = new AutoFactory(m_chassisSubsystem, m_combinedCommands);
        m_superStructureViz = new SuperStructureViz(m_elevatorSubsystem, m_chassisSubsystem, m_outtakeSubsystem);

        m_chassisSubsystem.addChassisDebugCommands();
        m_outtakeSubsystem.addOuttakeDebugCommands();
        m_elevatorSubsystem.addElevatorDebugCommands(Constants.IS_COMPETITION_ROBOT);

        m_pantryCommand = new PantryCommand();
        m_ledSubsystem = new LEDSubsystem(m_chassisSubsystem, m_elevatorSubsystem, m_pantryCommand, m_outtakeSubsystem, m_autoFactory);


        configureBindings();
        if (RobotBase.isSimulation()) {
            DriverStationSim.setAllianceStationId(AllianceStationID.BLUE_1);
            DriverStationSim.setDsAttached(true);
            DriverStationSim.setEnabled(true);

        }

        m_pantryCommand.selectPantryHeight();
        m_pantryCommand.selectPantryPosition();

    }

    /**
     * Use this method to define your trigger->command mappings. Triggers can be created via the
     * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
     * predicate, or via the named factories in {@link
     * org.wpilib.command2.button.CommandGenericHID}'s subclasses for {@link
     * CommandNiDsXboxController Xbox}/{@link org.wpilib.command2.button.CommandNiDsPS4Controller
     * PS4} controllers or {@link org.wpilib.command2.button.CommandJoystick Flight
     * joysticks}.
     */
    private void configureBindings() {
        m_chassisSubsystem.setDefaultCommand(new JoystickFieldRelativeDriveCommand(m_chassisSubsystem, m_driverController));
        m_elevatorSubsystem.setDefaultCommand(new MoveElevatorWithJoystickCommand(m_elevatorSubsystem, m_operatorController));
        m_driverController.menu().and(m_driverController.view()).whileTrue(m_chassisSubsystem.createSeedFieldCentricCommand());

        m_driverController.leftTrigger().whileTrue(m_elevatorSubsystem.createMoveElevatorToHeightCommand(ElevatorHeights.SHELF3));
        m_driverController.leftBumper().whileTrue(m_elevatorSubsystem.createMoveElevatorToHeightCommand(ElevatorHeights.SHELF2));
        m_driverController.rightTrigger().whileTrue(m_elevatorSubsystem.createMoveElevatorToHeightCommand(ElevatorHeights.SHELF1));

        m_driverController.rightBumper().and(m_driverController.leftTrigger().negate()).and(m_driverController.leftBumper().negate()).and(m_driverController.rightTrigger().negate()).whileTrue(m_combinedCommands.scoreOven());
        m_driverController.rightBumper().and(m_driverController.leftBumper().or(m_driverController.leftTrigger().or(m_driverController.rightTrigger()))).whileTrue(m_outtakeSubsystem.createOuttakeScorePantryCommand());


        m_driverController.getHID().povDown().onTrue(m_chassisSubsystem.createLeftSmallManeuver());
        m_driverController.getHID().povUp().onTrue(m_chassisSubsystem.createRightSmallManeuver());
        m_driverController.getHID().povLeft().onTrue(m_chassisSubsystem.createForwardSmallManeuver());


        m_driverController.a().onTrue(m_elevatorSubsystem.createMoveElevatorToHeightCommand(0));

        m_driverController.x().whileTrue(m_chassisSubsystem.createDriveToClosestCarrotCommand());
        m_driverController.b().whileTrue(m_chassisSubsystem.createLineUpToWall());
        /*
        m_driverController.getHID().povUp().whileTrue(
            new DeferredCommand(() -> m_chassisSubsystem.createPathOnTheFly(m_pantryCommand.getPantryPosition().m_pose), Set.of(m_chassisSubsystem)));
        */
        m_driverController.y().whileTrue(m_chassisSubsystem.createPathOnTheFly(StartingPositions.OVEN.m_pose)
            .andThen(m_combinedCommands.scoreOven()));

        m_driverController.getHID().povRight().whileTrue(m_outtakeSubsystem.createOuttakeReverseCommand());

    }

    /**
     * Use this to pass the autonomous command to the main {@link Robot} class.
     *
     * @return the command to run in autonomous
     */
    public Command getAutonomousCommand() {
        return m_autoFactory.getSelectedAuto();
    }

}
