package com.facebook.stetho.common;

public class ExceptionUtil {
    public static RuntimeException propagate(Throwable throwable0) {
        ExceptionUtil.propagateIfInstanceOf(throwable0, Error.class);
        ExceptionUtil.propagateIfInstanceOf(throwable0, RuntimeException.class);
        throw new RuntimeException(throwable0);
    }

    public static void propagateIfInstanceOf(Throwable throwable0, Class class0) throws Throwable {
        if(!class0.isInstance(throwable0)) {
            return;
        }
        throw throwable0;
    }

    public static void sneakyThrow(Throwable throwable0) throws Throwable {
    }
}

