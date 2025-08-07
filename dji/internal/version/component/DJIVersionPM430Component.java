package dji.internal.version.component;

import dji.midware.data.config.P3.DeviceType;

public class DJIVersionPM430Component extends DJIVersionCmdComponent {
    @Override  // dji.internal.version.DJIVersionBaseComponent
    public boolean dhi() {
    }

    @Override  // dji.internal.version.component.DJIVersionCmdComponent
    protected DeviceType dhr() {
        return DeviceType.DM368;
    }

    @Override  // dji.internal.version.component.DJIVersionCmdComponent
    protected int dhs() {
    }

    @Override  // dji.internal.version.component.DJIVersionCmdComponent
    public String getComponentName() {
        return DJIVersionPM430Component.class.getSimpleName();
    }
}

