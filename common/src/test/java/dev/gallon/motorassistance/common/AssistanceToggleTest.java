package dev.gallon.motorassistance.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AssistanceToggleTest {
    @Test
    void startsEnabledAndFlipsOnEachToggle() {
        AssistanceToggle toggle = new AssistanceToggle();
        assertTrue(toggle.isEnabled());

        assertFalse(toggle.toggle());
        assertFalse(toggle.isEnabled());

        assertTrue(toggle.toggle());
        assertTrue(toggle.isEnabled());
    }
}
