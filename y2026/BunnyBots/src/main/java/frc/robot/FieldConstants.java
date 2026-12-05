package frc.robot;

import org.wpilib.fields.Field;

import java.io.IOException;
import java.io.UncheckedIOException;

/**
 * Field layout for the 2026 Blair Bunnybots game (Harvest Havoc).
 *
 * <p>The tag poses come from the "Bunnybots_2026.json" layout linked in the Blair Bunnybots 2026 Game
 * Manual (v1.6, "Software Assets"). That file uses the pre-2027 "blue alliance wall origin" convention,
 * which is what WPILib still uses, so we use it instead of the "centered" file even though we are on
 * SystemCore. The official file is in the old AprilTagFieldLayout format, so it was converted to the
 * 2027 {@link Field} JSON schema ("field-tags" / "field-dimensions"); the pose values are unchanged.
 */
public final class FieldConstants {
    private static final String FIELD_RESOURCE = "/frc/robot/bunnybots-2026.json";

    public static final Field FIELD = loadField();

    private FieldConstants() {
    }

    private static Field loadField() {
        try {
            return Field.loadFromResource(FIELD_RESOURCE);
        } catch (IOException ex) {
            throw new UncheckedIOException("Could not load field layout " + FIELD_RESOURCE, ex);
        }
    }
}
