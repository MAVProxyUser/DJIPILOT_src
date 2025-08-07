package dji.fscore.jni.unlock;

import dji.flysafe.AppUnlockSpacesInfo;
import dji.flysafe.v3.LicenseGroupModel;
import dji.fscore.jni.JNIFSEventManager;
import dji.midware.data.forbid.model.FlyfrbLicenseV3GroupData;
import dji.midware.data.forbid.util.NFZLogUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JNIFSUnlockManager {
    static final class LazyHolder {
        private static final JNIFSUnlockManager INSTANCE;

        static {
        }

        static JNIFSUnlockManager access$000() {
        }
    }

    private static final String SUB_TAG;
    private List mCurAreaIdsToUnlock;
    private List mCurAreasToUnlock;
    private List mCurSwAreasToUnlock;

    static List access$100(JNIFSUnlockManager jNIFSUnlockManager0, byte[][] arr2_b) {
    }

    static List access$200(JNIFSUnlockManager jNIFSUnlockManager0, List list0) {
    }

    static List access$300(JNIFSUnlockManager jNIFSUnlockManager0, byte[][] arr2_b) {
    }

    static List access$400(JNIFSUnlockManager jNIFSUnlockManager0, byte[][] arr2_b) {
    }

    private List extractLicenseFromGroupData(List list0) {
    }

    public void fetchAppUnlockLimitAreasV1(JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {

        class dji.fscore.jni.unlock.JNIFSUnlockManager.15 implements JNIUnlockCommonCallbackWith {
            final JNIUnlockCommonCallbackWith val$callback;

            dji.fscore.jni.unlock.JNIFSUnlockManager.15(JNIFSUnlockManager jNIFSUnlockManager0, JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((byte[][])object0));
            }

            public void onSuccess(byte[][] arr2_b) {
            }
        }

    }

    public void fetchCachedLicenseGroupInfoJni(JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {

        class dji.fscore.jni.unlock.JNIFSUnlockManager.3 implements JNIUnlockCommonCallbackWith {
            final JNIUnlockCommonCallbackWith val$callback;

            dji.fscore.jni.unlock.JNIFSUnlockManager.3(JNIFSUnlockManager jNIFSUnlockManager0, JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
                NFZLogUtil.savedLOGD(("[unlock manager]cached license group from jni error, code: " + v));
                JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0 = this.val$callback;
                if(jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0 != null) {
                    jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0.onFailure(v);
                }
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(byte[][] arr2_b) {
            }
        }

    }

    public void fetchCachedLicenseInfoJni(JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {

        class dji.fscore.jni.unlock.JNIFSUnlockManager.4 implements JNIUnlockCommonCallbackWith {
            final JNIUnlockCommonCallbackWith val$callback;

            dji.fscore.jni.unlock.JNIFSUnlockManager.4(JNIFSUnlockManager jNIFSUnlockManager0, JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
            }
        }

    }

    public void fetchServerLicenseGroupInfoJni(UnlockCommonCallbackWithInfo jNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo0) {

        class dji.fscore.jni.unlock.JNIFSUnlockManager.1 implements JNIUnlockCommonCallbackWith {
            final UnlockCommonCallbackWithInfo val$callback;

            dji.fscore.jni.unlock.JNIFSUnlockManager.1(UnlockCommonCallbackWithInfo jNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo0) {
                JNIFSUnlockManager.this = jNIFSUnlockManager0;
                this.val$callback = jNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo0;
                super();
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(byte[][] arr2_b) {
            }
        }

    }

    public void fetchServerLicenseInfoJni(UnlockCommonCallbackWithInfo jNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo0) {
        this.fetchServerLicenseGroupInfoJni(new UnlockCommonCallbackWithInfo(jNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo0) {
            final UnlockCommonCallbackWithInfo val$callback;

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo
            public void onFailure(JNIUnlockError jNIUnlockCommonCallbacks$JNIUnlockError0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
            }
        });
    }

    public void fetchV1LicenseDataInfo(JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {

        class dji.fscore.jni.unlock.JNIFSUnlockManager.13 implements JNIUnlockCommonCallbackWith {
            final JNIUnlockCommonCallbackWith val$callback;

            dji.fscore.jni.unlock.JNIFSUnlockManager.13(JNIFSUnlockManager jNIFSUnlockManager0, JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(byte[][] arr2_b) {
            }
        }

    }

    public void fetchV1LicenseKeysFromServer(JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {
    }

    public List getCurAreasToUnlock() {
    }

    public static JNIFSUnlockManager getInstance() {
    }

    private static native void native_enableLicensesFromAreaIds(int arg0, int[] arg1, JNIUnlockCallback arg2) {
    }

    private static native void native_fetchAppUnlockLimitAreasV1(int arg0, JNIUnlockCommonCallbackWith arg1) {
    }

    private static native void native_fetchCachedLicense(JNIUnlockCommonCallbackWith arg0) {
    }

    private static native void native_fetchServerLicense(JNIUnlockCommonCallbackWith arg0) {
    }

    private static native void native_fetchV1LicenseDataInfo(int arg0, JNIUnlockCommonCallbackWith arg1) {
    }

    private static native void native_fetchV1LicenseKeysFromServer(JNIUnlockCommonCallbackWith arg0) {
    }

    private static native void native_queryFCLicense(int arg0, JNIUnlockCommonCallbackWith arg1) {
    }

    private static native void native_queryUnlockV3KeyVersion(int arg0, JNIUnlockCommonCallbackWith arg1) {
    }

    private static native void native_removeLicensesInAircraft(int arg0, JNIUnlockCallback arg1) {
    }

    private static native void native_setCurrentV1LicenseEnable(int arg0, boolean arg1, JNIUnlockCallback arg2) {
    }

    private static native void native_setLicenseEnable(int arg0, boolean arg1, int arg2, JNIUnlockCommonCallbackWith arg3) {
    }

    private static native void native_unlockAreas(int arg0, int[] arg1, JNIUnlockCallback arg2) {
    }

    private static native void native_unlockSpecialWarningArea(int arg0, int[] arg1, JNIUnlockCallback arg2) {
    }

    private static native void native_uploadLicenseGroupData(int arg0, int arg1, JNIUnlockCallback arg2) {
    }

    private static native void native_uploadV1LicenseData(int arg0, String arg1, JNIUnlockCallback arg2) {
    }

    private List protobufAppUnlockSpacesInfo(byte[][] arr2_b) {
        List list0 = new ArrayList();
        for(int v = 0; v < arr2_b.length; ++v) {
            byte[] arr_b = arr2_b[v];
            try {
                list0.add(((AppUnlockSpacesInfo)AppUnlockSpacesInfo.ADAPTER.Illlllllllll(arr_b)));
            }
            catch(IOException unused_ex) {
            }
        }
        return list0;
    }

    private List protobufGroupBytes2JavaGroupData(byte[][] arr2_b) {
        List list0 = new ArrayList();
        for(int v = 0; v < arr2_b.length; ++v) {
            byte[] arr_b = arr2_b[v];
            try {
                FlyfrbLicenseV3GroupData flyfrbLicenseV3GroupData0 = FlyfrbLicenseV3GroupData.convertFromProtobuf(((LicenseGroupModel)LicenseGroupModel.ADAPTER.Illlllllllll(arr_b)));
                if(!flyfrbLicenseV3GroupData0.isInvalid()) {
                    list0.add(flyfrbLicenseV3GroupData0);
                }
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
            }
        }
        return list0;
    }

    private List protobufV1WhiteListLicenseInfo(byte[][] arr2_b) {
    }

    public void queryFCLicensesJni(JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {

        class dji.fscore.jni.unlock.JNIFSUnlockManager.5 implements JNIUnlockCommonCallbackWith {
            final JNIUnlockCommonCallbackWith val$callback;

            dji.fscore.jni.unlock.JNIFSUnlockManager.5(JNIFSUnlockManager jNIFSUnlockManager0, JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {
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

    public void queryUnlockV3KeyVersionJni(JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {

        class dji.fscore.jni.unlock.JNIFSUnlockManager.6 implements JNIUnlockCommonCallbackWith {
            final JNIUnlockCommonCallbackWith val$callbackWith;

            dji.fscore.jni.unlock.JNIFSUnlockManager.6(JNIFSUnlockManager jNIFSUnlockManager0, JNIUnlockCommonCallbackWith jNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            public void onSuccess(Integer integer0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((Integer)object0));
            }
        }

    }

    public void removeLicensesInAircraft(JNIUnlockCallback jNIUnlockCommonCallbacks$JNIUnlockCallback0) {
    }

    public void setCurAreaIdsToUnlock(List list0) {
    }

    public void setCurSwAreasToUnlock(List list0) {
    }

    public void setCurrentV1LicenseEnable(boolean z, JNIUnlockCallback jNIUnlockCommonCallbacks$JNIUnlockCallback0) {

        class dji.fscore.jni.unlock.JNIFSUnlockManager.14 implements JNIUnlockCallback {
            final JNIUnlockCallback val$callback;

            dji.fscore.jni.unlock.JNIFSUnlockManager.14(JNIFSUnlockManager jNIFSUnlockManager0, JNIUnlockCallback jNIUnlockCommonCallbacks$JNIUnlockCallback0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onSuccess() {
            }
        }

    }

    public void setLicenseEnableJni(boolean z, int v, UnlockCommonCallbackWithInfo jNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo0) {

        class dji.fscore.jni.unlock.JNIFSUnlockManager.8 implements JNIUnlockCommonCallbackWith {
            final UnlockCommonCallbackWithInfo val$callbackWithInfo;

            dji.fscore.jni.unlock.JNIFSUnlockManager.8(JNIFSUnlockManager jNIFSUnlockManager0, UnlockCommonCallbackWithInfo jNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(boolean[] arr_z) {
            }
        }

    }

    public void unlockAreasJni(List list0, UnlockCallbackWithErrorEnum jNIUnlockCommonCallbacks$UnlockCallbackWithErrorEnum0) {

        class dji.fscore.jni.unlock.JNIFSUnlockManager.9 implements JNIUnlockCallback {
            final UnlockCallbackWithErrorEnum val$callback;

            dji.fscore.jni.unlock.JNIFSUnlockManager.9(JNIFSUnlockManager jNIFSUnlockManager0, UnlockCallbackWithErrorEnum jNIUnlockCommonCallbacks$UnlockCallbackWithErrorEnum0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onSuccess() {
            }
        }

    }

    public void unlockAreasLicensesInUavJni(List list0, UnlockCallbackWithErrorEnum jNIUnlockCommonCallbacks$UnlockCallbackWithErrorEnum0) {

        class dji.fscore.jni.unlock.JNIFSUnlockManager.10 implements JNIUnlockCallback {
            final UnlockCallbackWithErrorEnum val$callback;

            dji.fscore.jni.unlock.JNIFSUnlockManager.10(JNIFSUnlockManager jNIFSUnlockManager0, UnlockCallbackWithErrorEnum jNIUnlockCommonCallbacks$UnlockCallbackWithErrorEnum0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onSuccess() {
            }
        }

    }

    public void unlockSwArea(List list0, JNIUnlockCallback jNIUnlockCommonCallbacks$JNIUnlockCallback0) {

        class dji.fscore.jni.unlock.JNIFSUnlockManager.11 implements JNIUnlockCallback {
            final JNIUnlockCallback val$callback;

            dji.fscore.jni.unlock.JNIFSUnlockManager.11(JNIFSUnlockManager jNIFSUnlockManager0, JNIUnlockCallback jNIUnlockCommonCallbacks$JNIUnlockCallback0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onSuccess() {
                JNIUnlockCallback jNIUnlockCommonCallbacks$JNIUnlockCallback0 = this.val$callback;
                if(jNIUnlockCommonCallbacks$JNIUnlockCallback0 != null) {
                    jNIUnlockCommonCallbacks$JNIUnlockCallback0.onSuccess();
                }
            }
        }

    }

    public void uploadLicenseGroupDataJni(int v, UnlockCallbackWithErrorEnum jNIUnlockCommonCallbacks$UnlockCallbackWithErrorEnum0) {
        JNIFSUnlockManager.native_uploadLicenseGroupData(JNIFSEventManager.getInstance().getCurrentDeviceId(), v, new JNIUnlockCallback(jNIUnlockCommonCallbacks$UnlockCallbackWithErrorEnum0) {
            final UnlockCallbackWithErrorEnum val$callback;

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onSuccess() {
            }
        });
    }

    public void uploadV1LicenseData(String s, JNIUnlockCallback jNIUnlockCommonCallbacks$JNIUnlockCallback0) {
        JNIFSUnlockManager.native_uploadV1LicenseData(JNIFSEventManager.getInstance().getCurrentDeviceId(), s, new JNIUnlockCallback(jNIUnlockCommonCallbacks$JNIUnlockCallback0) {
            final JNIUnlockCallback val$callback;

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onSuccess() {
                JNIUnlockCallback jNIUnlockCommonCallbacks$JNIUnlockCallback0 = this.val$callback;
                if(jNIUnlockCommonCallbacks$JNIUnlockCallback0 != null) {
                    jNIUnlockCommonCallbacks$JNIUnlockCallback0.onSuccess();
                }
            }
        });
    }
}

