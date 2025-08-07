package dji.sdksharedlib.hardware.abstractions.remotecontroller;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetSNOfMavicAirRC;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class DJIRCMavicAirAbstraction extends DJIRCSparkAbstraction {
    private static final String TAG;

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCMavicAirAbstraction.1 implements DJIDataCallBack {
            final DataCommonGetSNOfMavicAirRC mdf;
            final DJIRCMavicAirAbstraction mdg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCMavicAirAbstraction.1(DJIRCMavicAirAbstraction dJIRCMavicAirAbstraction0, DataCommonGetSNOfMavicAirRC dataCommonGetSNOfMavicAirRC0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCSparkAbstraction
    protected String dVD() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    protected boolean dec() {
    }
}

