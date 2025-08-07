package dji.keysdk;

import dji.common.error.DJIError;
import dji.keysdk.callback.ActionCallback;
import dji.keysdk.callback.GetCallback;
import dji.keysdk.callback.KeyListener;
import dji.keysdk.callback.SetCallback;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.Map;

public class KeyManager {
    static class LazyHolder {
        private static final KeyManager INSTANCE;

        static {
        }

        static KeyManager access$100() {
            return LazyHolder.INSTANCE;
        }
    }

    private final Map keyToListenerMap;

    private KeyManager() {
    }

    KeyManager(dji.keysdk.KeyManager.1 keyManager$10) {
    }

    public void addListener(DJIKey dJIKey0, KeyListener keyListener0) {
        if(keyListener0 != null && dJIKey0 != null) {
            -..Lambda.KeyManager.nhOiqzIXbhR6YlorMz3VGUb415o -$$Lambda$KeyManager$nhOiqzIXbhR6YlorMz3VGUb415o0 = new -..Lambda.KeyManager.nhOiqzIXbhR6YlorMz3VGUb415o(keyListener0);
            this.keyToListenerMap.put(keyListener0, -$$Lambda$KeyManager$nhOiqzIXbhR6YlorMz3VGUb415o0);
            DJISDKCache.getInstance().startListeningForUpdates(dJIKey0.getCacheKey(), -$$Lambda$KeyManager$nhOiqzIXbhR6YlorMz3VGUb415o0, false);
        }
    }

    public static KeyManager getInstance() {
    }

    public Object getValue(DJIKey dJIKey0) {
    }

    public void getValue(DJIKey dJIKey0, GetCallback getCallback0) {

        class dji.keysdk.KeyManager.1 implements DJIGetCallback {
            final GetCallback val$callback;

            dji.keysdk.KeyManager.1(KeyManager keyManager0, GetCallback getCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public boolean isKeySupported(DJIKey dJIKey0) {
    }

    static void lambda$addListener$0(KeyListener keyListener0, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void performAction(DJIKey dJIKey0, ActionCallback actionCallback0, Object[] arr_object) {

        class dji.keysdk.KeyManager.3 implements DJIActionCallback {
            final ActionCallback val$callback;

            dji.keysdk.KeyManager.3(ActionCallback actionCallback0) {
                KeyManager.this = keyManager0;
                this.val$callback = actionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                ActionCallback actionCallback0 = this.val$callback;
                if(actionCallback0 != null) {
                    if(dJIError0 != null) {
                        actionCallback0.onFailure(dJIError0);
                        return;
                    }
                    actionCallback0.onFailure(DJIError.COMMON_EXECUTION_FAILED);
                }
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                ActionCallback actionCallback0 = this.val$callback;
                if(actionCallback0 != null) {
                    actionCallback0.onSuccess();
                }
            }
        }

    }

    public void removeKey(DJIKey dJIKey0) {
    }

    public void removeListener(KeyListener keyListener0) {
        if(keyListener0 != null) {
            DJIParamAccessListener dJIParamAccessListener0 = (DJIParamAccessListener)this.keyToListenerMap.remove(keyListener0);
            if(dJIParamAccessListener0 != null) {
                DJISDKCache.getInstance().stopListening(dJIParamAccessListener0);
            }
        }
    }

    public void setValue(DJIKey dJIKey0, Object object0, SetCallback setCallback0) {

        class dji.keysdk.KeyManager.2 implements DJISetCallback {
            final SetCallback val$callback;

            dji.keysdk.KeyManager.2(KeyManager keyManager0, SetCallback setCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }
}

