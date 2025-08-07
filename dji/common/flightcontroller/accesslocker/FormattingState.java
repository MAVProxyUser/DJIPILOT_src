package dji.common.flightcontroller.accesslocker;

import dji.common.error.DJIError;

public final class FormattingState {
    public interface Callback {
        void onUpdate(FormattingState arg1);
    }

    private final DJIError djiDataLockerError;
    private final FormattingProgressState progressState;

    public FormattingState(FormattingProgressState formattingProgressState0, DJIError dJIError0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public DJIError getDJIDataLockerError() {
    }

    public FormattingProgressState getProgressState() {
        return this.progressState;
    }

    @Override
    public int hashCode() {
    }
}

