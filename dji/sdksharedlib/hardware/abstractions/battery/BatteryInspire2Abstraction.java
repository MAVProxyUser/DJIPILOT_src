package dji.sdksharedlib.hardware.abstractions.battery;

import dji.common.battery.PairingState;
import dji.common.error.DJIError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataSmartBatteryGetBarCode;
import dji.midware.data.model.P3.DataSmartBatteryGetPair;
import dji.midware.util.MultipleDataBase.Callback;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.UpdateStoreForGetterCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import java.util.Arrays;

public class BatteryInspire2Abstraction extends BatteryM600Abstraction {
    public final String TAG;

    public void IIlllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryInspire2Abstraction.2 implements Callback {
            final BatteryInspire2Abstraction lQw;
            final DataSmartBatteryGetBarCode lQx;
            final DataSmartBatteryGetBarCode lQy;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryInspire2Abstraction.2(DataSmartBatteryGetBarCode dataSmartBatteryGetBarCode0, DataSmartBatteryGetBarCode dataSmartBatteryGetBarCode1, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                BatteryInspire2Abstraction.this = batteryInspire2Abstraction0;
                this.lQx = dataSmartBatteryGetBarCode0;
                this.lQy = dataSmartBatteryGetBarCode1;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.util.MultipleDataBase$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.util.MultipleDataBase$Callback
            public void onSuccess() {

                class dji.sdksharedlib.hardware.abstractions.battery.BatteryInspire2Abstraction.2.1 implements Callback {
                    final dji.sdksharedlib.hardware.abstractions.battery.BatteryInspire2Abstraction.2 lQz;

                    dji.sdksharedlib.hardware.abstractions.battery.BatteryInspire2Abstraction.2.1(dji.sdksharedlib.hardware.abstractions.battery.BatteryInspire2Abstraction.2 batteryInspire2Abstraction$20) {
                    }

                    @Override  // dji.midware.util.MultipleDataBase$Callback
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Ccode ccode0) {
                    }

                    @Override  // dji.midware.util.MultipleDataBase$Callback
                    public void onSuccess() {
                        if(this.lQz.val$callback != null) {
                            this.lQz.val$callback.onSuccess(PairingState.PAIRED);
                            DJISDKCacheKey dJISDKCacheKey0 = KeyHelper.getBatteryKey(BatteryInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryInspire2Abstraction.this), "PairingState");
                            BatteryInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryInspire2Abstraction.this, PairingState.PAIRED, dJISDKCacheKey0, null);
                        }
                    }
                }

            }
        }

    }

    public void IIllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryInspire2Abstraction.1 implements Callback {
            final DataSmartBatteryGetPair lQu;
            final DataSmartBatteryGetPair lQv;
            final BatteryInspire2Abstraction lQw;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryInspire2Abstraction.1(BatteryInspire2Abstraction batteryInspire2Abstraction0, DataSmartBatteryGetPair dataSmartBatteryGetPair0, DataSmartBatteryGetPair dataSmartBatteryGetPair1, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.util.MultipleDataBase$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Ccode ccode0) {
            }

            @Override  // dji.midware.util.MultipleDataBase$Callback
            public void onSuccess() {
                byte[] arr_b = this.lQu.getCheckSum();
                byte[] arr_b1 = this.lQv.getCheckSum();
                PairingState pairingState0 = arr_b == null || arr_b1 == null || !Arrays.equals(arr_b, arr_b1) ? PairingState.UNPAIRED : PairingState.PAIRED;
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(pairingState0);
                }
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryInspire2Abstraction batteryInspire2Abstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryInspire2Abstraction batteryInspire2Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0, UpdateStoreForGetterCallback dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0) {
    }
}

