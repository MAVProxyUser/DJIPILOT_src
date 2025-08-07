package dji.data.upgrade.basic;

import android.content.Context;
import dji.data.upgrade.models.DJIUpDataModel;
import dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor.UpAsyncObject;
import dji.thirdparty.afinal.http.HttpHandler;

public abstract class DataUpgradeModule implements DataUpgradeModuleInterface {
    public interface DownloadProcessListener {
        void tooSimple(long arg1);

        void tooYoung(long arg1);
    }

    protected long iTA;
    protected DJIUpDataModel iTB;
    protected final UpAsyncObject iTC;
    protected DJIDataUpgradeServerAdapter iTD;
    protected Context mContext;
    protected HttpHandler mDownloadHandler;
    protected boolean mHaveReceivedData;

    public DataUpgradeModule(Context context0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadProcessListener arg1);

    public abstract TypeDataUpgrade cNN();

    public DJIUpDataModel cNO() {
    }

    public long cNP() {
    }

    public UpAsyncObject cNQ() {
        return this.iTC;
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public void cNR() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public void cNS() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public void onSuccess() {
    }
}

