package dji.assets;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import dji.assets.obbdownloader.ObbHelper;
import dji.assets.obbdownloader.download.ObbDownloadListener;
import dji.assets.obbdownloader.unzip.ObbUnzipListener;
import dji.assets.utils.K_AssetInstaller.K_AssetsInstallerListener;

public class InstallActivity extends Activity implements View.OnClickListener {
    private ObbHelper iSj;
    private TextView iSk;
    private Button iSl;
    private ImageView iSm;
    boolean iSn;
    boolean iSo;
    boolean iSp;
    boolean iSq;
    boolean iSr;
    private InstallListener iSs;
    private ProgressBar mProgressBar;
    private TextView mStatusTv;

    private String Fl(int v) {
    }

    private void Fm(int v) {

        class dji.assets.InstallActivity.8 implements Runnable {
            final InstallActivity iSt;
            final String iSy;
            final int iSz;

            dji.assets.InstallActivity.8(String s, int v) {
                InstallActivity.this = installActivity0;
                this.iSy = s;
                this.iSz = v;
                super();
            }

            @Override
            public void run() {
                InstallActivity.this.cNq();
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity.this).setText(string.ds_retry);
                InstallActivity.Wwwwwwwwwwwwwwwwwwww(InstallActivity.this).setText(this.iSy);
                InstallActivity.Wwwwwwwwwwwwwwwwwww(InstallActivity.this).setImageResource(this.iSz);
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwww(InstallActivity.this);
            }
        }

    }

    private void Fn(int v) {
    }

    private void SX() {
    }

    static void Wwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static ProgressBar Wwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static TextView Wwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static Button Wwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
        installActivity0.cNp();
    }

    static InstallListener Wwwwwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
        installActivity0.cNi();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static ObbHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0, int v) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0, Exception exception0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AssetInstallResult assetInstallResult0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity installActivity0, int v) {
    }

    private void cNe() {
        this.iSj.downloadExpansionFiles(this, new ObbDownloadListener() {
            final InstallActivity iSt;

            @Override  // dji.assets.obbdownloader.download.ObbDownloadListener
            public void Fo(int v) {
            }

            @Override  // dji.assets.obbdownloader.download.ObbDownloadListener
            public void Fp(int v) {
            }

            @Override  // dji.assets.obbdownloader.download.ObbDownloadListener
            public void Fq(int v) {
            }

            @Override  // dji.assets.obbdownloader.download.ObbDownloadListener
            public void Fr(int v) {
            }

            @Override  // dji.assets.obbdownloader.download.ObbDownloadListener
            public void onDownloadComplete() {
                if(!this.iSt.iSo) {
                    this.iSt.iSo = true;
                    InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iSt, 100);
                    InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iSt).disconnect();
                    InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iSt);
                }
            }

            @Override  // dji.assets.obbdownloader.download.ObbDownloadListener
            public void onDownloadStart() {
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iSt);
            }
        });
    }

    private void cNf() {
        this.cNj();
        this.ct(this);
    }

    private String cNg() {
    }

    private void cNh() {

        class dji.assets.InstallActivity.3 implements Runnable {
            final InstallActivity iSt;

            dji.assets.InstallActivity.3(InstallActivity installActivity0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void cNi() {

        class dji.assets.InstallActivity.4 implements Runnable {
            final InstallActivity iSt;

            dji.assets.InstallActivity.4(InstallActivity installActivity0) {
            }

            @Override
            public void run() {
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwww(this.iSt).setText(string.ds_pause);
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwww(this.iSt);
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.iSt);
                String s = InstallActivity.Wwwwwwwwwwwwwwwwwwwwwww(this.iSt);
                this.iSt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, s);
            }
        }

    }

    private void cNj() {
        if(Looper.getMainLooper() == Looper.myLooper()) {
            this.SX();
            this.Fn(0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, this.Fl(0));
            this.cNp();
            return;
        }
        this.runOnUiThread(new Runnable() {
            final InstallActivity iSt;

            @Override
            public void run() {
            }
        });
    }

    private void cNk() {

        class dji.assets.InstallActivity.6 implements Runnable {
            final InstallActivity iSt;

            dji.assets.InstallActivity.6(InstallActivity installActivity0) {
            }

            @Override
            public void run() {
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwww(this.iSt).setText(string.ds_continue);
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwww(this.iSt);
            }
        }

    }

    private void cNl() {

        class dji.assets.InstallActivity.7 implements Runnable {
            final InstallActivity iSt;

            dji.assets.InstallActivity.7(InstallActivity installActivity0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void cNm() {

        class dji.assets.InstallActivity.10 implements Runnable {
            final InstallActivity iSt;

            dji.assets.InstallActivity.10(InstallActivity installActivity0) {
            }

            @Override
            public void run() {
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.iSt);
                InstallActivity.Wwwwwwwwwwwwwwwwww(this.iSt).setVisibility(4);
                InstallActivity.Wwwwwwwwwwwwwwwww(this.iSt).setIndeterminate(true);
                this.iSt.cNq();
                this.iSt.SX();
                this.iSt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AssetInstallResult.DOWNLOAD_INSTALLING, null);
            }
        }

    }

    private void cNn() {

        class dji.assets.InstallActivity.11 implements Runnable {
            final InstallActivity iSt;

            dji.assets.InstallActivity.11(InstallActivity installActivity0) {
            }

            @Override
            public void run() {
                this.iSt.cNq();
                this.iSt.SX();
                this.iSt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AssetInstallResult.DOWNLOAD_INSTALLED, null);
            }
        }

    }

    private void cNo() {
    }

    private void cNp() {
    }

    private void cNq() {
    }

    private void cNr() {
    }

    private static int cs(Context context0) {
    }

    private void ct(Context context0) {

        class dji.assets.InstallActivity.2 implements ObbUnzipListener {
            final InstallActivity iSt;
            final Context val$context;

            dji.assets.InstallActivity.2(InstallActivity installActivity0, Context context0) {
            }

            @Override  // dji.assets.obbdownloader.unzip.ObbUnzipListener
            public void Fs(int v) {

                class dji.assets.InstallActivity.2.1 implements Runnable {
                    final int iSw;
                    final dji.assets.InstallActivity.2 iSx;

                    dji.assets.InstallActivity.2.1(dji.assets.InstallActivity.2 installActivity$20, int v) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // dji.assets.obbdownloader.unzip.ObbUnzipListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AssetInstallResult assetInstallResult0) {
            }

            @Override  // dji.assets.obbdownloader.unzip.ObbUnzipListener
            public void cNu() {
                if(InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iSt) != null) {
                    InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iSt).cNv();
                }
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.iSt);
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iSt).unInit();
                this.iSt.iSp = true;
                Intent intent0 = new Intent("dji.pilot.asset.install.completed");
                this.iSt.sendBroadcast(intent0);
                this.val$context.getSharedPreferences("com.dji.industry.pilot", 0).edit().putInt("dji_assets_installed_VERSION", InstallActivity.cv(this.val$context)).commit();
                DynamicAssetsChecker.finish();
                this.iSt.finish();
            }
        }

    }

    private void cu(Context context0) {

        class dji.assets.InstallActivity.14 implements K_AssetsInstallerListener {
            final InstallActivity iSt;
            final Context val$context;

            dji.assets.InstallActivity.14(InstallActivity installActivity0, Context context0) {
            }

            @Override  // dji.assets.utils.K_AssetInstaller$K_AssetsInstallerListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Exception exception0) {
            }

            @Override  // dji.assets.utils.K_AssetInstaller$K_AssetsInstallerListener
            public void cNs() {
            }

            @Override  // dji.assets.utils.K_AssetInstaller$K_AssetsInstallerListener
            public void cNt() {
                if(InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iSt) != null) {
                    InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iSt).cNv();
                }
                this.iSt.cNn();
                this.val$context.getSharedPreferences("com.dji.industry.pilot", 0).edit().putInt("dji_assets_installed_VERSION", InstallActivity.cv(this.val$context)).commit();
                Intent intent0 = new Intent("dji.pilot.asset.install.completed");
                this.iSt.sendBroadcast(intent0);
                DynamicAssetsChecker.finish();
                this.iSt.finish();
            }
        }

    }

    static int cv(Context context0) {
    }

    private void exit() {
    }

    @Override  // android.app.Activity
    public void onBackPressed() {

        class dji.assets.InstallActivity.12 implements View.OnClickListener {
            final InstallActivity iSt;
            final Dialog iSu;

            dji.assets.InstallActivity.12(InstallActivity installActivity0, Dialog dialog0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class dji.assets.InstallActivity.13 implements View.OnClickListener {
            final InstallActivity iSt;
            final Dialog iSu;

            dji.assets.InstallActivity.13(Dialog dialog0) {
                InstallActivity.this = installActivity0;
                this.iSu = dialog0;
                super();
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    protected void onDestroy() {
    }

    @Override  // android.app.Activity
    protected void onPause() {
    }

    @Override  // android.app.Activity
    protected void onResume() {
    }

    @Override  // android.app.Activity
    protected void onStop() {
    }

    private void start(long v) {
    }

    private void ta(String s) {
        if(Looper.getMainLooper() == Looper.myLooper()) {
            this.cNq();
            this.iSl.setText(0x104000A);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AssetInstallResult.DOWNLOAD_SDCARD_FULL, null);
            this.cNo();
            return;
        }
        this.runOnUiThread(new Runnable() {
            final InstallActivity iSt;

            {
                InstallActivity.this = installActivity0;
                super();
            }

            @Override
            public void run() {
                InstallActivity.this.cNq();
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwwww(InstallActivity.this).setText(0x104000A);
                InstallActivity.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AssetInstallResult.DOWNLOAD_SDCARD_FULL, null);
                InstallActivity.Wwwwwwwwwwwwwwwwwwwwwwww(InstallActivity.this);
            }
        });
    }

    class dji.assets.InstallActivity.15 {
        static final int[] iSv;

        static {
        }
    }

}

