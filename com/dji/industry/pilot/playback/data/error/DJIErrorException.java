package com.dji.industry.pilot.playback.data.error;

import dji.common.error.DJIError;

public class DJIErrorException extends Throwable {
    private DJIError mError;

    public DJIErrorException(DJIError dJIError0) {
    }

    public DJIError getError() {
    }

    @Override
    public String getMessage() {
    }

    @Override
    public String toString() {
        return "DJIErrorException{mError=" + this.mError + '}';
    }
}

