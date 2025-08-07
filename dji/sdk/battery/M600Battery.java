package dji.sdk.battery;

import dji.common.battery.BatteryState.Callback;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.Timer;
import java.util.TimerTask;

public class M600Battery extends AircraftBattery {
    private static String TAG;
    protected TimerTask lDE;
    protected Timer lDF;
    protected DJIParamAccessListener lDG;

    static {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0) {
        dJIParamAccessListener0.onValueChange(dJISDKCacheKey0, null, DJISDKCache.getInstance().getAvailableValue(dJISDKCacheKey0));
        DJISDKCache.getInstance().startListeningForUpdates(dJISDKCacheKey0, dJIParamAccessListener0, false);
    }

    @Override  // dji.sdk.battery.AircraftBattery
    public void destroy() {
        super.destroy();
        TimerTask timerTask0 = this.lDE;
        if(timerTask0 != null) {
            timerTask0.cancel();
        }
        Timer timer0 = this.lDF;
        if(timer0 != null) {
            timer0.cancel();
        }
        this.unregisterListener();
    }

    public void registerListener() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(this.index, "IsBigBattery"), this.lDG);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(this.index, "LifetimeRemaining"), this.lDG);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(this.index, "NumberOfDischarges"), this.lDG);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(this.index, "FullChargeCapacity"), this.lDG);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(this.index, "ChargeRemainingInPercent"), this.lDG);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(this.index, "ChargeRemaining"), this.lDG);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(this.index, "Voltage"), this.lDG);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(this.index, "Current"), this.lDG);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(this.index, "Temperature"), this.lDG);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(this.index, "ConnectionState"), this.lDG);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(this.index, "SelfHeatingState"), this.lDG);
    }

    @Override  // dji.sdk.battery.Battery
    public void setStateCallback(Callback batteryState$Callback0) {

        class dji.sdk.battery.M600Battery.1 extends TimerTask {
            final M600Battery lDH;

            dji.sdk.battery.M600Battery.1() {
                M600Battery.this = m600Battery0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public void unregisterListener() {
    }

    class dji.sdk.battery.M600Battery.2 implements DJIParamAccessListener {
        final M600Battery lDH;

        dji.sdk.battery.M600Battery.2(M600Battery m600Battery0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

