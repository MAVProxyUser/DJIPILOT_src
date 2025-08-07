package com.dji.industry.pilot.data.exception;

import dji.common.error.DJIError;

public class DjiSdkErrorException extends Exception {
    private DJIError mError;

    public DjiSdkErrorException(DJIError dJIError0) {
    }

    public DJIError getError() {
        return this.mError;
    }

    public void setError(DJIError dJIError0) {
    }
}

