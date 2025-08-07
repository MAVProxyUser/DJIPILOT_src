package dji.internal.analytics.proxy.interceptor;

import java.lang.reflect.Method;

public abstract class DJIBaseInvocationCustomInterceptor {
    protected Method currentSuperMethod;
    protected Object proxy;

    public void setCurrentSuperMethod(Method method0) {
    }

    public void setProxyObject(Object object0) {
        this.proxy = object0;
    }
}

