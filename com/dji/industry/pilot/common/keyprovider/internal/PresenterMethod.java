package com.dji.industry.pilot.common.keyprovider.internal;

import dji.keysdk.DJIKey;
import java.lang.reflect.Method;

public class PresenterMethod implements Cloneable {
    static final String ACTION;
    static final String START;
    static final String STOP;
    static final String cBA;
    static final String cBB;
    private DJIKey cBC;
    static final String cBy;
    static final String cBz;
    private String methodName;

    PresenterMethod(Method method0) {
    }

    public DJIKey UQ() {
    }

    protected PresenterMethod UR() throws CloneNotSupportedException {
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
    }

    public String getMethod() {
        return this.methodName;
    }
}

