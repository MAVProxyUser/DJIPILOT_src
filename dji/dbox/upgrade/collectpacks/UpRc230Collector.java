package dji.dbox.upgrade.collectpacks;

import android.content.Context;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.midware.data.config.P3.DeviceType;
import java.util.ArrayList;

public class UpRc230Collector extends UpRcParallelCollector {
    UpRc230Collector(Context context0, DJIUpDeviceType dJIUpDeviceType0) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpRcParallelCollector
    public void aD(boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpRcParallelCollector
    public void cOJ() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    public ArrayList cOK() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractParallelCollector
    public void cOy() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpRcParallelCollector
    protected int getDeviceId() {
        return 0;
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpRcParallelCollector
    protected DeviceType getDeviceType() {
        return DeviceType.WIFI_G;
    }
}

