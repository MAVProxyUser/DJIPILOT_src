package dji.data.upgrade.basic;

import android.content.Context;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import dji.thirdparty.afinal.http.AjaxCallBack;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.Response;
import java.io.File;
import java.io.IOException;

public class AppCircleDataUgModule extends DataUpgradeModule {
    private static final String KEY_UG_APP_CIRCLE_DATA_SIZE;
    private String TAG;
    private TypeDataUpgrade iTu;

    public AppCircleDataUgModule(Context context0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppCircleDataUgModule appCircleDataUgModule0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppCircleDataUgModule appCircleDataUgModule0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppCircleDataUgModule appCircleDataUgModule0, File file0) {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadProcessListener dataUpgradeModule$DownloadProcessListener0) {

        class dji.data.upgrade.basic.AppCircleDataUgModule.2 extends AjaxCallBack {
            final AppCircleDataUgModule iTv;
            final DownloadProcessListener iTw;

            dji.data.upgrade.basic.AppCircleDataUgModule.2(AppCircleDataUgModule appCircleDataUgModule0, DownloadProcessListener dataUpgradeModule$DownloadProcessListener0) {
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
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
                this.onSuccess(((File)object0));
            }
        }

    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public void bHL() {

        class dji.data.upgrade.basic.AppCircleDataUgModule.1 implements Callback {
            final AppCircleDataUgModule iTv;
            final String val$version;

            dji.data.upgrade.basic.AppCircleDataUgModule.1(String s) {
                AppCircleDataUgModule.this = appCircleDataUgModule0;
                this.val$version = s;
                super();
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        }

    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public boolean cNK() {
    }

    private boolean cNL() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public boolean cNM() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModule
    public TypeDataUpgrade cNN() {
    }

    private void tb(String s) {
    }

    private boolean unzipNVerifyFile(File file0) {
    }
}

