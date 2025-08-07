package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

class ClassesInfoCache {
    static class CallbackInfo {
        final Map aqB;
        final Map aqC;

        CallbackInfo(Map map0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, LifecycleOwner lifecycleOwner0, Event lifecycle$Event0, Object object0) {
            if(list0 != null) {
                for(int v = list0.size() - 1; v >= 0; --v) {
                    ((MethodReference)list0.get(v)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lifecycleOwner0, lifecycle$Event0, object0);
                }
            }
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0, Event lifecycle$Event0, Object object0) {
        }
    }

    static class MethodReference {
        final int aqD;
        final Method mMethod;

        MethodReference(int v, Method method0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0, Event lifecycle$Event0, Object object0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }
    }

    private final Map aqA;
    static ClassesInfoCache aqv;
    private static final int aqw;
    private static final int aqx;
    private static final int aqy;
    private final Map aqz;

    static {
    }

    CallbackInfo Wwwwwwwwwwwwwwwwwwwwww(Class class0) {
        CallbackInfo classesInfoCache$CallbackInfo0 = (CallbackInfo)this.aqz.get(class0);
        return classesInfoCache$CallbackInfo0 == null ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(class0, null) : classesInfoCache$CallbackInfo0;
    }

    private Method[] Wwwwwwwwwwwwwwwwwwwwwww(Class class0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwww(Class class0) {
    }

    private CallbackInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Method[] arr_method) {
        int v2;
        Class class1 = class0.getSuperclass();
        HashMap hashMap0 = new HashMap();
        if(class1 != null) {
            CallbackInfo classesInfoCache$CallbackInfo0 = this.Wwwwwwwwwwwwwwwwwwwwww(class1);
            if(classesInfoCache$CallbackInfo0 != null) {
                hashMap0.putAll(classesInfoCache$CallbackInfo0.aqC);
            }
        }
        Class[] arr_class = class0.getInterfaces();
        for(int v = 0; v < arr_class.length; ++v) {
            for(Object object0: this.Wwwwwwwwwwwwwwwwwwwwww(arr_class[v]).aqC.entrySet()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0, ((MethodReference)((Map.Entry)object0).getKey()), ((Event)((Map.Entry)object0).getValue()), class0);
            }
        }
        if(arr_method == null) {
            arr_method = this.Wwwwwwwwwwwwwwwwwwwwwww(class0);
        }
        int v1 = 0;
        boolean z = false;
        while(v1 < arr_method.length) {
            Method method0 = arr_method[v1];
            OnLifecycleEvent onLifecycleEvent0 = (OnLifecycleEvent)method0.getAnnotation(OnLifecycleEvent.class);
            if(onLifecycleEvent0 != null) {
                Class[] arr_class1 = method0.getParameterTypes();
                if(arr_class1.length > 0) {
                    if(arr_class1[0].isAssignableFrom(LifecycleOwner.class)) {
                        v2 = 1;
                        goto label_31;
                    }
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                else {
                    v2 = 0;
                }
            label_31:
                Event lifecycle$Event0 = onLifecycleEvent0.value();
                if(arr_class1.length > 1) {
                    if(arr_class1[1].isAssignableFrom(Event.class)) {
                        if(lifecycle$Event0 == Event.ON_ANY) {
                            v2 = 2;
                            goto label_39;
                        }
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                }
            label_39:
                if(arr_class1.length <= 2) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0, new MethodReference(v2, method0), lifecycle$Event0, class0);
                    z = true;
                    goto label_44;
                }
                throw new IllegalArgumentException("cannot have more than 2 params");
            }
        label_44:
            ++v1;
        }
        CallbackInfo classesInfoCache$CallbackInfo1 = new CallbackInfo(hashMap0);
        this.aqz.put(class0, classesInfoCache$CallbackInfo1);
        this.aqA.put(class0, Boolean.valueOf(z));
        return classesInfoCache$CallbackInfo1;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, MethodReference classesInfoCache$MethodReference0, Event lifecycle$Event0, Class class0) {
        Event lifecycle$Event1 = (Event)map0.get(classesInfoCache$MethodReference0);
        if(lifecycle$Event1 != null && lifecycle$Event0 != lifecycle$Event1) {
            throw new IllegalArgumentException("Method " + classesInfoCache$MethodReference0.mMethod.getName() + " in " + class0.getName() + " already declared with different @OnLifecycleEvent value: previous value " + lifecycle$Event1 + ", new value " + lifecycle$Event0);
        }
        if(lifecycle$Event1 == null) {
            map0.put(classesInfoCache$MethodReference0, lifecycle$Event0);
        }
    }
}

