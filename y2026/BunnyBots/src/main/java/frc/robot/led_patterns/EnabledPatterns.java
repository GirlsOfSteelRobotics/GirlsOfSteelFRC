package frc.robot.led_patterns;

import com.gos.lib.led.LEDBoolean;
import com.gos.lib.led.LEDPattern;
import com.gos.lib.led.LEDPatternLookup;
import com.gos.lib.led.LEDSolidColor;
import frc.robot.enums.ElevatorHeights;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;
import frc.robot.subsystems.PantryCommand;
import org.wpilib.hardware.led.AddressableLEDBuffer;
import org.wpilib.util.Color;

import java.util.HashMap;
import java.util.Map;

public class EnabledPatterns {
    // LED Indices
    public static final int CAN_SEE_WALL_START = 0;
    public static final int CAN_SEE_WALL_END = 4;
    public static final int HEIGHT_START = 5;
    public static final int HEIGHT_END = 15;
    public static final int POSITION_START = 16;
    public static final int POSITION_END = 24;

    private final ChassisSubsystem m_chassis;
    private final PantryCommand m_pantryCommand;
    private final LEDBoolean m_canSeeWall;
    private final Map<ElevatorHeights, LEDPattern> m_elevatorHeightMap = new HashMap<>();
    private final LEDPatternLookup<ElevatorHeights> m_elevatorHeightGoal;
    private final Map<StartingPositions, LEDPattern> m_pantryPositionMap = new HashMap<>();
    private final LEDPatternLookup<StartingPositions> m_pantryPositionGoal;

    public EnabledPatterns(AddressableLEDBuffer addressMe, ChassisSubsystem chassis, PantryCommand pantryCommand) {
        m_chassis = chassis;
        m_pantryCommand = pantryCommand;

        m_canSeeWall = new LEDBoolean(addressMe, CAN_SEE_WALL_START, CAN_SEE_WALL_END, Color.RED, Color.SEASHELL);
        m_elevatorHeightMap.put(ElevatorHeights.OVENHEIGHT, new LEDSolidColor(addressMe, HEIGHT_START, HEIGHT_END, Color.GOLD));
        m_elevatorHeightMap.put(ElevatorHeights.SHELF1, new LEDSolidColor(addressMe, HEIGHT_START, HEIGHT_END, Color.THISTLE));
        m_elevatorHeightMap.put(ElevatorHeights.SHELF2, new LEDSolidColor(addressMe, HEIGHT_START, HEIGHT_END, Color.MEDIUM_ORCHID));
        m_elevatorHeightMap.put(ElevatorHeights.SHELF3, new LEDSolidColor(addressMe, HEIGHT_START, HEIGHT_END, Color.INDIGO));
        m_elevatorHeightGoal = new LEDPatternLookup<>(addressMe, m_elevatorHeightMap);

        m_pantryPositionMap.put(StartingPositions.PANTRY1, new LEDSolidColor(addressMe, POSITION_START, POSITION_END, Color.PALE_TURQUOISE));
        m_pantryPositionMap.put(StartingPositions.PANTRY2, new LEDSolidColor(addressMe, POSITION_START, POSITION_END, Color.TURQUOISE));
        m_pantryPositionMap.put(StartingPositions.PANTRY3, new LEDSolidColor(addressMe, POSITION_START, POSITION_END, Color.SPRING_GREEN));
        m_pantryPositionMap.put(StartingPositions.PANTRY4, new LEDSolidColor(addressMe, POSITION_START, POSITION_END, Color.LIME_GREEN));
        m_pantryPositionMap.put(StartingPositions.PANTRY5, new LEDSolidColor(addressMe, POSITION_START, POSITION_END, Color.DARK_GREEN));
        m_pantryPositionGoal = new LEDPatternLookup<>(addressMe, m_pantryPositionMap);

    }

    public void writeLEDs() {
        m_canSeeWall.setStateAndWrite(m_chassis.canSeeWall());

        m_elevatorHeightGoal.setKey(m_pantryCommand.getPantryHeight());
        m_elevatorHeightGoal.writeLeds();

        m_pantryPositionGoal.setKey(m_pantryCommand.getPantryPosition());
        m_pantryPositionGoal.writeLeds();
    }

}
