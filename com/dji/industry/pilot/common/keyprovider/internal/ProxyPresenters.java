package com.dji.industry.pilot.common.keyprovider.internal;

import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProxyPresenters implements InvocationHandler {
    private List cBP;
    private final Map cBQ;
    private KeyView cBv;

    public ProxyPresenters(Builder keyModel$Builder0) {
    }

    private static Object O000000(Object object0) throws Exception {
    }

    private Function Wwwwww(Class class0) {
    }

    protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Throwable throwable0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("performAction", dJIKey0, throwable0);
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Class class0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Throwable throwable0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("getValueFromProduct", dJIKey0, throwable0);
    }

    protected PresenterMethod Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0) {
        PresenterMethod presenterMethod0 = (PresenterMethod)this.cBQ.get(method0);
        if(presenterMethod0 != null) {
            return presenterMethod0;
        }
        Map map0 = this.cBQ;
        synchronized(map0) {
            PresenterMethod presenterMethod1 = (PresenterMethod)this.cBQ.get(method0);
            if(presenterMethod1 == null) {
                presenterMethod1 = new PresenterMethod(method0);
                this.cBQ.put(method0, presenterMethod1);
            }
            return presenterMethod1;
        }
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object[] arr_object) {
    }

    protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0, Object[] arr_object) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(this.cBP == null) {
            this.cBP = new ArrayList();
        }
        if(!this.cBP.contains(dJIKey0)) {
            this.cBP.add(dJIKey0);
        }
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIKey dJIKey0, Throwable throwable0) {
    }

    @Override
    public Object invoke(Object object0, Method method0, Object[] arr_object) throws Throwable {
    }

    public static void lambda$iGOjz-xUuQiCRtJQ23cU1eYt-LY(ProxyPresenters proxyPresenters0, DJIKey dJIKey0, Throwable throwable0) {
        proxyPresenters0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0, throwable0);
    }

    public static Object lambda$ieh5zxqBJTEaeCc5fKQBcz4JDYM(Object object0) {
    }

    public static void lambda$yL97do8AAaAJIZnYB8l9kUytSQ8(ProxyPresenters proxyPresenters0, DJIKey dJIKey0, Throwable throwable0) {
        proxyPresenters0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0, throwable0);
    }

    protected void onStart() {
    }

    protected void onStop() {
        ProxyKeyManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cBv);
        List list0 = this.cBP;
        if(list0 != null) {
            list0.clear();
        }
    }
}

