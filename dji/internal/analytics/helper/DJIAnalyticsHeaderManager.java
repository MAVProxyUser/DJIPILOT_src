package dji.internal.analytics.helper;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build.VERSION;
import android.text.TextUtils;
import dji.common.error.DJIError;
import dji.internal.analytics.DJIAnalyticsEngine;
import dji.internal.network.DJIAnalyticsEvent;
import dji.log.DJILog;
import dji.sdk.base.BaseProduct;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.HashMap;
import java.util.Map;

public class DJIAnalyticsHeaderManager {
    private static final String DEFAULT_STRING_VALUE;
    private static final String NON_AUTHORIZED_SN;
    private static final String PLATFORM;
    private static final String TAG;
    private String appKey;
    private String cameraName;
    private String connectedSessionId;
    private long connectionSessionTimeout;
    private String displayName;
    private DJIParamAccessListener firmwareListener;
    private String installId;
    private static DJIAnalyticsHeaderManager instance;
    private boolean isReleaseMode;
    private String locale;
    private String platform;
    private static BaseProduct product;
    private String productFirmwareVersion;
    private String productId;
    private String productName;
    private DJIParamAccessListener rcDisplayNameListener;
    private String registeredSessionId;
    private String remoteControllerId;
    private String remoteControllerName;
    private String sdkVersion;

    static {
        DJIAnalyticsHeaderManager.TAG = DJIAnalyticsHeaderManager.class.getSimpleName();
    }

    static String access$000() {
    }

    static String access$100(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0) {
    }

    static String access$102(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0, String s) {
    }

    static String access$200(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0) {
    }

    static String access$202(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0, String s) {
    }

