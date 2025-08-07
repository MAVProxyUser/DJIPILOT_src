package dji.sdksharedlib.util;

import dji.common.error.DJIError;

public class CallbackResult {
    private final DJIError error;
    private final Object value;

    public CallbackResult(Object object0, DJIError dJIError0) {
        this.value = object0;
        this.error = dJIError0;
    }

    public DJIError getError() {
    }

    public Object getValue() {
    }
}

