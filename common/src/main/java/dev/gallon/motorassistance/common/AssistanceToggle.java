package dev.gallon.motorassistance.common;

/**
 * Whether the player turned aim assistance off with the toggle key. It only lasts for the game session: the
 * configuration still decides which kinds of assistance are available.
 */
final class AssistanceToggle {
    private boolean enabled = true;

    boolean isEnabled() {
        return enabled;
    }

    /**
     * @return whether aim assistance is enabled after the toggle
     */
    boolean toggle() {
        enabled = !enabled;
        return enabled;
    }
}
