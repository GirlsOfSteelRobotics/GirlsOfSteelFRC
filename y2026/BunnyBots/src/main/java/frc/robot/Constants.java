// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
    // Competition Settings
    public static final boolean DEFAULT_CONSTANT_PROPERTIES = false;
    public static final boolean IS_COMPETITION_ROBOT = false;

    // Joysticks
    public static final int DRIVER_CONTROLLER_PORT = 0;
    public static final int OPERATOR_CONTROLLER_PORT = 1;
    public static final int LED_JOYSTICK = 2;

    // CAN
    // if you're facing the PDH, the elevator leader motor is on the right, and the follower is on the left
    public static final int OUTTAKE_MOTOR = 1;
    public static final int ELEVATOR_FOLLOW_MOTOR_ID = 18;
    public static final int ELEVATOR_MOTOR_ID = 14;
    public static final int CAN_RANGE_ID = 2;

    // SmartIO
    public static final int BEAM_BREAK1 = 0;
    public static final int BEAM_BREAK2 = 1;
    public static final int BEAM_BREAK3 = 5;
    public static final int LED_PORT = 2;
}
