package dji.sdk.airlink;

import android.text.TextUtils;
import dji.common.airlink.SignalQualityCallback;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.logics.countrycode.CountryCodeAirLinkLogic.CountryCodeToSetEvent;
import dji.internal.logics.countrycode.CountryCodeAirLinkLogic;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class AirLink extends BaseComponent {
    public interface BaseStationSignalQualityUpdatedCallback {
        void onBaseStationSignalQualityUpdated(int arg1);
    }

    public interface CountryCodeCallback {
        void onRequireUpdateCountryCode();
    }

    private final WiFiLink lCm;
    private final LightbridgeLink lCn;
    private final OcuSyncLink lCo;
    private CountryCodeCallback lCp;

    public AirLink(WiFiLink wiFiLink0, BaseComponent baseComponent0) {
    }

    public void addBaseStationSignalQualityUpdatedCallback(BaseStationSignalQualityUpdatedCallback airLink$BaseStationSignalQualityUpdatedCallback0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    public static boolean getAutoUpdateCountryCodeEnabled() {
        return CountryCodeAirLinkLogic.getAutoUpdateCountryCodeEnabled();
    }

    public LightbridgeLink getLightbridgeLink() {
        return this.lCn;
    }

    public OcuSyncLink getOcuSyncLink() {
    }

    public WiFiLink getWiFiLink() {
        return this.lCm;
    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
    }

    public boolean isLightbridgeLinkSupported() {
    }

    public boolean isOcuSyncLinkSupported() {
    }

    public boolean isUpdateCountryCodeRequired() {
    }

    public boolean isWiFiLinkSupported() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(CountryCodeToSetEvent countryCodeAirLinkLogic$CountryCodeToSetEvent0) {
        if(countryCodeAirLinkLogic$CountryCodeToSetEvent0 != null && !TextUtils.isEmpty(countryCodeAirLinkLogic$CountryCodeToSetEvent0.getCountryCode())) {
            CountryCodeCallback airLink$CountryCodeCallback0 = this.lCp;
            if(airLink$CountryCodeCallback0 != null) {
                airLink$CountryCodeCallback0.onRequireUpdateCountryCode();
            }
        }
    }

    public void removeBaseStationSignalQualityUpdatedCallback(BaseStationSignalQualityUpdatedCallback airLink$BaseStationSignalQualityUpdatedCallback0) {
    }

    public static void setAutoUpdateCountryCodeEnabled(boolean z) {
    }

    public void setCountryCodeCallback(CountryCodeCallback airLink$CountryCodeCallback0) {
        this.lCp = airLink$CountryCodeCallback0;
    }

    public void setDownlinkSignalQualityCallback(SignalQualityCallback signalQualityCallback0) {
    }

    public void setUplinkSignalQualityCallback(SignalQualityCallback signalQualityCallback0) {
    }

    public void updateCountryCode(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.AirLink.1 implements InnerCallback {
            final AirLink lCq;
            final CompletionCallback val$callback;

            dji.sdk.airlink.AirLink.1(AirLink airLink0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }
}

