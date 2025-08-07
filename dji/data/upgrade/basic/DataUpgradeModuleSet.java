package dji.data.upgrade.basic;

import android.content.Context;
import android.text.TextUtils;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener.DataFailReason;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import dji.data.upgrade.logic.DJIDataUpUploadManager;
import dji.data.upgrade.models.DJIUpDataModel;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor.UpAsyncObject;
import dji.midware.data.manager.P3.ServiceManager;
import java.util.ArrayList;
import java.util.List;

public class DataUpgradeModuleSet implements DataUpgradeModuleInterface {
    private String TAG;
    private List iTG;
    private long iTH;
    private DJIDataUpUploadManager iTI;
    private Context mContext;

    public DataUpgradeModuleSet(Context context0) {
        this.TAG = "DJIDataUpgradeService";
        this.iTG = new ArrayList();
        this.mContext = context0.getApplicationContext();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {
        if(!ServiceManager.getInstance().isRemoteOK()) {
            DJIUpConstants.Uuuuuuu(this.TAG, "start upload data remote not ok");
            dJIDataUpgradeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason.NotConnectUav);
            return;
        }
        DJIUpDataModel dJIUpDataModel0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeDataUpgrade.REMOTE);
        String s = dJIUpDataModel0 == null ? "" : dJIUpDataModel0.savePath;
        if(TextUtils.isEmpty(s)) {
            DJIUpConstants.Uuuuuuu(this.TAG, "start upload data rmodel null");
            dJIDataUpgradeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason.PathNotAvailable);
            return;
        }
        this.iTI = new DJIDataUpUploadManager(s, dJIDataUpgradeListener0);
        this.iTI.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIDataUpgradeListener0);
    }

    public DJIUpDataModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeDataUpgrade dataUpgradeModuleInterface$TypeDataUpgrade0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeDataUpgrade dataUpgradeModuleInterface$TypeDataUpgrade0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {

        class dji.data.upgrade.basic.DataUpgradeModuleSet.1 implements DownloadProcessListener {
            final DJIDataUpgradeListener iTJ;
            final DataUpgradeModuleSet iTK;

            dji.data.upgrade.basic.DataUpgradeModuleSet.1(DataUpgradeModuleSet dataUpgradeModuleSet0, DJIDataUpgradeListener dJIDataUpgradeListener0) {
            }

            @Override  // dji.data.upgrade.basic.DataUpgradeModule$DownloadProcessListener
            public void tooSimple(long v) {
            }

            @Override  // dji.data.upgrade.basic.DataUpgradeModule$DownloadProcessListener
            public void tooYoung(long v) {
            }
        }

    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradeModuleSet dataUpgradeModuleSet0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradeModuleSet dataUpgradeModuleSet0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradeModuleSet dataUpgradeModuleSet0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradeModule dataUpgradeModule0) {
        this.iTG.add(dataUpgradeModule0);
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public void bHL() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public boolean cNK() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public boolean cNM() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public void cNR() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public void cNS() {
        for(Object object0: this.iTG) {
            ((DataUpgradeModule)object0).cNS();
        }
    }

    public UpAsyncObject[] cNT() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.iTG) {
            arrayList0.add(((DataUpgradeModule)object0).cNQ());
        }
        return (UpAsyncObject[])arrayList0.toArray(new UpAsyncObject[arrayList0.size()]);
    }

    public void eG(List list0) {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public void onSuccess() {
        for(Object object0: this.iTG) {
            ((DataUpgradeModule)object0).onSuccess();
        }
    }
}

