package io.rx_cache2.internal;

import io.reactivex.Observable;
import io.rx_cache2.ConfigProvider;
import io.rx_cache2.EvictProvider;
import io.rx_cache2.ProviderKey;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;

public final class ProxyTranslator {
    private final Map nrH;

    @Inject
    ProxyTranslator() {
        this.nrH = new HashMap();
    }

    private ConfigProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0) {
    }

    private EvictProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0, Object[] arr_object) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0, Object[] arr_object) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0, Object[] arr_object) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0, Object[] arr_object) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0) {
    }

    private Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0) {
    }

    ConfigProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0, Object[] arr_object) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0) {
        ProviderKey providerKey0 = (ProviderKey)method0.getAnnotation(ProviderKey.class);
        return providerKey0 == null ? method0.getName() : providerKey0.value();
    }

    private Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Method method0, Class class0, Object[] arr_object) {
    }
}

