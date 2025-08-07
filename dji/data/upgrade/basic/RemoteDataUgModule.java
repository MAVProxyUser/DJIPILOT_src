package dji.data.upgrade.basic;

import android.content.Context;
import android.os.AsyncTask;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import dji.data.upgrade.logic.DJIDataUpgradeService;
import dji.data.upgrade.logic.ForceDataUpgradeManager;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.io.File;

public class RemoteDataUgModule extends DataUpgradeModule {
    private String TAG;
    private ForceDataUpgradeManager iTL;
    private String iTM;
    private String iTN;
    private String iTO;
    private TypeDataUpgrade iTu;

    public RemoteDataUgModule(Context context0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteDataUgModule remoteDataUgModule0) {
    }

    static ForceDataUpgradeManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteDataUgModule remoteDataUgModule0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteDataUgModule remoteDataUgModule0, String s) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteDataUgModule remoteDataUgModule0, String s) {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadProcessListener dataUpgradeModule$DownloadProcessListener0) {

        class dji.data.upgrade.basic.RemoteDataUgModule.2 extends AjaxCallBack {
            final RemoteDataUgModule iTQ;
            final DownloadProcessListener iTw;

            dji.data.upgrade.basic.RemoteDataUgModule.2(DownloadProcessListener dataUpgradeModule$DownloadProcessListener0) {
                RemoteDataUgModule.this = remoteDataUgModule0;
                this.iTw = dataUpgradeModule$DownloadProcessListener0;
                super();
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
                DJIUpConstants.Uuuuuuu(RemoteDataUgModule.this.TAG, "download rModel " + s);
                RemoteDataUgModule.this.iTC.cRS();
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            public void onSuccess(File file0) {
                DJIUpConstants.Uuuuuuu(RemoteDataUgModule.this.TAG, "download remote polygon db onSuccess!!!");
                new AsyncTask(file0) {
                    final dji.data.upgrade.basic.RemoteDataUgModule.2 iTR;
                    final File val$file;

                    protected String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void[] arr_void) {
                    }

                    @Override  // android.os.AsyncTask
                    protected Object doInBackground(Object[] arr_object) {
                    }

                    @Override  // android.os.AsyncTask
                    protected void onPostExecute(Object object0) {
                        this.tc(((String)object0));
                    }

                    protected void tc(String s) {
                    }
                }.execute(new Void[0]);
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DJIDataUpgradeListener dJIDataUpgradeListener0) {
        return this.iTL.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, DJIDataUpgradeService.getInstance().bHO(), dJIDataUpgradeListener0);
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public void bHL() {

        class dji.data.upgrade.basic.RemoteDataUgModule.1 extends AjaxCallBack {
            final String iTP;
            final RemoteDataUgModule iTQ;

            dji.data.upgrade.basic.RemoteDataUgModule.1(RemoteDataUgModule remoteDataUgModule0, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
                if(this.iTQ.iTB != null) {
                    this.iTQ.iTB.reset();
                }
                DJIUpConstants.Uuuuuuu(this.iTQ.TAG, "get rModel " + s);
                this.iTQ.iTC.cRS();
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
        }

    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public boolean cNK() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModuleInterface
    public boolean cNM() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModule
    public TypeDataUpgrade cNN() {
        return this.iTu;
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModule
    public void cNS() {
    }

    private void cNU() {
    }

    @Override  // dji.data.upgrade.basic.DataUpgradeModule
    public void onSuccess() {
    }
}