    static void access$300(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0, DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    static void access$400(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0, DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    static void access$500(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0, DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    static void access$600(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0, DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    static void access$700(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0, String s) {
    }

    static void access$800(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0, String s) {
    }

    private static String capitalize(String s) {
        if(TextUtils.isEmpty(s)) {
            return s;
        }
        char[] arr_c = s.toCharArray();
        StringBuilder stringBuilder0 = new StringBuilder();
        int v1 = 1;
        for(int v = 0; v < arr_c.length; ++v) {
            int v2 = arr_c[v];
            if(v1 != 0 && (Character.isLetter(((char)v2)))) {
                stringBuilder0.append(Character.toUpperCase(((char)v2)));
                v1 = 0;
            }
            else {
                if(Character.isWhitespace(((char)v2))) {
                    v1 = 1;
                }
                stringBuilder0.append(((char)v2));
            }
        }
        return stringBuilder0.toString();
    }

    private void checkReleaseMode() {
    }

    public DJIAnalyticsEvent createEventWithHeaders(String s, String s1, Map map0) {
    }

    public void destroy() {
    }

    public void generateNewRegisterSessionId() {
        this.registeredSessionId = "dd3196e8-1992-48e9-9adb-17acbccfbfa3";
        DJIAnalyticsSession.setRegisteredSessionId("dd3196e8-1992-48e9-9adb-17acbccfbfa3");
    }

    public String getAppKey() {
        Context context0 = DJISDKManager.getInstance().getContext();
        if(context0 != null) {
            try {
                return context0.getPackageManager().getApplicationInfo("com.dji.industry.pilot", 0x80).metaData.getString("com.dji.sdk.API_KEY");
            }
            catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                DJILog.e("DJIAnalyticsHeaderManager", "Exception is: " + packageManager$NameNotFoundException0.getMessage(), new Object[0]);
            }
        }
        return "";
    }

    public String getConnectedSessionId() {
    }

    public static Map getDeviceInfo() {
        Map map0 = new HashMap();
        map0.put("deviceModel", DJIAnalyticsHeaderManager.getDeviceModel());
        map0.put("deviceOperatingSystemVersion", DJIAnalyticsHeaderManager.getOSVersion());
        return map0;
    }

    private static String getDeviceModel() {
    }

    public String getDisplayName() {
    }

    public void getHandheldInfo() {

        class dji.internal.analytics.helper.DJIAnalyticsHeaderManager.7 implements DJIGetCallback {
            dji.internal.analytics.helper.DJIAnalyticsHeaderManager.7(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public String getInstallId() {
    }

    public static DJIAnalyticsHeaderManager getInstance() {
    }

    public String getLocale() {
    }

    private static String getOSVersion() {
        return Build.VERSION.RELEASE;
    }

    public String getProductFirmwareVersion() {
    }

    public String getProductId() {
        return this.productId;
    }

    public void getProductInformation() {

        class dji.internal.analytics.helper.DJIAnalyticsHeaderManager.10 implements DJIGetCallback {
            dji.internal.analytics.helper.DJIAnalyticsHeaderManager.10() {
                DJIAnalyticsHeaderManager.this = dJIAnalyticsHeaderManager0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }


        class dji.internal.analytics.helper.DJIAnalyticsHeaderManager.9 implements DJIGetCallback {
            dji.internal.analytics.helper.DJIAnalyticsHeaderManager.9(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                if(dJISDKCacheParamValue0 != null && dJISDKCacheParamValue0.getData() != null) {
                    DJIAnalyticsHeaderManager.access$800(DJIAnalyticsHeaderManager.this, ((String)dJISDKCacheParamValue0.getData()));
                    DJIAnalyticsHeaderManager.this.getRemoteControllerInfo();
                    return;
                }
                DJIAnalyticsHeaderManager.access$800(DJIAnalyticsHeaderManager.this, "N/A");
            }
        }

    }

    public String getProductName() {
    }

    public String getRegisteredSessionId() {
    }

    public boolean getReleaseMode() {
    }

    public void getRemoteControllerInfo() {

        class dji.internal.analytics.helper.DJIAnalyticsHeaderManager.8 implements DJIGetCallback {
            dji.internal.analytics.helper.DJIAnalyticsHeaderManager.8(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                DJIAnalyticsHeaderManager.access$700(DJIAnalyticsHeaderManager.this, "N/A");
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public String getSDKVersion() {
    }

    private void handleCameraFirmwareVersionUpdate(DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    private void handleFlightControllerFirmwareVersionUpdate(DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    private void handleGimbalFirmwareVersionUpdate(DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    private void handleRemoteControllerFirmwareVersionUpdate(DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    public void init() {
    }

    private void initHeaders() {
    }

    private void initListeners() {

        class dji.internal.analytics.helper.DJIAnalyticsHeaderManager.1 implements DJIParamAccessListener {
            dji.internal.analytics.helper.DJIAnalyticsHeaderManager.1(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }


        class dji.internal.analytics.helper.DJIAnalyticsHeaderManager.2 implements DJIParamAccessListener {
            dji.internal.analytics.helper.DJIAnalyticsHeaderManager.2(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }


        class dji.internal.analytics.helper.DJIAnalyticsHeaderManager.3 implements DJIParamAccessListener {
            dji.internal.analytics.helper.DJIAnalyticsHeaderManager.3(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }


        class dji.internal.analytics.helper.DJIAnalyticsHeaderManager.4 implements DJIParamAccessListener {
            dji.internal.analytics.helper.DJIAnalyticsHeaderManager.4(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }


        class dji.internal.analytics.helper.DJIAnalyticsHeaderManager.5 implements DJIParamAccessListener {
            dji.internal.analytics.helper.DJIAnalyticsHeaderManager.5(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }


        class dji.internal.analytics.helper.DJIAnalyticsHeaderManager.6 implements DJIParamAccessListener {
            dji.internal.analytics.helper.DJIAnalyticsHeaderManager.6(DJIAnalyticsHeaderManager dJIAnalyticsHeaderManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    public void markProductConnect() {
        int v1;
        this.updateHeaders();
        long v = this.connectionSessionTimeout;
        if(System.currentTimeMillis() - DJIAnalyticsSession.getLastDisconnectedTime() < v) {
            this.connectedSessionId = "";
            v1 = TextUtils.isEmpty(this.connectedSessionId) ? 1 : 0;
        }
        else {
            v1 = 1;
        }
        if(v1 != 0) {
            if(DJIAnalyticsSession.isConnectedSession()) {
                DJIAnalyticsEngine.getInstance().trackConnectedSessionEnd();
            }
            DJIAnalyticsSession.setConnectedSessionId("bce12a7b-cbc7-4636-b7ff-97e90c852d9f");
            this.connectedSessionId = "bce12a7b-cbc7-4636-b7ff-97e90c852d9f";
            DJIAnalyticsEngine.getInstance().trackConnectedSessionStart();
        }
        DJIAnalyticsSession.setIsConnectedSession(true);
    }

    public void markProductDisconnect() {
        DJIAnalyticsSession.setDisconnectedTime();
        DJIAnalyticsSession.setIsConnectedSession(false);
        DJIAnalyticsEngine.getInstance().trackConnectedSessionEnd();
        this.connectedSessionId = "N/A";
    }

    public void refreshProductInformation() {
    }

    public void setConnectionSessionTimeout(int v) {
    }

    private void setProductID(String s) {
    }

    private void setRemoteControllerName(String s) {
    }

    private void setRemoteControllerSerialNumber(String s) {
    }

    private void storeFirmwareVersion(String s, String s1) {
    }

    public void updateHeaders() {
    }
}

