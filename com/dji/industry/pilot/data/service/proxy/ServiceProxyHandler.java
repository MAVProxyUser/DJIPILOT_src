package com.dji.industry.pilot.data.service.proxy;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class ServiceProxyHandler implements InvocationHandler {
    private Object cUh;
    private static final int cUi;
    private static long cUj;
    private boolean cUk;

    static {
    }

    public ServiceProxyHandler() {
    }

    public ServiceProxyHandler(Object object0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceProxyHandler serviceProxyHandler0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0, Object[] arr_object) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceProxyHandler serviceProxyHandler0) {
    }

    static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceProxyHandler serviceProxyHandler0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceProxyHandler serviceProxyHandler0, Method method0, Object[] arr_object) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Method method0, Object[] arr_object) throws Throwable {
        com.dji.industry.pilot.data.service.proxy.ServiceProxyHandler.2 serviceProxyHandler$20 = new Function(object0, method0, arr_object) {
            final ServiceProxyHandler cUl;
            final Object cUn;
            final Method cUo;
            final Object[] cUp;

            public ObservableSource Kkkkkkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        };
        com.dji.industry.pilot.data.service.proxy.ServiceProxyHandler.1 serviceProxyHandler$10 = new Function() {
            final ServiceProxyHandler cUl;

            {
                ServiceProxyHandler.this = serviceProxyHandler0;
                super();
            }

            public ObservableSource apply(Observable observable0) throws Exception {

                class com.dji.industry.pilot.data.service.proxy.ServiceProxyHandler.1.1 implements Function {
                    final com.dji.industry.pilot.data.service.proxy.ServiceProxyHandler.1 cUm;

                    com.dji.industry.pilot.data.service.proxy.ServiceProxyHandler.1.1(com.dji.industry.pilot.data.service.proxy.ServiceProxyHandler.1 serviceProxyHandler$10) {
                    }

                    public ObservableSource Wwwwwwwwwww(Throwable throwable0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Function
                    public Object apply(Object object0) throws Exception {
                        return this.Wwwwwwwwwww(((Throwable)object0));
                    }
                }

            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        };
        return Observable.just(Boolean.valueOf(true)).flatMap(serviceProxyHandler$20).retryWhen(serviceProxyHandler$10);
    }

    private Observable ajp() {
    }

    @Override
    public Object invoke(Object object0, Method method0, Object[] arr_object) throws Throwable {
    }
}

