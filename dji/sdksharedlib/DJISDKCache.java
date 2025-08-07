package dji.sdksharedlib;

import dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISDKCacheInteractionCallback.EventType;
import dji.sdksharedlib.listener.DJISDKCacheInteractionCallback;
import dji.sdksharedlib.listener.DJISDKCacheListenerLayer;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;

public class DJISDKCache {
    static class SingletonHolder {
        private static DJISDKCache instance;

        static {
        }

        static DJISDKCache access$000() {
        }
    }

    private static final String TAG;
    public DJISDKCacheHWAbstractionLayer halLayer;
    private DJISDKCacheInteractionCallback interactionCallback;
    protected boolean isInitialized;
    public DJISDKCacheListenerLayer listenerLayer;
    public DJISDKCacheStoreLayer storeLayer;
    private CompositeSubscription subscriptions;

    public void addMockAbstraction(int v, String s, Class class0) {
    }

    public void addSubscription(Subscription subscription0) {
        this.subscriptions.add(subscription0);
    }

    public boolean containsKey(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0) {
    }

    public void destroy() {
    }

    public DJISDKCacheParamValue getAvailableValue(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public DJISDKCacheParamValue getAvailableValue(DJISDKCacheKey dJISDKCacheKey0, boolean z) {
    }

    public static DJISDKCache getInstance() {
    }

    public void getValue(DJISDKCacheKey dJISDKCacheKey0, DJIGetCallback dJIGetCallback0) {
    }

    public void getValue(DJISDKCacheKey dJISDKCacheKey0, DJIGetCallback dJIGetCallback0, boolean z) {
    }

    public void init() {
    }

    public boolean isKeySupported(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void lambda$sendEvent$0$DJISDKCache(DJISDKCacheKey dJISDKCacheKey0, boolean z, EventType dJISDKCacheInteractionCallback$EventType0, Object object0, Boolean boolean0) {
    }

    public void performAction(DJISDKCacheKey dJISDKCacheKey0, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
        this.performActionWithKeyManager(dJISDKCacheKey0, dJIActionCallback0, false, arr_object);
    }

    public void performActionWithKeyManager(DJISDKCacheKey dJISDKCacheKey0, DJIActionCallback dJIActionCallback0, boolean z, Object[] arr_object) {
    }

    public void removeKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void removeSubscription(Subscription subscription0) {
    }

    private void sendEvent(DJISDKCacheKey dJISDKCacheKey0, Object object0, boolean z, EventType dJISDKCacheInteractionCallback$EventType0) {
    }

    public void setInteractionCallback(DJISDKCacheInteractionCallback dJISDKCacheInteractionCallback0) {
        this.interactionCallback = dJISDKCacheInteractionCallback0;
    }

    public void setValue(DJISDKCacheKey dJISDKCacheKey0, Object object0, DJISetCallback dJISetCallback0) {
    }

    public void setValue(DJISDKCacheKey dJISDKCacheKey0, Object object0, DJISetCallback dJISetCallback0, boolean z) {
    }

    public boolean startListeningForUpdates(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0, boolean z) {
    }

    public boolean startListeningForUpdates(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0, boolean z, boolean z1) {
    }

    public void stopListening(DJIParamAccessListener dJIParamAccessListener0) {
    }

    public void stopListeningOnKey(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0) {
    }
}

