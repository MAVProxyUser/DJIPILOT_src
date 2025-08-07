package com.amazonaws.mobileconnectors.s3.transfermanager;

public final class PauseResult {
    private final Object infoToResume;
    private final PauseStatus pauseStatus;

    public PauseResult(PauseStatus pauseStatus0) {
    }

    public PauseResult(PauseStatus pauseStatus0, Object object0) {
        if(pauseStatus0 != null) {
            this.pauseStatus = pauseStatus0;
            this.infoToResume = object0;
            return;
        }
        throw new IllegalArgumentException();
    }

    public Object getInfoToResume() {
    }

    public PauseStatus getPauseStatus() {
    }
}

