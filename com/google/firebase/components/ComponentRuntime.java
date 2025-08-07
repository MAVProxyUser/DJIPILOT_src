package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

public class ComponentRuntime extends AbstractComponentContainer {
    private static final Provider EMPTY_PROVIDER;
    private final Map components;
    private final EventBus eventBus;
    private final Map lazyInstanceMap;
    private final Map lazySetMap;

    static {
    }

    public ComponentRuntime(Executor executor0, Iterable iterable0, Component[] arr_component) {
    }

    @Override  // com.google.firebase.components.AbstractComponentContainer
    public Object get(Class class0) {
    }

    @Override  // com.google.firebase.components.ComponentContainer
    public Provider getProvider(Class class0) {
    }

    public void initializeEagerComponents(boolean z) {
    }

    static Object lambda$new$0(ComponentRuntime componentRuntime0, Component component0) {
        return component0.getFactory().create(new RestrictedComponentContainer(component0, componentRuntime0));
    }

    static Set lambda$processSetComponents$1(Set set0) {
        HashSet hashSet0 = new HashSet();
        for(Object object0: set0) {
            hashSet0.add(((Lazy)object0).get());
        }
        return Collections.unmodifiableSet(hashSet0);
    }

    private void processInstanceComponents() {
    }

    private void processSetComponents() {
        HashMap hashMap0 = new HashMap();
        Iterator iterator0 = this.components.entrySet().iterator();
    label_2:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Map.Entry map$Entry0 = (Map.Entry)object0;
            Component component0 = (Component)map$Entry0.getKey();
            if(component0.isValue()) {
                continue;
            }
            Lazy lazy0 = (Lazy)map$Entry0.getValue();
            Iterator iterator1 = component0.getProvidedInterfaces().iterator();
            while(true) {
                if(!iterator1.hasNext()) {
                    continue label_2;
                }
                Object object1 = iterator1.next();
                Class class0 = (Class)object1;
                if(!hashMap0.containsKey(class0)) {
                    hashMap0.put(class0, new HashSet());
                }
                ((Set)hashMap0.get(class0)).add(lazy0);
            }
        }
        for(Object object2: hashMap0.entrySet()) {
            Set set0 = (Set)((Map.Entry)object2).getValue();
            Class class1 = (Class)((Map.Entry)object2).getKey();
            Lazy lazy1 = new Lazy(ComponentRuntime..Lambda.4.lambdaFactory$(set0));
            this.lazySetMap.put(class1, lazy1);
        }
    }

    @Override  // com.google.firebase.components.AbstractComponentContainer
    public Set setOf(Class class0) {
    }

    @Override  // com.google.firebase.components.ComponentContainer
    public Provider setOfProvider(Class class0) {
        Provider provider0 = (Lazy)this.lazySetMap.get(class0);
        return provider0 == null ? ComponentRuntime.EMPTY_PROVIDER : provider0;
    }

    private void validateDependencies() {
    }
}

