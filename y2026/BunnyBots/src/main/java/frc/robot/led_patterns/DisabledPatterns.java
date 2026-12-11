package frc.robot.led_patterns;

import com.gos.lib.led.LEDFlash;
import com.gos.lib.led.LEDPattern;
import com.gos.lib.led.LEDPatternLookup;
import com.gos.lib.led.LEDSolidColor;
import frc.robot.autos.AutoFactory;
import frc.robot.enums.AutoActions;
import frc.robot.enums.StartingPositions;
import org.wpilib.hardware.led.AddressableLEDBuffer;
import org.wpilib.util.Color;


import java.util.HashMap;
import java.util.Map;

public class DisabledPatterns {

    private final AutoFactory m_autoFactory;
    private final Map<StartingPositions, LEDPattern> m_startingPositions = new HashMap<>();
    private final Map<AutoActions, LEDPattern> m_autoActions = new HashMap<>();
    public static final int POSITION_START = 0;
    public static final int POSITION_END = 11;
    public static final int AUTO_START = 12;
    public static final int AUTO_END = 24;
    public static final int AUTO_THIRD = (AUTO_END - AUTO_START) / 3;

    private final LEDPatternLookup<StartingPositions> m_goalPosition;


    public DisabledPatterns(AddressableLEDBuffer buffer, AutoFactory autoFactory) {
        m_startingPositions.put(StartingPositions.OVEN, new LEDSolidColor(buffer, POSITION_START, POSITION_END, Color.DARK_RED));
        m_startingPositions.put(StartingPositions.PANTRY1, new LEDSolidColor(buffer, POSITION_START, POSITION_END, Color.DARK_GREEN));
        m_startingPositions.put(StartingPositions.PANTRY2, new LEDSolidColor(buffer, POSITION_START, POSITION_END, Color.AQUA));
        m_startingPositions.put(StartingPositions.PANTRY3, new LEDSolidColor(buffer, POSITION_START, POSITION_END, Color.BLUE));
        m_startingPositions.put(StartingPositions.PANTRY4, new LEDSolidColor(buffer, POSITION_START, POSITION_END, Color.INDIGO));
        m_startingPositions.put(StartingPositions.PANTRY5, new LEDSolidColor(buffer, POSITION_START, POSITION_END, Color.VIOLET));
        m_startingPositions.put(StartingPositions.STARTKITCHENCENTERLINE, new LEDSolidColor(buffer, POSITION_START, POSITION_END, Color.DARK_ORANGE));
        m_startingPositions.put(StartingPositions.STARTKITCHENOVEN, new LEDSolidColor(buffer, POSITION_START, POSITION_END, Color.DEEP_PINK));
        m_startingPositions.put(StartingPositions.STARTKITCHENPANTRY, new LEDSolidColor(buffer, POSITION_START, POSITION_END, Color.YELLOW));
        m_goalPosition = new LEDPatternLookup<>(buffer, m_startingPositions);

        m_autoFactory = autoFactory;

        m_autoActions.put(AutoActions.OVEN, new LEDFlash(buffer, AUTO_START, AUTO_START + AUTO_THIRD, 0.5, Color.DEEP_PINK));
        m_autoActions.put(AutoActions.CENTERLINE, new LEDFlash(buffer, AUTO_START + AUTO_THIRD, AUTO_START + 2 * (AUTO_THIRD), 0.5, Color.DARK_ORANGE));
        m_autoActions.put(AutoActions.PANTRY, new LEDFlash(buffer, AUTO_START + 2 * (AUTO_THIRD), AUTO_END, 0.5, Color.YELLOW));

    }

    public void writeLEDs() {
        if (m_autoFactory.getSelectedAuto() == null) {
            return;
        }
        m_goalPosition.setKey(m_autoFactory.getSelectedAuto().getStartingLocation());
        m_goalPosition.writeLeds();
        for (AutoActions auto : m_autoFactory.getSelectedAuto().getAutoActions()) {
            if (m_autoActions.containsKey(auto)) {
                m_autoActions.get(auto).writeLeds();
            }
        }
    }
}
