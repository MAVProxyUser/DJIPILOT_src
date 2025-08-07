package io.rx_cache2.internal;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.rx_cache2.Migration;
import io.rx_cache2.MigrationCache;
import io.rx_cache2.SchemeMigration;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public final class ProxyProviders implements InvocationHandler {
    private final ProcessorProviders nrE;
    private final ProxyTranslator nrF;

    public ProxyProviders(Builder rxCache$Builder0, Class class0) {
    }

    public List Illllllllllllllll(Class class0) {
        List list0 = new ArrayList();
        Annotation annotation0 = class0.getAnnotation(SchemeMigration.class);
        if(annotation0 == null) {
            return list0;
        }
        Migration[] arr_migration = ((SchemeMigration)annotation0).value();
        for(int v = 0; v < arr_migration.length; ++v) {
            Migration migration0 = arr_migration[v];
            list0.add(new MigrationCache(migration0.version(), migration0.evictClasses()));
        }
        return list0;
    }

    public String Www(Class class0) {
    }

    static ProcessorProviders Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyProviders proxyProviders0) {
    }

    static ProxyTranslator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProxyProviders proxyProviders0) {
    }

    Observable elG() {
    }

    @Override
    public Object invoke(Object object0, Method method0, Object[] arr_object) throws Throwable {

        class io.rx_cache2.internal.ProxyProviders.1 implements Callable {
            final Method cUo;
            final Object[] cUp;
            final ProxyProviders nrG;

            io.rx_cache2.internal.ProxyProviders.1(ProxyProviders proxyProviders0, Method method0, Object[] arr_object) {
            }

            @Override
            public Object call() throws Exception {
            }

            public ObservableSource elH() throws Exception {
            }
        }

    }
}

