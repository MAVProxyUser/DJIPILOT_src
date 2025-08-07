package dji.data.upgrade.basic;

import android.content.Context;
import android.text.TextUtils;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import dji.data.upgrade.models.DJIUpDataModel;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.fscore.jni.db.JNIFSPreciseDbUpgradeHelper;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.io.File;

public class AppPolygonDataUgModule extends DataUpgradeModule {
    private String TAG;
    private TypeDataUpgrade iTu;

    public AppPolygonDataUgModule(Context context0) {
        super(context0);
        this.TAG = this.getClass().getSimpleName();
        this.iTu = TypeDataUpgrade.APP_POLYGON_LOCAL;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppPolygonDataUgModule appPolygonDataUgModule0) {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadProcessListener dataUpgradeModule$DownloadProcessListener0) {

        class dji.data.upgrade.basic.AppPolygonDataUgModule.2 extends AjaxCallBack {
            final DownloadProcessListener iTw;
            final AppPolygonDataUgModule iTy;

            dji.data.upgrade.basic.AppPolygonDataUgModule.2(AppPolygonDataUgModule appPolygonDataUgModule0, DownloadProcessListener dataUpgradeModule$DownloadProcessListener0) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            public void onSuccess(File file0) {
                DJIUpDataModel dJIUpDataModel0 = this.iTy.iTB;
                dJIUpDataModel0.savePath = file0.getAbsolutePath();
                this.iTy.iTB.isDownloaded = true;
                DJIUpConstants.Uuuuuuu(AppPolygonDataUgModule.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iTy), "download app polygon db onSuccess!!!");
                this.iTy.iTC.cRS();
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public void bHL() {
        this.iTC.cRR();
        String s = JNIFSPreciseDbUpgradeHelper.getInstance().getDbVersion();
        if(TextUtils.isEmpty(s)) {
            DJIUpConstants.Uuuuuuu(this.TAG, "app polygon database check version stop, database version not initialize");
            this.iTC.cRS();
            return;
        }
        this.iTD.getNewestAppDB(s, new AjaxCallBack(s) {
            final String iTx;
            final AppPolygonDataUgModule iTy;

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        });
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public boolean cNK() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public boolean cNM() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModule
    public TypeDataUpgrade cNN() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModule
    public DJIUpDataModel cNO() {
        return this.iTB;
    }
}

