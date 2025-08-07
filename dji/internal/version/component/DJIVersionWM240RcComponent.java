package dji.internal.version.component;

import dji.midware.data.config.P3.DeviceType;

public class DJIVersionWM240RcComponent extends DJIVersionInspire2RcComponent {
    @Override  // dji.internal.version.DJIVersionBaseComponent
    public boolean dhi() {
        return false;
    }

    @Override  // dji.internal.version.component.DJIVersionInspire2RcComponent
    protected int getDeviceId() {
    }

    @Override  // dji.internal.version.component.DJIVersionInspire2RcComponent
    public DeviceType getDeviceType() {
        return DeviceType.DM368_G;
    }
}

