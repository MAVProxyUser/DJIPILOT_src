package dji.dbox.upgrade.collectpacks;

import android.content.Context;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.model.DJIUpListElement.ReleaseNote;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.dbox.upgrade.p4.utils.DJISdBigPackageScanHelper.Callback;
import dji.dbox.upgrade.p4.utils.DJISdBigPackageScanHelper.SdTarModel;
import dji.dbox.upgrade.p4.utils.DJISdBigPackageScanHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class UpWm335Collector extends UpWm220Collector {
    private DJISdBigPackageScanHelper iWd;

    UpWm335Collector(Context context0, DJIUpDeviceType dJIUpDeviceType0) {
    }

    static DJIUpListElement Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpWm335Collector upWm335Collector0, SdTarModel dJISdBigPackageScanHelper$SdTarModel0) {
    }

    private DJIUpListElement Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdTarModel dJISdBigPackageScanHelper$SdTarModel0) {
        DJIUpListElement dJIUpListElement0 = new DJIUpListElement();
        dJIUpListElement0.product_version = dJISdBigPackageScanHelper$SdTarModel0.product_version;
        dJIUpListElement0.isFromSDCard = true;
        dJIUpListElement0.sdTarPath = dJISdBigPackageScanHelper$SdTarModel0.jbu;
        ReleaseNote dJIUpListElement$ReleaseNote0 = new ReleaseNote();
        dJIUpListElement$ReleaseNote0.zh_cn = dJISdBigPackageScanHelper$SdTarModel0.gBR;
        dJIUpListElement0.release_note = dJIUpListElement$ReleaseNote0;
        DJIUpCfgModel dJIUpCfgModel0 = new DJIUpCfgModel();
        File file0 = new File(dJISdBigPackageScanHelper$SdTarModel0.jbu);
        if(file0.exists()) {
            dJIUpCfgModel0.cMa = (int)file0.length();
        }
        dJIUpCfgModel0.iWE = dJISdBigPackageScanHelper$SdTarModel0.product_version;
        dJIUpCfgModel0.deviceId = dJISdBigPackageScanHelper$SdTarModel0.deviceId;
        dJIUpListElement0.cfgModel = dJIUpCfgModel0;
        return dJIUpListElement0;
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpWm220Collector
    public void aD(boolean z) {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractCollector
    public void cOJ() {
        super.cOJ();
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractCollector
    public ArrayList cOK() {
        return super.cOK();
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpWm220Collector
    protected void cOM() {
    }

    @Override  // dji.dbox.upgrade.collectpacks.UpAbstractCollector
    public void cOy() {
    }

    private void cPf() {

        class dji.dbox.upgrade.collectpacks.UpWm335Collector.1 implements Callback {
            final UpWm335Collector iWe;

            dji.dbox.upgrade.collectpacks.UpWm335Collector.1(UpWm335Collector upWm335Collector0) {
            }

            @Override  // dji.dbox.upgrade.p4.utils.DJISdBigPackageScanHelper$Callback
            public void eI(List list0) {
            }
        }

    }
}

