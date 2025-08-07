package com.dji.industry.pilot.upgrade2.controller;

import android.util.SparseArray;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.midware.data.manager.Dpad.DpadProductManager;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FirmwareChecker {
    private static final String TAG;
    private static int guL;
    private static int guM;
    private static int guQ;
    private static int guR;
    private static int guS;
    private Map gzR;
    private boolean gzS;
    private static int gzT;
    private SparseArray gzU;
    private UpgradeComponent gzV;
    private List gzi;

    static {
    }

    public FirmwareChecker() {
    }

    public FirmwareChecker(List list0) {
    }

    public FirmwareChecker(Map map0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(v >= list0.size()) {
            this.gzS = false;
            commonCallbacks$CompletionCallback0.onResult(null);
            return;
        }
        UpgradeComponent upgradeComponent0 = (UpgradeComponent)list0.get(v);
        UpgradeLog.LOGD(FirmwareChecker.TAG, "doCheckUpgrade index=" + v + " component=" + upgradeComponent0.eet() + " uuid=" + upgradeComponent0.eeu());
        upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.FirmwareChecker.jkDYVswZ5h5wLtCQOoiGk5AYTXc(this, v, list0, commonCallbacks$CompletionCallback0));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, List list1, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(v >= list0.size()) {
            commonCallbacks$CompletionCallbackWith0.onSuccess(Boolean.valueOf(true));
            return;
        }
        UpgradeComponent upgradeComponent0 = (UpgradeComponent)list0.get(v);
        String s = (String)list1.get(v);
        UpgradeLog.LOGD("FirmwareChecker", "doCheckDownloadedState " + upgradeComponent0.eet() + " version=" + s);
        upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwww(s, new CompletionCallbackWith(v, upgradeComponent0, commonCallbacks$CompletionCallbackWith0, list0, list1) {
            final UpgradeComponent gzW;
            final List gzX;
            final List gzY;
            final FirmwareChecker gzZ;
            final CompletionCallbackWith val$callback;
            final int val$index;

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            public void onSuccess(Boolean boolean0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        });
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareChecker firmwareChecker0, int v, List list0, List list1, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.gzS) {
            UpgradeLog.LOGD(FirmwareChecker.TAG, "checking upgrade 跳过");
            commonCallbacks$CompletionCallback0.onResult(null);
            return;
        }
        this.gzS = true;
        ArrayList arrayList0 = new ArrayList();
        List list0 = this.gzi;
        if(list0 == null) {
            Map map0 = this.gzR;
            if(map0 != null) {
                arrayList0.addAll(map0.keySet());
            }
        }
        else {
            arrayList0.addAll(list0);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, arrayList0, commonCallbacks$CompletionCallback0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        List list0 = this.gzi;
        if(list0 == null) {
            Map map0 = this.gzR;
            if(map0 != null) {
                for(Object object1: map0.keySet()) {
                    arrayList0.add(((UpgradeComponent)object1));
                    arrayList1.add(this.gzR.get(((UpgradeComponent)object1)));
                }
            }
        }
        else {
            for(Object object0: list0) {
                arrayList0.add(((UpgradeComponent)object0));
                arrayList1.add(((UpgradeComponent)object0).eem());
            }
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, arrayList0, arrayList1, commonCallbacks$CompletionCallbackWith0);
    }

    static String access$000() {
    }

    public FirmwareUpgradeStateCheckInfo aia() {
    }

    public DJIError bKW() {
        ArrayList arrayList0 = new ArrayList();
        List list0 = this.gzi;
        if(list0 != null) {
            arrayList0.addAll(list0);
            return this.cV(arrayList0);
        }
        Map map0 = this.gzR;
        if(map0 != null) {
            arrayList0.addAll(map0.keySet());
        }
        return this.cV(arrayList0);
    }

    public int bKX() {
        return this.gzV == null ? 50 : this.gzV.bKX();
    }

    public UpgradeComponent bKY() {
    }

    public boolean bKZ() {
    }

    public int bLa() {
        return DpadProductManager.getInstance().isPM430() ? 6 : 3;
    }

    public int bLb() {
        ArrayList arrayList0 = new ArrayList();
        List list0 = this.gzi;
        if(list0 == null) {
            Map map0 = this.gzR;
            if(map0 != null) {
                arrayList0.addAll(map0.keySet());
            }
        }
        else {
            arrayList0.addAll(list0);
        }
        int v = 0;
        for(Object object0: arrayList0) {
            UpgradeComponent upgradeComponent0 = (UpgradeComponent)object0;
            if(upgradeComponent0.een() == null) {
                continue;
            }
            v = (int)(((long)v) + upgradeComponent0.een().getFileSize());
        }
        return v;
    }

    private DJIError cV(List list0) {
    }

    public FirmwareUpgradeStateCheckInfo cW(List list0) {
    }

    public static void lambda$jkDYVswZ5h5wLtCQOoiGk5AYTXc(FirmwareChecker firmwareChecker0, int v, List list0, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    class com.dji.industry.pilot.upgrade2.controller.FirmwareChecker.2 {
        static final int[] cQP;

        static {
        }
    }

}

