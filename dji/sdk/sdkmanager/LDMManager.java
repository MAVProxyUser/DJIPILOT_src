package dji.sdk.sdkmanager;

import com.dji.megatronking.stringfog.lib.AesFog;
import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeEvent;
import dji.common.error.DJIError;
import dji.common.error.DJILDMError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.analytics.DJIAnalyticsEngine;
import dji.internal.ldm.LdmLicense;
import dji.internal.ldm.LdmLicenseResponse;
import dji.internal.ldm.LdmRequestParam;
import dji.midware.encryption.util.AES256Encryption;
import dji.midware.util.ContextUtil;
import dji.midware.util.DJIEventBusUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.midware.util.NetworkUtils;
import dji.sdk.utmiss.OkHttpManager;
import dji.sdksharedlib.extension.CacheHelper;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.HttpUrl.Builder;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Response;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.schedulers.Schedulers;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class LDMManager {
    public interface LDMCallback {
        void onLDMEnabledChange(boolean arg1);

        void onLDMSupportedChange(boolean arg1);
    }

    static class LazyHolder {
        private static final LDMManager INSTANCE;

        static {
        }

        static LDMManager access$100() {
        }
    }

    private static final int COUNT_DOWN_PERIOD;
    private final String GET_LDM_LICENSE_URL;
    private static final String IS_SUPPORTED_CACHE_KEY;
    private static final String LDM_ENCRYPTION_LICENSE;
    private static final String LDM_TIMESTAMP;
    private static final String SUPPORTED_STRING_VALUE;
    private static final String TAG;
    private static final String UNSUPPORTED_STRING_VALUE;
    private Observable callbackThread;
    private volatile boolean isLDMSupported;
    private LDMCallback ldmCallback;
    private Observable ldmCountDownTimer;
    private OkHttpClient mClient;
    private String mLdmServerAesKey;
    private String mLdmSignatureKey;
    protected CompositeSubscription subscription;

    static {
    }

    private LDMManager() {
        this.GET_LDM_LICENSE_URL = "https://dev.dji.com/api/v1/ldm_licenses/load";
        DJIEventBusUtil.register(this);
        this.subscription = new CompositeSubscription();
        Boolean boolean0 = Boolean.valueOf(true);
        this.callbackThread = Observable.just(boolean0).observeOn(Schedulers.computation());
        this.ldmCountDownTimer = Observable.just(boolean0).delay(2L, TimeUnit.MINUTES);
        this.mLdmServerAesKey = AesFog.decode("9E80CB9AEB51F267CCAA87817E0158EEA151E718865CC737A0C8C9FBAFD9F57A4A1968B9D9904BF405F5811F9F7165DF");
        this.mLdmSignatureKey = AesFog.decode("B15FB2057A1F77A916B27BD4850777714662223E96A87473FC04939B353347D3B8BEF8BF414FA316C10B39466389E38A");
        this.initCache();
    }

    LDMManager(dji.sdk.sdkmanager.LDMManager.1 lDMManager$10) {
    }

    static void access$200(LDMManager lDMManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJIError dJIError0) {
    }

    static void access$300(LDMManager lDMManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, LdmLicenseResponse ldmLicenseResponse0) {
    }

    static void access$400(LDMManager lDMManager0, String s) {
    }

    static LDMCallback access$500(LDMManager lDMManager0) {
    }

    void destroy() {
    }

    public void disableLDM() {
        NetworkUtils.bN(false);
        this.invokeCallbackForEnabledChange(false);
        DJIAnalyticsEngine.getInstance().track("LDMDisable", "LDM", null);
    }

    public void enableLDM(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void errorHandler(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJIError dJIError0) {
    }

    private String getAppKey() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    private String getAreaCode() {
    }

    static LDMManager getInstance() {
    }

    public void getLDMSupported(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        Boolean boolean0 = (Boolean)CacheHelper.AB("Connection");
        if(boolean0 != null && (boolean0.booleanValue())) {
            if(!NetworkUtils.isNetworkAvailable()) {
                this.errorHandler(commonCallbacks$CompletionCallbackWith0, DJIError.NO_NETWORK);
                return;
            }
            if(this.mClient == null) {
                this.mClient = OkHttpManager.getInstance().PH();
            }
            Builder httpUrl$Builder0 = HttpUrl.parse("https://dev.dji.com/api/v1/ldm_licenses/load").newBuilder();
            LdmRequestParam ldmRequestParam0 = new LdmRequestParam(this.getAppKey(), this.getPackageName(), "", "1710882580");
            httpUrl$Builder0.addQueryParameter("app_key", ldmRequestParam0.getAppKey());
            httpUrl$Builder0.addQueryParameter("package_name", ldmRequestParam0.getPackageName());
            httpUrl$Builder0.addQueryParameter("country", ldmRequestParam0.getCountry());
            httpUrl$Builder0.addQueryParameter("timestamp", ldmRequestParam0.daf());
            httpUrl$Builder0.addQueryParameter("sign", AES256Encryption.encryptHmacSha256(ldmRequestParam0.dag(), this.mLdmSignatureKey).toUpperCase(Locale.US));
            Request request0 = new dji.thirdparty.okhttp3.Request.Builder().url(httpUrl$Builder0.build()).build();
            this.mClient.newCall(request0).enqueue(new Callback(commonCallbacks$CompletionCallbackWith0) {
                final CompletionCallbackWith val$callback;

                @Override  // dji.thirdparty.okhttp3.Callback
                public void onFailure(Call call0, IOException iOException0) {
                }

                @Override  // dji.thirdparty.okhttp3.Callback
                public void onResponse(Call call0, Response response0) throws IOException {
                }
            });
            return;
        }
        this.errorHandler(commonCallbacks$CompletionCallbackWith0, DJILDMError.PRODUCT_NOT_CONNECTED);
    }

    private DJIError getLocalLicenseError() {
    }

    private String getPackageName() {
    }

    private String getSpEncryptLicense() {
    }

    private String getSupportedStringValue() {
    }

    void init() {
    }

    private void initCache() {
    }

    private void invokeCallbackForEnabledChange(boolean z) {

        class dji.sdk.sdkmanager.LDMManager.4 implements Action1 {
            final boolean val$isEnabled;

            dji.sdk.sdkmanager.LDMManager.4(LDMManager lDMManager0, boolean z) {
            }

            public void call(Boolean boolean0) {
                LDMManager.access$500(LDMManager.this).onLDMEnabledChange(this.val$isEnabled);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private void invokeCallbackForSupportedChange(boolean z) {

        class dji.sdk.sdkmanager.LDMManager.3 implements Action1 {
            final boolean val$isLDMSupported;

            dji.sdk.sdkmanager.LDMManager.3(LDMManager lDMManager0, boolean z) {
            }

            public void call(Boolean boolean0) {
                LDMManager.access$500(LDMManager.this).onLDMSupportedChange(this.val$isLDMSupported);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private boolean isAppIdentity(LdmLicense ldmLicense0) {
    }

    private boolean isAreaSupported(LdmLicense ldmLicense0) {
    }

    public boolean isLDMEnabled() {
    }

    public boolean isLDMSupported() {
    }

    private void lambda$enableLDM$0(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public void onEvent3BackgroundThread(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
    }

    private void saveSupportedToCache(boolean z) {
        if(z) {
            DjiSharedPreferencesManager.Wwwwwwww(ContextUtil.getContext(), "ldm_supported_cache_key", "supported");
            return;
        }
        DjiSharedPreferencesManager.Wwwwwwww(ContextUtil.getContext(), "ldm_supported_cache_key", "unsupported");
    }

    public void setCallback(LDMCallback lDMManager$LDMCallback0) {
    }

    private void startLDMCountDownTimerIfNeeded() {

        class dji.sdk.sdkmanager.LDMManager.2 implements Action1 {
            dji.sdk.sdkmanager.LDMManager.2() {
                LDMManager.this = lDMManager0;
                super();
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Boolean)object0));
            }
        }

    }

    private void successHandle(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, LdmLicenseResponse ldmLicenseResponse0) {
    }

    private void turnOnLDM() {
    }

    private void updateLicenseDataToSp(String s) {
    }

    private void updateLicenseTimestamp() {
    }
}

