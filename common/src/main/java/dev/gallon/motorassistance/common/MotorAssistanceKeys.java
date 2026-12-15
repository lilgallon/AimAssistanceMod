package dev.gallon.motorassistance.common;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;

/**
 * Key mappings of the mod. Each loader registers them with its own key mapping API, and the common code reads them.
 */
public final class MotorAssistanceKeys {
    /**
     * Turns aim assistance on or off for the current game session. Unbound by default so that it never conflicts
     * with another key, players bind it from the Controls screen.
     */
    public static final KeyMapping TOGGLE_ASSISTANCE = new KeyMapping(
            "key.motorassistancemod.toggle",
            InputConstants.Type.KEYBOARD,
            InputConstants.UNKNOWN.getValue(),
            KeyMapping.Category.MISC
    );

    private MotorAssistanceKeys() {
    }
}
