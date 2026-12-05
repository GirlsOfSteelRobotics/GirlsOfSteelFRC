package frc.robot.enums;

import org.wpilib.math.util.Units;

public enum ElevatorHeights {
    OVENHEIGHT(Units.inchesToMeters(0)),
    SHELF1(Units.inchesToMeters(23)),
    SHELF2(Units.inchesToMeters(35)),
    SHELF3(Units.inchesToMeters(53));

    public double m_height;

    ElevatorHeights(double height) {
        m_height = height;
    }

}
//top is 53
//middle 24
//bottom is 20
