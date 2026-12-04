package frc.robot.led_patterns;

import com.gos.lib.led.LEDBoolean;
import com.gos.lib.led.LEDPattern;
import com.gos.lib.led.LEDPatternLookup;
import com.gos.lib.led.LEDSolidColor;
import frc.robot.enums.ElevatorHeights;
import frc.robot.enums.StartingPositions;
import frc.robot.subsystems.ChassisSubsystem;
import frc.robot.subsystems.ElevatorSubsystem;
import frc.robot.subsystems.PantryCommand;
import org.wpilib.hardware.led.AddressableLEDBuffer;
import org.wpilib.util.Color;

import java.util.HashMap;
import java.util.Map;

public class EnabledPatterns {
    private final ChassisSubsystem m_chassis;
    private final ElevatorSubsystem m_elevator;
    private final PantryCommand m_pantryCommand;
    private final LEDBoolean m_canSeeWall;
    private final Map<Double, LEDPattern> m_elevatorHeightMap = new HashMap<>();
    private final LEDPatternLookup<Double> m_elevatorHeightGoal;
    private final Map<StartingPositions, LEDPattern> m_pantryPositionMap = new HashMap<>();
    private final LEDPatternLookup<StartingPositions> m_pantryPositionGoal;

    //Section for if the can range sees the wall - LEDBoolean
    //Section for how many game pieces we have - Maybe 3 LEDBoolean?

    public EnabledPatterns(AddressableLEDBuffer addressMe, ChassisSubsystem chassis, ElevatorSubsystem elevator, PantryCommand pantryCommand) {
        m_chassis = chassis;
        m_elevator = elevator;
        m_pantryCommand = pantryCommand;
        m_canSeeWall = new LEDBoolean(addressMe, 0, 10, Color.AZURE, Color.DARK_ORANGE);
        m_elevatorHeightMap.put(ElevatorHeights.OVENHEIGHT.m_height, new LEDSolidColor(addressMe, 11, 20, Color.LEMON_CHIFFON));
        m_elevatorHeightMap.put(ElevatorHeights.SHELF1.m_height, new LEDSolidColor(addressMe, 11, 20, Color.THISTLE));
        m_elevatorHeightMap.put(ElevatorHeights.SHELF2.m_height, new LEDSolidColor(addressMe, 11, 20, Color.MEDIUM_SLATE_BLUE));
        m_elevatorHeightMap.put(ElevatorHeights.SHELF3.m_height, new LEDSolidColor(addressMe, 11, 20, Color.PLUM));
        m_elevatorHeightGoal = new LEDPatternLookup<>(addressMe, m_elevatorHeightMap);

        m_pantryPositionMap.put(StartingPositions.PANTRY1, new LEDSolidColor(addressMe, 21, 30, Color.DARK_SALMON));
        m_pantryPositionGoal = new LEDPatternLookup<>(addressMe, m_pantryPositionMap);

    }

    public void writeLED() {
        m_canSeeWall.setStateAndWrite(m_chassis.canSeeWall());
        m_elevatorHeightGoal.setKey(m_pantryCommand.getPantryHeight().m_height);
        m_elevatorHeightGoal.writeLeds();
    }

}
