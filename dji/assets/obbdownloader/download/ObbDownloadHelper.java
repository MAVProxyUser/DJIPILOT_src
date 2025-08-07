package dji.assets.obbdownloader.download;

import android.app.Activity;
import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Messenger;
import android.util.Log;
import com.google.android.vending.expansion.downloader.DownloadProgressInfo;
import com.google.android.vending.expansion.downloader.DownloaderClientMarshaller;
import com.google.android.vending.expansion.downloader.Helpers;
import com.google.android.vending.expansion.downloader.IDownloaderClient;
import com.google.android.vending.expansion.downloader.IDownloaderService;
import com.google.android.vending.expansion.downloader.IStub;
import dji.assets.obbdownloader.ObbInfo;
import dji.assets.obbdownloader.common.XAPKFile;

public class ObbDownloadHelper implements IDownloaderClient {
    class MyProgressDialog extends ProgressDialog {
        private boolean iSU;
        private boolean iSV;
        private String iSW;
        private String iSX;
        private String iSY;
        private String iSZ;
        private String iTa;
        private String iTb;
        private String iTc;
        private String iTd;
        final ObbDownloadHelper iTe;

        public MyProgressDialog(ObbDownloadHelper obbDownloadHelper0, Context context0) {

            class dji.assets.obbdownloader.download.ObbDownloadHelper.MyProgressDialog.1 implements DialogInterface.OnClickListener {
                final ObbDownloadHelper iTf;
                final MyProgressDialog iTg;

                dji.assets.obbdownloader.download.ObbDownloadHelper.MyProgressDialog.1(MyProgressDialog obbDownloadHelper$MyProgressDialog0, ObbDownloadHelper obbDownloadHelper0) {
                }

                @Override  // android.content.DialogInterface$OnClickListener
                public void onClick(DialogInterface dialogInterface0, int v) {
                }
            }


            class dji.assets.obbdownloader.download.ObbDownloadHelper.MyProgressDialog.2 implements DialogInterface.OnClickListener {
                final ObbDownloadHelper iTf;
                final MyProgressDialog iTg;

                dji.assets.obbdownloader.download.ObbDownloadHelper.MyProgressDialog.2(ObbDownloadHelper obbDownloadHelper0) {
                    MyProgressDialog.this = obbDownloadHelper$MyProgressDialog0;
                    this.iTf = obbDownloadHelper0;
                    super();
                }

                @Override  // android.content.DialogInterface$OnClickListener
                public void onClick(DialogInterface dialogInterface0, int v) {
                }
            }

        }

        public void Ht() {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MyProgressDialog obbDownloadHelper$MyProgressDialog0) {
            obbDownloadHelper$MyProgressDialog0.cNF();
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MyProgressDialog obbDownloadHelper$MyProgressDialog0) {
            return obbDownloadHelper$MyProgressDialog0.iTb;
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MyProgressDialog obbDownloadHelper$MyProgressDialog0) {
            return obbDownloadHelper$MyProgressDialog0.iSY;
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MyProgressDialog obbDownloadHelper$MyProgressDialog0) {
            return obbDownloadHelper$MyProgressDialog0.iTc;
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MyProgressDialog obbDownloadHelper$MyProgressDialog0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MyProgressDialog obbDownloadHelper$MyProgressDialog0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MyProgressDialog obbDownloadHelper$MyProgressDialog0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MyProgressDialog obbDownloadHelper$MyProgressDialog0, boolean z) {
            obbDownloadHelper$MyProgressDialog0.iSU = z;
            return z;
        }

        private void cNF() {
        }

        public void cNG() {
        }

        @Override  // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
        }

        public void failed() {
        }
    }

    private XAPKFile[] iSM;
    private ObbDownloadListener iSQ;
    private IStub iSR;
    private IDownloaderService iSS;
    private boolean iST;
    private Context mContext;
    private boolean mIsConnected;

    public ObbDownloadHelper(Context context0, ObbInfo obbInfo0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbDownloadHelper obbDownloadHelper0) {
    }

    static IDownloaderService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbDownloadHelper obbDownloadHelper0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbDownloadHelper obbDownloadHelper0) {
    }

    private void cND() {
    }

    private void cNE() {
    }

    public void connect() {
        if(this.iSR != null && !this.iST && !this.mIsConnected) {
            Log.i("APKExpansionDownloader", "Connect to download service.");
            this.iSR.connect(this.mContext);
            this.mIsConnected = true;
        }
    }

    public void disconnect() {
        if(this.iSR != null && !this.iST && (this.mIsConnected)) {
            Log.i("APKExpansionDownloader", "Disconnect from download service.");
            this.iSR.disconnect(this.mContext);
            this.mIsConnected = false;
        }
    }

    public void downloadExpansionFiles(Activity activity0, ObbDownloadListener obbDownloadListener0) {
        try {
            this.iSQ = obbDownloadListener0;
            this.iST = false;
            Intent intent0 = new Intent(activity0, activity0.getClass());
            intent0.setFlags(0x14000000);
            int v = DownloaderClientMarshaller.startDownloadServiceIfRequired(activity0, PendingIntent.getActivity(activity0, 0, intent0, 0x8000000), ObbDownloadService.class);
            if(v != 0) {
                Log.i("APKExpansionDownloader", "Try to download obb files");
                this.iSR = DownloaderClientMarshaller.CreateStub(this, ObbDownloadService.class);
                obbDownloadListener0.onDownloadStart();
                return;
            }
            Log.i("APKExpansionDownloader", "No need to download obb files");
            this.cND();
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            packageManager$NameNotFoundException0.printStackTrace();
            this.cNE();
        }
    }

    public boolean expansionFilesDelivered() {
        XAPKFile[] arr_xAPKFile = this.iSM;
        for(int v = 0; v < arr_xAPKFile.length; ++v) {
            XAPKFile xAPKFile0 = arr_xAPKFile[v];
            String s = Helpers.getExpansionAPKFileName(this.mContext, xAPKFile0.iSH, xAPKFile0.iSI);
            if(!Helpers.doesFileExist(this.mContext, s, xAPKFile0.iSJ, false)) {
                if(xAPKFile0.iSH) {
                    Log.i("APKExpansionDownloader", "Expansion files are not delivered: main obb does not exist");
                    return false;
                }
                Log.i("APKExpansionDownloader", "Expansion files are not delivered: patch obb does not exist");
                return false;
            }
        }
        Log.i("APKExpansionDownloader", "Expansion files are already delivered");
        return true;
    }

    public boolean isConnected() {
    }

    @Override  // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onDownloadProgress(DownloadProgressInfo downloadProgressInfo0) {
    }

    @Override  // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onDownloadStateChanged(int v) {
    }

    @Override  // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onServiceConnected(Messenger messenger0) {
    }

    public void pause() {
        this.iSS.requestPauseDownload();
    }

    public void resume() {
    }
}

