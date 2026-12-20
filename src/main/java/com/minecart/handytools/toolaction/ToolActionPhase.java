package com.minecart.handytools.toolaction;

/**
 * The shared lifecycle for a continuous, physically meaningful tool action.
 *
 * <p>Preparation aligns the handle with the acting arm at contact. Raising
 * starts there and ends overhead. Descending returns to contact for the
 * dwell. Release blends from the current pose if interrupted before the
 * apex, or from contact after landing.</p>
 */
public enum ToolActionPhase {
    PREPARATION,
    OPERATION_RAISE,
    OPERATION_DESCEND,
    /** Holds the landed contact pose for a beat after impact, before raising again. */
    OPERATION_DWELL,
    RELEASE;

    public boolean isOperation() {
        return this == OPERATION_RAISE
                || this == OPERATION_DESCEND
                || this == OPERATION_DWELL;
    }
}
