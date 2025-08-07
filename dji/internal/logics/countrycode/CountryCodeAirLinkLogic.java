package dji.internal.logics.countrycode;

import android.content.Context;
import android.text.TextUtils;
import com.dji.service.areacode.AreaCodeStrategy;
import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeEvent;
import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeStrategyEvent;
import com.dji.service.areacode.DJIAreaCodeManger;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.util.ContextUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class CountryCodeAirLinkLogic {
    public static final class CountryCodeToSetEvent {
        private final String countryCode;

        CountryCodeToSetEvent(String s) {
        }

        public String getCountryCode() {
            return this.countryCode;
        }
    }

    static class LazyHolder {
        private static final CountryCodeAirLinkLogic jAn;

        static {
        }

        static CountryCodeAirLinkLogic dbl() {
            return LazyHolder.jAn;
        }
    }

    private static final String TAG;
    private boolean areMotorsOn;
    private Context context;
    private String countryAreaCodeCache;
    private Subscription jAa;
    private Subscription jAb;
    private String jAc;
    private String jAd;
    private AreaCodeStrategy jAe;
    private Verifier jAf;
    private DJIParamAccessListener jAg;
    private static final String[] jAh;
    private static final String jAi;
    private static boolean jAj;
    private static final long jzZ;

    static {
    }

    private CountryCodeAirLinkLogic() {
    }

    CountryCodeAirLinkLogic(dji.internal.logics.countrycode.CountryCodeAirLinkLogic.1 countryCodeAirLinkLogic$10) {
    }

    private void HB() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.internal.logics.countrycode.CountryCodeAirLinkLogic.2 implements DJISetCallback {
            final String jAk;
            final CountryCodeAirLinkLogic jAm;
            final InnerCallback val$callback;

            dji.internal.logics.countrycode.CountryCodeAirLinkLogic.2(CountryCodeAirLinkLogic countryCodeAirLinkLogic0, String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                this.jAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0);
            }

            public static void lambda$MvIWVIoXE1q659rcwczsKhwlMzQ(dji.internal.logics.countrycode.CountryCodeAirLinkLogic.2 countryCodeAirLinkLogic$20, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        String s;
        synchronized(this) {
            if(!this.dbj()) {
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0);
                return;
            }
            goto label_5;
        }
        return;
        try {
        label_5:
            s = this.countryAreaCodeCache;
            if(this.jAe == AreaCodeStrategy.IP && !this.dbh()) {
                s = this.jAf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.countryAreaCodeCache, this.context);
                if(s == null) {
                    return;
                }
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return;
        try {
        label_11:
            DJISDKCache.getInstance().setValue(KeyHelper.getAirLinkKey("CountryCode"), s, new DJISetCallback(s, dJISDKCacheHWAbstraction$InnerCallback0) {
                final String jAk;
                final InnerCallback jAl;
                final CountryCodeAirLinkLogic jAm;

                private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                }

                public static void lambda$CCdCR9o0pTV5QtYMP6nkxCRevoQ(dji.internal.logics.countrycode.CountryCodeAirLinkLogic.1 countryCodeAirLinkLogic$10, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                }

                @Override  // dji.sdksharedlib.listener.DJISetCallback
                public void onFails(DJIError dJIError0) {
                }

                @Override  // dji.sdksharedlib.listener.DJISetCallback
                public void onSuccess() {
                }
            });
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v) {
        synchronized(this) {
            this.dbf();
            this.jAb = Observable.timer(v, TimeUnit.MILLISECONDS, Schedulers.computation()).subscribe(new -..Lambda.CountryCodeAirLinkLogic.SrSnGHP6-f9Ib08mHZv3JwhwzV4(runnable0));
        }
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CountryCodeAirLinkLogic countryCodeAirLinkLogic0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CountryCodeAirLinkLogic countryCodeAirLinkLogic0, Runnable runnable0, long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v) {
        synchronized(this) {
            this.stopTimer();
            this.jAa = Observable.timer(v, TimeUnit.MILLISECONDS, Schedulers.computation()).subscribe(new -..Lambda.CountryCodeAirLinkLogic.Kv522etVbjqI3gXVTJN8_9Xmjpk(runnable0));
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, Long long0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CountryCodeAirLinkLogic countryCodeAirLinkLogic0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CountryCodeAirLinkLogic countryCodeAirLinkLogic0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CountryCodeAirLinkLogic countryCodeAirLinkLogic0, Runnable runnable0, long v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, Long long0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeStrategyEvent dJIAreaCodeManger$DJIAreaCodeStrategyEvent0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CountryCodeAirLinkLogic countryCodeAirLinkLogic0) {
    }

    public boolean areMotorsOn() {
    }

    private void bZu() {
    }

    private void dbf() {
    }

    private boolean dbg() {
    }

    private boolean dbh() {
    }

    private boolean dbi() {
    }

    private boolean dbj() {
    }

    private boolean dbk() {
    }

    public void destroy() {
    }

    public static boolean getAutoUpdateCountryCodeEnabled() {
        boolean z;
        Class class0 = CountryCodeAirLinkLogic.class;
        synchronized(class0) {
            CountryCodeAirLinkLogic.jAj = DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContextUtil.getContext(), "DJIAutoSyncCountryCodeEnabledKey", true);
            z = CountryCodeAirLinkLogic.jAj;
        }
        return z;
    }

    public static CountryCodeAirLinkLogic getInstance() {
    }

    public void init(Context context0) {
        this.context = context0;
        this.jAf = new Verifier();
        DJISDKCacheKey dJISDKCacheKey0 = KeyHelper.getFlightControllerKey("AreMotorsOn");
        DJISDKCache.getInstance().startListeningForUpdates(dJISDKCacheKey0, this.jAg, false);
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(dJISDKCacheKey0);
        if(dJISDKCacheParamValue0 != null) {
            this.areMotorsOn = CacheHelper.toBool(dJISDKCacheParamValue0.getData());
        }
        this.countryAreaCodeCache = DJIAreaCodeManger.INSTANCE.getAreaCodeEvent().areaCode;
        this.jAe = DJIAreaCodeManger.INSTANCE.getAreaCodeEvent().hoa;
        this.jAc = null;
        this.jAd = null;
        this.HB();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
    }

    public boolean isUpdateCountryCodeRequired() {
        if(CountryCodeAirLinkLogic.getAutoUpdateCountryCodeEnabled()) {
            return false;
        }
        if(!this.dbj()) {
            return false;
        }
        String s = this.jAe != AreaCodeStrategy.IP || (this.dbh()) ? this.countryAreaCodeCache : this.jAf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.countryAreaCodeCache, this.context);
        return TextUtils.isEmpty(s) ? false : !CountryCodeAirLinkLogic.wd(s);
    }

    public static void lambda$Kv522etVbjqI3gXVTJN8_9Xmjpk(Runnable runnable0, Long long0) {
    }

    public static void lambda$SrSnGHP6-f9Ib08mHZv3JwhwzV4(Runnable runnable0, Long long0) {
    }

    public void lambda$new$0$CountryCodeAirLinkLogic(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
        if(this.shouldUpdateCountryCode(dJIAreaCodeManger$DJIAreaCodeEvent0)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        }
    }

    public void onEvent3BackgroundThread(DJIAreaCodeStrategyEvent dJIAreaCodeManger$DJIAreaCodeStrategyEvent0) {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public static void setAutoUpdateCountryCodeEnabled(boolean z) {
    }

    private boolean shouldUpdateCountryCode(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
    }

    private void stopTimer() {
    }

    private static boolean wd(String s) {
    }
}

