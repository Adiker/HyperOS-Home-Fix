/* SPDX-License-Identifier: Apache-2.0 */
package io.github.adiker.hyperoshomefix;
import org.junit.Test;
import static org.junit.Assert.*;

public class GestureCompletionTest {
    @Test public void islandRequiresModernListenerAndExcludesQuickSwitch() {
        assertTrue(GestureCompletion.eligible(true, false, true));
        assertFalse(GestureCompletion.eligible(false, false, true));
        for (boolean modern : new boolean[]{true, false}) {
            assertTrue(GestureCompletion.eligible(modern, false, false));
            assertFalse(GestureCompletion.eligible(modern, true, false));
            assertFalse(GestureCompletion.eligible(modern, true, true));
        }
    }

    @Test public void needsBothCallbacksInEitherOrderAndDeliversOnce() {
        for (boolean surfaceFirst : new boolean[]{true, false}) {
            GestureCompletion state = new GestureCompletion();
            assertFalse(state.finish(surfaceFirst, false));
            assertFalse(state.finish(surfaceFirst, false));
            assertTrue(state.finish(!surfaceFirst, false));
            assertFalse(state.finish(surfaceFirst, false));
        }
    }

    @Test public void islandInterruptionAtEitherCallbackIsPermanent() {
        for (boolean surfaceFirst : new boolean[]{true, false}) {
            for (boolean interruptFirst : new boolean[]{true, false}) {
                GestureCompletion state = new GestureCompletion();
                assertFalse(state.finish(surfaceFirst, interruptFirst));
                assertFalse(state.finish(!surfaceFirst, !interruptFirst));
                assertFalse(state.finish(surfaceFirst, false));
            }
        }
    }

    @Test public void cancellationCallingBothNativeCallbacksCannotTriggerHome() {
        GestureCompletion state = new GestureCompletion();
        state.cancel();
        assertFalse(state.finish(false, false));
        assertFalse(state.finish(true, false));
    }

    @Test public void activityInvalidationBetweenCallbacksCannotReviveHome() {
        GestureCompletion state = new GestureCompletion();
        assertFalse(state.finish(false, false));
        state.cancel();
        assertFalse(state.finish(true, false));
    }
}
