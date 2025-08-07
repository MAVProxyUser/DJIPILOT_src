package dji.dbox.upgrade.strategy;

import android.content.Context;
import dji.dbox.upgrade.collectpacks.UpBaseCollector;
import dji.dbox.upgrade.collectpacks.UpCollectorFactory;
import dji.dbox.upgrade.collectpacks.UpCollectorListener;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.server.DJIUpServerManager;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;

public class RcOnly extends AbstractStrategy {
    private UpBaseCollector jcd;

    static UpBaseCollector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcOnly rcOnly0) {
        return rcOnly0.jcd;
    }

    @Override  // dji.dbox.upgrade.strategy.AbstractStrategy
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DJIUpDeviceType dJIUpDeviceType0, DJIUpDeviceType dJIUpDeviceType1) {
        this.jcd = UpCollectorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, dJIUpDeviceType0);
        this.jcd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIUpServerManager(context0, dJIUpDeviceType0.toString()));
        DJIUpStatusHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcd.cOZ());
        DJIUpStatusHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIUpStatus[]{this.jcd.cOZ()});
        this.jcd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new UpCollectorListener() {
            final RcOnly jcv;

            @Override  // dji.dbox.upgrade.collectpacks.UpCollectorListener
            public void cPc() {
            }

            @Override  // dji.dbox.upgrade.collectpacks.UpCollectorListener
            public void cPd() {
            }
        });
        this.jcd.cOy();
    }

    @Override  // dji.dbox.upgrade.strategy.AbstractStrategy
    public void aD(boolean z) {
        UpBaseCollector upBaseCollector0 = this.jcd;
        if(upBaseCollector0 != null) {
            upBaseCollector0.aD(z);
        }
    }
}

