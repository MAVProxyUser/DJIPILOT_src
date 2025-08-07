package com.dji.industry.pilot.utils;

import android.content.Context;
import com.dji.mobileinfra.cloudcontrol.Callback;
import com.dji.mobileinfra.cloudcontrol.CloudControl;
import com.dji.mobileinfra.cloudcontrol.CloudControlBuilder;
import com.dji.mobileinfra.cloudcontrol.CloudControlConfiguration.Entry;
import com.dji.mobileinfra.cloudcontrol.CloudControlConfiguration.Namespace;
import com.dji.mobileinfra.cloudcontrol.CloudControlConfiguration;
import com.dji.mobileinfra.cloudcontrol.RequestBuilder;

public class PilotCloudControl {
    private static final String NAMESPACE;
    private static final String TAG;
    private static final String gEW;
    private static PilotCloudControl gEX;
    private boolean gEY;

    static {
    }

    public boolean aBu() {
        if(!this.gEY) {
            return false;
        }
        CloudControlConfiguration cloudControlConfiguration0 = CloudControl.bYQ().bYO();
        if(cloudControlConfiguration0 == null) {
            return false;
        }
        Namespace cloudControlConfiguration$Namespace0 = cloudControlConfiguration0.ow("control");
        if(cloudControlConfiguration$Namespace0 == null) {
            return false;
        }
        Entry cloudControlConfiguration$Entry0 = cloudControlConfiguration$Namespace0.oy("map_tile");
        if(cloudControlConfiguration$Entry0 == null) {
            return false;
        }
        String s = cloudControlConfiguration$Entry0.getStringValue();
        return s != null && (s.startsWith("http"));
    }

    public static PilotCloudControl bOM() {
        return PilotCloudControl.gEX;
    }

    public String bON() {
    }

    public void init(Context context0) {
        CloudControl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CloudControlBuilder(context0).ou("dji-pilot"));
        RequestBuilder requestBuilder0 = new RequestBuilder().oB("control");
        CloudControl.bYQ().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(requestBuilder0, new Callback() {
            final PilotCloudControl gEZ;

            @Override  // com.dji.mobileinfra.cloudcontrol.Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CloudControlConfiguration cloudControlConfiguration0) {
            }

            @Override  // com.dji.mobileinfra.cloudcontrol.Callback
            public void onError(Throwable throwable0) {
            }
        });
        this.gEY = true;
    }
}

