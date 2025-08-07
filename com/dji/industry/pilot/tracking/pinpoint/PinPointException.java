package com.dji.industry.pilot.tracking.pinpoint;

import dji.common.error.DJIError;

public class PinPointException extends Exception {
    private DJIError error;

    public PinPointException(DJIError dJIError0) {
    }

    public DJIError getError() {
    }

    @Override
    public String getMessage() {
    }
}

