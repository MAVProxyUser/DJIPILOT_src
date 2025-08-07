package dji.dbox.upgrade.strategy;

import android.content.Context;
import dji.dbox.upgrade.collectpacks.UpBaseCollector;
import dji.dbox.upgrade.collectpacks.UpCollectorListener;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor.UpAsyncObjMonitorListener;
import dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor.UpAsyncObject;

public class McDiffRc extends AbstractStrategy {
    private UpBaseCollector jcd;
    private UpBaseCollector jce;

    static UpBaseCollector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(McDiffRc mcDiffRc0) {
    }

    static UpBaseCollector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(McDiffRc mcDiffRc0) {
    }

    @Override  // dji.dbox.upgrade.strategy.AbstractStrategy
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DJIUpDeviceType dJIUpDeviceType0, DJIUpDeviceType dJIUpDeviceType1) {

        class dji.dbox.upgrade.strategy.McDiffRc.1 implements UpAsyncObjMonitorListener {
            final DJIUpDeviceType jcf;
            final McDiffRc jcg;

            dji.dbox.upgrade.strategy.McDiffRc.1(DJIUpDeviceType dJIUpDeviceType0) {
                McDiffRc.this = mcDiffRc0;
                this.jcf = dJIUpDeviceType0;
                super();
            }

            @Override  // dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor$UpAsyncObjMonitorListener
            public void cNV() {
            }

            @Override  // dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor$UpAsyncObjMonitorListener
            public void cNW() {
            }
        }


        class dji.dbox.upgrade.strategy.McDiffRc.2 implements UpAsyncObjMonitorListener {
            final McDiffRc jcg;

            dji.dbox.upgrade.strategy.McDiffRc.2() {
                McDiffRc.this = mcDiffRc0;
                super();
            }

            @Override  // dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor$UpAsyncObjMonitorListener
            public void cNV() {
            }

            @Override  // dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor$UpAsyncObjMonitorListener
            public void cNW() {
                McDiffRc.this.jcc.cPd();
            }
        }


        class dji.dbox.upgrade.strategy.McDiffRc.3 implements UpCollectorListener {
            final DJIUpDeviceType jcf;
            final McDiffRc jcg;
            final UpAsyncObject jch;
            final UpAsyncObject jci;

            dji.dbox.upgrade.strategy.McDiffRc.3(DJIUpDeviceType dJIUpDeviceType0, UpAsyncObject upAsyncObjectsMonitor$UpAsyncObject0, UpAsyncObject upAsyncObjectsMonitor$UpAsyncObject1) {
                McDiffRc.this = mcDiffRc0;
                this.jcf = dJIUpDeviceType0;
                this.jch = upAsyncObjectsMonitor$UpAsyncObject0;
                this.jci = upAsyncObjectsMonitor$UpAsyncObject1;
                super();
            }

            @Override  // dji.dbox.upgrade.collectpacks.UpCollectorListener
            public void cPc() {
            }

            @Override  // dji.dbox.upgrade.collectpacks.UpCollectorListener
            public void cPd() {
            }
        }


        class dji.dbox.upgrade.strategy.McDiffRc.4 implements UpCollectorListener {
            final McDiffRc jcg;
            final UpAsyncObject jcj;
            final DJIUpDeviceType jck;
            final UpAsyncObject jcl;

            dji.dbox.upgrade.strategy.McDiffRc.4(UpAsyncObject upAsyncObjectsMonitor$UpAsyncObject0, DJIUpDeviceType dJIUpDeviceType0, UpAsyncObject upAsyncObjectsMonitor$UpAsyncObject1) {
                McDiffRc.this = mcDiffRc0;
                this.jcj = upAsyncObjectsMonitor$UpAsyncObject0;
                this.jck = dJIUpDeviceType0;
                this.jcl = upAsyncObjectsMonitor$UpAsyncObject1;
                super();
            }

            @Override  // dji.dbox.upgrade.collectpacks.UpCollectorListener
            public void cPc() {
            }

            @Override  // dji.dbox.upgrade.collectpacks.UpCollectorListener
            public void cPd() {
                this.jcl.cRS();
            }
        }

    }

    @Override  // dji.dbox.upgrade.strategy.AbstractStrategy
    public void aD(boolean z) {
    }
}

