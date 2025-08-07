package dji.dbox.upgrade.strategy;

import android.content.Context;
import dji.dbox.upgrade.collectpacks.UpBaseCollector;
import dji.dbox.upgrade.collectpacks.UpCollectorListener;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor.UpAsyncObjMonitorListener;
import dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor.UpAsyncObject;
import dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor;
import java.util.ArrayList;
import java.util.List;

public class RcDiffMcDiffBs extends AbstractStrategy {
    private UpBaseCollector jcd;
    private UpBaseCollector jce;
    private UpBaseCollector jcp;
    private List jcq;
    private DJIUpDeviceType jcr;

    @Override  // dji.dbox.upgrade.strategy.AbstractStrategy
    public void Wwwwwwwwwwwwwwwwwwww(DJIUpDeviceType dJIUpDeviceType0) {
    }

    static UpBaseCollector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcDiffMcDiffBs rcDiffMcDiffBs0) {
    }

    private UpAsyncObject[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpBaseCollector upBaseCollector0) {
        UpAsyncObject upAsyncObjectsMonitor$UpAsyncObject0 = upBaseCollector0.cPa();
        UpAsyncObject upAsyncObjectsMonitor$UpAsyncObject1 = new UpAsyncObject();
        upBaseCollector0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new UpCollectorListener(upAsyncObjectsMonitor$UpAsyncObject0, upAsyncObjectsMonitor$UpAsyncObject1) {
            final RcDiffMcDiffBs jcs;
            final UpAsyncObject jct;
            final UpAsyncObject jcu;

            {
                RcDiffMcDiffBs.this = rcDiffMcDiffBs0;
                this.jct = upAsyncObjectsMonitor$UpAsyncObject0;
                this.jcu = upAsyncObjectsMonitor$UpAsyncObject1;
                super();
            }

            @Override  // dji.dbox.upgrade.collectpacks.UpCollectorListener
            public void cPc() {
            }

            @Override  // dji.dbox.upgrade.collectpacks.UpCollectorListener
            public void cPd() {
                this.jcu.cRS();
            }
        });
        return new UpAsyncObject[]{upAsyncObjectsMonitor$UpAsyncObject0, upAsyncObjectsMonitor$UpAsyncObject1};
    }

    static UpBaseCollector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcDiffMcDiffBs rcDiffMcDiffBs0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpBaseCollector upBaseCollector0) {
    }

    static UpBaseCollector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcDiffMcDiffBs rcDiffMcDiffBs0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpBaseCollector upBaseCollector0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpBaseCollector upBaseCollector0, UpBaseCollector upBaseCollector1, UpBaseCollector upBaseCollector2) {
        int v = upBaseCollector0 == null ? 0 : upBaseCollector0.cOZ().cPj();
        if(upBaseCollector1 != null) {
            v |= upBaseCollector1.cOZ().cPj();
        }
        if(upBaseCollector2 != null) {
            v |= upBaseCollector2.cOZ().cPj();
        }
        return v != 0;
    }

    private UpBaseCollector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DJIUpDeviceType dJIUpDeviceType0, List list0, List list1) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcDiffMcDiffBs rcDiffMcDiffBs0) {
    }

    @Override  // dji.dbox.upgrade.strategy.AbstractStrategy
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DJIUpDeviceType dJIUpDeviceType0, DJIUpDeviceType dJIUpDeviceType1) {
        if(dJIUpDeviceType0 == null) {
            return;
        }
        this.jcq = new ArrayList();
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        this.jcd = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, dJIUpDeviceType0, arrayList0, arrayList1);
        if(dJIUpDeviceType1 != null) {
            this.jce = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, dJIUpDeviceType1, arrayList0, arrayList1);
        }
        DJIUpDeviceType dJIUpDeviceType2 = this.jcr;
        if(dJIUpDeviceType2 != null) {
            this.jcp = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, dJIUpDeviceType2, arrayList0, arrayList1);
        }
        dji.dbox.upgrade.strategy.RcDiffMcDiffBs.1 rcDiffMcDiffBs$10 = new UpAsyncObjMonitorListener() {
            final RcDiffMcDiffBs jcs;

            @Override  // dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor$UpAsyncObjMonitorListener
            public void cNV() {
            }

            @Override  // dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor$UpAsyncObjMonitorListener
            public void cNW() {
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: RcDiffMcDiffBs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcs)) {
                    DJIUpStatus dJIUpStatus0 = (DJIUpStatus)object0;
                    if(dJIUpStatus0 == null || !dJIUpStatus0.bMo() || !dJIUpStatus0.Gi()) {
                        continue;
                    }
                    arrayList0.add(dJIUpStatus0);
                }
                DJIUpStatusHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIUpStatus[])arrayList0.toArray(new DJIUpStatus[0])));
                DJIUpStatusHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIUpStatus[])RcDiffMcDiffBs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcs).toArray(new DJIUpStatus[0])));
                this.jcs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcDiffMcDiffBs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcs));
                this.jcs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcDiffMcDiffBs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcs));
                this.jcs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcDiffMcDiffBs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcs));
                DJIUpStatusHelper.pw(this.jcs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcDiffMcDiffBs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcs), RcDiffMcDiffBs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcs), RcDiffMcDiffBs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcs)));
                DJIUpStatusHelper.pv(this.jcs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcDiffMcDiffBs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcs), RcDiffMcDiffBs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcs), RcDiffMcDiffBs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcs)));
                this.jcs.jcc.cPc();
            }
        };
        new UpAsyncObjectsMonitor(((UpAsyncObject[])arrayList0.toArray(new UpAsyncObject[arrayList0.size()]))).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rcDiffMcDiffBs$10);
        dji.dbox.upgrade.strategy.RcDiffMcDiffBs.2 rcDiffMcDiffBs$20 = new UpAsyncObjMonitorListener() {
            final RcDiffMcDiffBs jcs;

            @Override  // dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor$UpAsyncObjMonitorListener
            public void cNV() {
            }

            @Override  // dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor$UpAsyncObjMonitorListener
            public void cNW() {
            }
        };
        new UpAsyncObjectsMonitor(((UpAsyncObject[])arrayList1.toArray(new UpAsyncObject[arrayList1.size()]))).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rcDiffMcDiffBs$20);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcd);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jce);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jcp);
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpBaseCollector upBaseCollector0, UpBaseCollector upBaseCollector1, UpBaseCollector upBaseCollector2) {
    }

    @Override  // dji.dbox.upgrade.strategy.AbstractStrategy
    public void aD(boolean z) {
    }
}

