package dji.internal.version.component;

import dji.midware.data.config.P3.DeviceType;

public class DJIVersionPM430RcComponent extends DJIVersionCmdComponent {
    @Override  // dji.internal.version.component.DJIVersionCmdComponent
    protected DeviceType dhr() {
        return DeviceType.DM368_G;
    }

    @Override  // dji.internal.version.component.DJIVersionCmdComponent
    protected int dhs() {
    }
}

