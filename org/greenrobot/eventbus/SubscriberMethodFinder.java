package org.greenrobot.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.meta.SubscriberInfo;

class SubscriberMethodFinder {
    static class FindState {
        final Map anyMethodByEventType;
        Class clazz;
        final StringBuilder methodKeyBuilder;
        boolean skipSuperClasses;
        Class subscriberClass;
        final Map subscriberClassByMethodKey;
        SubscriberInfo subscriberInfo;
        final List subscriberMethods;

        FindState() {
            this.subscriberMethods = new ArrayList();
            this.anyMethodByEventType = new HashMap();
            this.subscriberClassByMethodKey = new HashMap();
            this.methodKeyBuilder = new StringBuilder(0x80);
        }

        boolean checkAdd(Method method0, Class class0) {
        }

        private boolean checkAddWithMethodSignature(Method method0, Class class0) {
        }

        void initForSubscriber(Class class0) {
        }

        void moveToSuperclass() {
            if(this.skipSuperClasses) {
                this.clazz = null;
                return;
            }
            this.clazz = this.clazz.getSuperclass();
            String s = this.clazz.getName();
            if((s.startsWith("java.")) || (s.startsWith("javax.")) || (s.startsWith("android."))) {
                this.clazz = null;
            }
        }

        void recycle() {
        }
    }

    private static final int BRIDGE;
    private static final FindState[] FIND_STATE_POOL;
    private static final Map METHOD_CACHE;
    private static final int MODIFIERS_IGNORE;
    private static final int POOL_SIZE;
    private static final int SYNTHETIC;
    private final boolean ignoreGeneratedIndex;
    private final boolean strictMethodVerification;
    private List subscriberInfoIndexes;

    static {
    }

    SubscriberMethodFinder(List list0, boolean z, boolean z1) {
        this.subscriberInfoIndexes = list0;
        this.strictMethodVerification = z;
        this.ignoreGeneratedIndex = z1;
    }

    static void clearCaches() {
    }

    List findSubscriberMethods(Class class0) {
    }

    private List findUsingInfo(Class class0) {
    }

    private List findUsingReflection(Class class0) {
    }

    private void findUsingReflectionInSingleClass(FindState subscriberMethodFinder$FindState0) {
    }

    private List getMethodsAndRelease(FindState subscriberMethodFinder$FindState0) {
    }

    private SubscriberInfo getSubscriberInfo(FindState subscriberMethodFinder$FindState0) {
    }

    private FindState prepareFindState() {
    }
}

