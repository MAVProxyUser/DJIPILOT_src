package dji.internal.version.component;

import dji.midware.data.config.P3.DeviceType;

public class DJIVersionPM420RcComponent extends DJIVersionInspire2RcComponent {
    @Override  // dji.internal.version.component.DJIVersionInspire2RcComponent
    protected int getDeviceId() {
        return 1;
    }

    @Override  // dji.internal.version.component.DJIVersionInspire2RcComponent
    public DeviceType getDeviceType() {
    }
}

