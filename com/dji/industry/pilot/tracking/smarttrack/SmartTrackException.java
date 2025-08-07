package com.dji.industry.pilot.tracking.smarttrack;

import dji.common.error.DJIError;

public class SmartTrackException extends Exception {
    private DJIError error;

    public SmartTrackException(DJIError dJIError0) {
    }

    public DJIError getError() {
    }

    @Override
    public String getMessage() {
    }
}

