package com.pikclick.app;

import org.junit.Test;

import java.util.Locale;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ClickPolicyTest {
    @Test public void acceptsBoundaryDelays() {
        assertTrue(ClickPolicy.INSTANCE.isValidDelay(0.1f));
        assertTrue(ClickPolicy.INSTANCE.isValidDelay(60f));
    }

    @Test public void rejectsOutOfRangeAndNonFiniteDelays() {
        assertFalse(ClickPolicy.INSTANCE.isValidDelay(0.09f));
        assertFalse(ClickPolicy.INSTANCE.isValidDelay(60.1f));
        assertFalse(ClickPolicy.INSTANCE.isValidDelay(Float.NaN));
    }

    @Test public void normalizesUnsafeDelays() {
        assertEquals(0.1f, ClickPolicy.INSTANCE.safeDelay(-1f), 0f);
        assertEquals(60f, ClickPolicy.INSTANCE.safeDelay(99f), 0f);
        assertEquals(3.5f, ClickPolicy.INSTANCE.safeDelay(Float.NaN), 0f);
    }

    @Test public void displayedDelayCanBeReadBackInCommaDecimalLocale() {
        Locale original = Locale.getDefault();
        Locale.setDefault(Locale.GERMANY);
        try {
            String shown = ClickPolicy.INSTANCE.formatDelay(3.5f);
            assertEquals("3.5", shown);
            assertEquals(Float.valueOf(3.5f), ClickPolicy.INSTANCE.parseDelay(shown));
        } finally {
            Locale.setDefault(original);
        }
    }

    @Test public void acceptsCommaDecimalAndRejectsText() {
        assertEquals(Float.valueOf(3.5f), ClickPolicy.INSTANCE.parseDelay(" 3,5 "));
        assertEquals(null, ClickPolicy.INSTANCE.parseDelay(""));
        assertEquals(null, ClickPolicy.INSTANCE.parseDelay("abc"));
    }

    @Test public void newerSequenceInvalidatesOlderCallbacks() {
        ClickSequenceGate gate = new ClickSequenceGate();
        int first = gate.begin();
        int second = gate.begin();
        assertFalse(gate.isCurrent(first));
        assertTrue(gate.isCurrent(second));
        gate.invalidate();
        assertFalse(gate.isCurrent(second));
    }

    @Test public void secondAttemptUsesLatestBubbleCenter() {
        LatestClickTarget<String> target = new LatestClickTarget<>();
        assertEquals("first-position", target.update("first-position"));
        assertEquals("second-position", target.update("second-position"));
        assertEquals("second-position", target.current());
    }

    @Test public void cancellationClearsLatestBubbleCenter() {
        LatestClickTarget<String> target = new LatestClickTarget<>();
        target.update("position");
        target.clear();
        assertEquals(null, target.current());
    }
}
