package dji.fscore.jni;

import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.JNIUnlockCommonCallbackWith;
import dji.midware.data.forbid.FlyForbidProtocol;
import dji.midware.data.forbid.util.NFZLogUtil;
import java.util.List;

public class JNIFSLimitDataManager {
    static final class LazyHolder {
        private static final JNIFSLimitDataManager INSTANCE;

        static {
        }
    }

    private static final String TAG;
    private List mLimitData;

    static boolean access$100(JNIFSLimitDataManager jNIFSLimitDataManager0, byte[] arr_b) {
        return jNIFSLimitDataManager0.parseLimitProtoDataWithEmptyCheck(arr_b);
    }

    public void fetchLimitDataByAreaID(int v, JNICommonCallbackWith jNICommonCallbacks$JNICommonCallbackWith0) {

        class dji.fscore.jni.JNIFSLimitDataManager.1 implements JNIUnlockCommonCallbackWith {
            final JNICommonCallbackWith val$callbackWith;

            dji.fscore.jni.JNIFSLimitDataManager.1(JNIFSLimitDataManager jNIFSLimitDataManager0, JNICommonCallbackWith jNICommonCallbacks$JNICommonCallbackWith0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((byte[])object0));
            }

            public void onSuccess(byte[] arr_b) {
            }
        }

    }

    public List fetchLimitDataByAreaIDSync(int v) {
    }

    public void fetchLimitDataByGps(LatLngJni jNIFSDataProvider$LatLngJni0, boolean z, JNICommonCallbackWith jNICommonCallbacks$JNICommonCallbackWith0) {

        class dji.fscore.jni.JNIFSLimitDataManager.3 implements JNIUnlockCommonCallbackWith {
            final JNICommonCallbackWith val$callbackWith;

            dji.fscore.jni.JNIFSLimitDataManager.3(JNICommonCallbackWith jNICommonCallbacks$JNICommonCallbackWith0) {
                JNIFSLimitDataManager.this = jNIFSLimitDataManager0;
                this.val$callbackWith = jNICommonCallbacks$JNICommonCallbackWith0;
                super();
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(byte[] arr_b) {
            }
        }

    }

    public void fetchLimitDataByPhoneGps(JNICommonCallbackWith jNICommonCallbacks$JNICommonCallbackWith0) {
        LatLngJni jNIFSDataProvider$LatLngJni0 = JNIFSDataProvider.getPhoneGpsJni();
        NFZLogUtil.savedLOGD(("JNIFSLimitDataManager fetch limit data start: " + jNIFSDataProvider$LatLngJni0.toString()));
        JNIFSHintHelper.native_fetchLimitAreas(jNIFSDataProvider$LatLngJni0, ((int)FlyForbidProtocol.SEARCH_RADIUS), true, new JNIUnlockCommonCallbackWith(jNICommonCallbacks$JNICommonCallbackWith0) {
            final JNICommonCallbackWith val$callbackWith;

            {
                JNIFSLimitDataManager.this = jNIFSLimitDataManager0;
                this.val$callbackWith = jNICommonCallbacks$JNICommonCallbackWith0;
                super();
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
                JNICommonCallbackWith jNICommonCallbacks$JNICommonCallbackWith0 = this.val$callbackWith;
                if(jNICommonCallbacks$JNICommonCallbackWith0 != null) {
                    jNICommonCallbacks$JNICommonCallbackWith0.onResult(null);
                }
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((byte[])object0));
            }

            public void onSuccess(byte[] arr_b) {
            }
        });
    }

    public static JNIFSLimitDataManager getInstance() {
        return LazyHolder.INSTANCE;
    }

    public List getLimitData() {
    }

    private void onLimitDataChangedJni(byte[] arr_b) {
    }

    private boolean parseLimitProtoDataWithEmptyCheck(byte[] arr_b) {
    }
}

