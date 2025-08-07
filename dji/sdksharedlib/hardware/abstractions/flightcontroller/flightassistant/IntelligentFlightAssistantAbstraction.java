package dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant;

import dji.common.mission.activetrack.ActiveTrackMode;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.MergeGetFlycParamInfo;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.MergeGetNewFlyParamInfo;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public abstract class IntelligentFlightAssistantAbstraction extends DJISubComponentHWAbstraction {
    protected MergeGetFlycParamInfo lUQ;
    protected MergeGetNewFlyParamInfo lUR;

    @Getter("ActiveBackwardFlyingEnabled")
    public abstract void Www(InnerCallback arg1);

    public abstract void Wwww(InnerCallback arg1);

    public abstract void Wwwww(InnerCallback arg1);

    public abstract void Wwwwww(InnerCallback arg1);

    public abstract void Wwwwwww(InnerCallback arg1);

    public abstract void Wwwwwwww(InnerCallback arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, InnerCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, InnerCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean arg1, InnerCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, InnerCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean arg1, InnerCallback arg2);

    @Setter("CollisionAvoidanceEnabled")
    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, InnerCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMode arg1, InnerCallback arg2);

    @Setter("ActiveTrackGPSAssistantEnabled")
    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean arg1, InnerCallback arg2);

    @Setter("ActiveTrackCircularSpeed")
    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float arg1, InnerCallback arg2);

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }
}

