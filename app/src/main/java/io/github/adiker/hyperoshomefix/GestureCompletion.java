/* SPDX-License-Identifier: Apache-2.0 */
package io.github.adiker.hyperoshomefix;

/** Modern launcher animation requires both UI and surface completion, without cancellation. */
final class GestureCompletion {
    static boolean eligible(boolean modern, boolean quickSwitch, boolean closeToElement) {
        return !quickSwitch && (modern || !closeToElement);
    }

    private boolean animationEnded;
    private boolean surfaceEnded;
    private boolean cancelled;
    private boolean delivered;
    void cancel() { cancelled = true; }
    boolean finish(boolean surface, boolean islandInterrupted) {
        if (islandInterrupted) cancel();
        if (surface) surfaceEnded = true; else animationEnded = true;
        if (cancelled || delivered || !animationEnded || !surfaceEnded) return false;
        delivered = true;
        return true;
    }
}
