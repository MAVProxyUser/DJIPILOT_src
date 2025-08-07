package dji.sdksharedlib.hardware.abstractions.remotecontroller;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetSNOfMavicRC;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class DJIRCPhantom4PSDRAbstraction extends DJIRCPhantom3Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4PSDRAbstraction.1 implements DJIDataCallBack {
            final DataCommonGetSNOfMavicRC mcT;
            final DJIRCPhantom4PSDRAbstraction mdG;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom4PSDRAbstraction.1(DJIRCPhantom4PSDRAbstraction dJIRCPhantom4PSDRAbstraction0, DataCommonGetSNOfMavicRC dataCommonGetSNOfMavicRC0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPhantom3Abstraction
    protected String dVD() {
    }
}

