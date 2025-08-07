package com.dji.industry.pilot.flightbase.setting.common.liveshare;

import android.view.View;
import butterknife.Unbinder;

public class GB28181ConfigFragment_ViewBinding implements Unbinder {
    private GB28181ConfigFragment dRQ;

    public GB28181ConfigFragment_ViewBinding(GB28181ConfigFragment gB28181ConfigFragment0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        GB28181ConfigFragment gB28181ConfigFragment0 = this.dRQ;
        if(gB28181ConfigFragment0 != null) {
            this.dRQ = null;
            gB28181ConfigFragment0.mServerAddress = null;
            gB28181ConfigFragment0.mServerPort = null;
            gB28181ConfigFragment0.mServerId = null;
            gB28181ConfigFragment0.mClientId = null;
            gB28181ConfigFragment0.mClientPassword = null;
            gB28181ConfigFragment0.mClientChannel1 = null;
            gB28181ConfigFragment0.mClientChannel2 = null;
            gB28181ConfigFragment0.mClientPort = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

