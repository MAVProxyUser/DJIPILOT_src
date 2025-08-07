package dji.sdksharedlib.hardware.abstractions.camera.GD610;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraTauTriggerFFC;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class DJICameraGD610TripleWideAbstraction extends DJICameraGD610DualWideAbstraction {
    @Action("TriggerThermalFFC")
    public void Wwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraTauTriggerFFC dataCameraTauTriggerFFC0 = new DataCameraTauTriggerFFC();
        dataCameraTauTriggerFFC0.setReceiverId(this.dTr());
        dataCameraTauTriggerFFC0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraGD610TripleWideAbstraction lTi;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean cXN() {
    }
}

