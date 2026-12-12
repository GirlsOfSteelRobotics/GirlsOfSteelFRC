package frc.robot;

import choreo.util.ChoreoAllianceFlipUtil;
import com.pathplanner.lib.util.FlippingUtil;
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

    // Matches "field-dimensions" in bunnybots-2026.json
    public static final double FIELD_LENGTH = 16.4592;
    public static final double FIELD_WIDTH = 8.2296;

    public static final Field FIELD = loadField();

    private FieldConstants() {
    }

    /**
     * The Bunnybots field is mirrored across the center line (x' = L - x, y' = y, theta' = PI - theta),
     * unlike the FRC 2026 field, which is rotationally symmetric. Choreo and PathPlanner both default to
     * rotational flipping with the FRC field size, so both have to be reconfigured.
     *
     * <p>This must run before any paths are loaded or any {@link com.gos.lib.pathing.MaybeFlippedPose2d}
     * is created (e.g. the {@link frc.robot.enums.StartingPositions} enum), since those flip at construction.
     */
    public static void configurePathFlipping() {
        ChoreoAllianceFlipUtil.setFlipper(ChoreoAllianceFlipUtil.Flipper.mirroredX(FIELD_LENGTH, FIELD_WIDTH));

        FlippingUtil.symmetryType = FlippingUtil.FieldSymmetry.kMirrored;
        FlippingUtil.fieldSizeX = FIELD_LENGTH;
        FlippingUtil.fieldSizeY = FIELD_WIDTH;
    }

    private static Field loadField() {
        try {
            return Field.loadFromResource(FIELD_RESOURCE);
        } catch (IOException ex) {
            throw new UncheckedIOException("Could not load field layout " + FIELD_RESOURCE, ex);
        }
    }
}
