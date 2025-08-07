package dji.internal.flighthub;

import dji.common.error.DJIError;

public final class ServiceException extends RuntimeException {
    private final int code;
    private final DJIError error;

    public ServiceException(int v, DJIError dJIError0) {
    }

    public int getCode() {
    }

    public DJIError getError() {
        return this.error;
    }

    public boolean isServiceError() {
    }
}

