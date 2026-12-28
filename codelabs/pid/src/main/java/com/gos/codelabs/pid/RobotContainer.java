// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package com.gos.codelabs.pid;

import com.gos.codelabs.pid.auton_modes.AutonFactory;
import com.gos.codelabs.pid.commands.DriveChassisHaloDrive;
import com.gos.codelabs.pid.commands.ElevatorToPositionCommand;
import com.gos.codelabs.pid.commands.ElevatorWithJoystickCommand;
import com.gos.codelabs.pid.commands.ShooterRpmCommand;
import com.gos.codelabs.pid.subsystems.ChassisSubsystem;
import com.gos.codelabs.pid.subsystems.ElevatorSubsystem;
import com.gos.codelabs.pid.subsystems.PunchSubsystem;
import com.gos.codelabs.pid.subsystems.ShooterSubsystem;
import org.wpilib.command2.Command;
import org.wpilib.command2.button.CommandXboxController;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
    private final CommandXboxController m_driverJoystick;
    private final CommandXboxController m_operatorJoystick;

    // Subsystems
    private final ChassisSubsystem m_chassisSubsystem;
    private final ElevatorSubsystem m_elevatorSubsystem;
    private final PunchSubsystem m_punchSubsystem;
    private final ShooterSubsystem m_shooterSubsystem;

    private final AutonFactory m_autonFactory;

    /**
     * The container for the robot. Contains subsystems, OI devices, and commands.
     */
    public RobotContainer() {
        m_chassisSubsystem = new ChassisSubsystem();
        m_elevatorSubsystem = new ElevatorSubsystem();
        m_punchSubsystem = new PunchSubsystem();
        m_shooterSubsystem = new ShooterSubsystem();

        m_driverJoystick = new CommandXboxController(0);
        m_operatorJoystick = new CommandXboxController(1);

        new CommandTester(this);
        m_autonFactory = new AutonFactory();

        configureButtonBindings();
    }


    private void configureButtonBindings() {
        // Chassis
        m_chassisSubsystem.setDefaultCommand(new DriveChassisHaloDrive(m_chassisSubsystem, m_driverJoystick.getController()));

        // Elevator
        m_elevatorSubsystem.setDefaultCommand(new ElevatorWithJoystickCommand(m_elevatorSubsystem, m_operatorJoystick.getController()));
        m_operatorJoystick.b().whileTrue(new ElevatorToPositionCommand(m_elevatorSubsystem, ElevatorSubsystem.Positions.LOW));
        m_operatorJoystick.y().whileTrue(new ElevatorToPositionCommand(m_elevatorSubsystem, ElevatorSubsystem.Positions.MID));
        m_operatorJoystick.x().whileTrue(new ElevatorToPositionCommand(m_elevatorSubsystem, ElevatorSubsystem.Positions.HIGH));

        // Shooter
        m_operatorJoystick.leftBumper().whileTrue(new ShooterRpmCommand(m_shooterSubsystem, 3200));
        m_operatorJoystick.rightBumper().whileTrue(new ShooterRpmCommand(m_shooterSubsystem, 2500));

    }

    /**
     * Use this to pass the autonomous command to the main {@link Robot} class.
     *
     * @return the command to run in autonomous
     */
    public Command getAutonomousCommand() {
        return m_autonFactory.getAutonMode();
    }

    public ElevatorSubsystem getElevator() {
        return m_elevatorSubsystem;
    }

    public ChassisSubsystem getChassis() {
        return m_chassisSubsystem;
    }

    public PunchSubsystem getPunch() {
        return m_punchSubsystem;
    }

    public ShooterSubsystem getShooter() {
        return m_shooterSubsystem;
    }
}
