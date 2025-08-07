package dji.assets.obbdownloader;

import android.app.Activity;
import android.content.Context;
import dji.assets.AssetInstallResult;
import dji.assets.obbdownloader.common.OriDestDirPair;
import dji.assets.obbdownloader.copy.ObbCopyHelper;
import dji.assets.obbdownloader.copy.ObbCopyListener;
import dji.assets.obbdownloader.download.ObbDownloadHelper;
import dji.assets.obbdownloader.download.ObbDownloadListener;
import dji.assets.obbdownloader.unzip.ObbUnzipHelper;
import dji.assets.obbdownloader.unzip.ObbUnzipListener;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ObbHelper extends Enum {
    public static final enum ObbHelper INSTANCE;
    private static final ObbHelper[] iSA;
    private Context mContext;
    private ObbCopyHelper mCopyHelper;
    private ObbDownloadHelper mDownloadHelper;
    private ObbInfo mObbInfo;
    private ObbUnzipHelper mUnzipHelper;
    OriDestDirPair[] pairs;

    static {
    }

    private ObbHelper(String s, int v) {
    }

    private ObbUnzipListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbHelperListener obbHelperListener0) {

        class dji.assets.obbdownloader.ObbHelper.3 implements ObbUnzipListener {
            final ObbHelperListener iSB;
            final ObbHelper iSC;

            dji.assets.obbdownloader.ObbHelper.3(ObbHelper obbHelper0, ObbHelperListener obbHelperListener0) {
            }

            @Override  // dji.assets.obbdownloader.unzip.ObbUnzipListener
            public void Fs(int v) {
            }

            @Override  // dji.assets.obbdownloader.unzip.ObbUnzipListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AssetInstallResult assetInstallResult0) {
            }

            @Override  // dji.assets.obbdownloader.unzip.ObbUnzipListener
            public void cNu() {
            }
        }

    }

    private ObbCopyListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbHelperListener obbHelperListener0) {

        class dji.assets.obbdownloader.ObbHelper.2 implements ObbCopyListener {
            final ObbHelperListener iSB;
            final ObbHelper iSC;

            dji.assets.obbdownloader.ObbHelper.2(ObbHelper obbHelper0, ObbHelperListener obbHelperListener0) {
            }

            @Override  // dji.assets.obbdownloader.copy.ObbCopyListener
            public void cNA() {
            }

            @Override  // dji.assets.obbdownloader.copy.ObbCopyListener
            public void cNz() {
            }
        }

    }

    private ObbDownloadListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbHelperListener obbHelperListener0) {

        class dji.assets.obbdownloader.ObbHelper.1 implements ObbDownloadListener {
            final ObbHelperListener iSB;
            final ObbHelper iSC;

            dji.assets.obbdownloader.ObbHelper.1(ObbHelper obbHelper0, ObbHelperListener obbHelperListener0) {
            }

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
                this.iSB.onSuccess();
            }

            @Override  // dji.assets.obbdownloader.download.ObbDownloadListener
            public void onDownloadStart() {
            }
        }

    }

    private ObbDownloadHelper cNw() {
    }

    private ObbCopyHelper cNx() {
    }

    private ObbUnzipHelper cNy() {
    }

    public void connect() {
        this.cNw().connect();
    }

    public void copyAllToFolder(String s, ObbHelperListener obbHelperListener0) {
    }

    public void copyMainobbToFolder(String s, ObbHelperListener obbHelperListener0) {
        this.cNx().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(obbHelperListener0));
    }

    public void copyPatchobbToFolder(String s, ObbHelperListener obbHelperListener0) {
    }

    public void disconnect() {
    }

    public void downloadExpansionFiles(Activity activity0, ObbHelperListener obbHelperListener0) {
    }

    public void downloadExpansionFiles(Activity activity0, ObbDownloadListener obbDownloadListener0) {
    }

    public boolean expansionFilesDelivered() {
    }

    public void init(Context context0, ObbInfo obbInfo0) {
    }

    public boolean isConnected() {
    }

    public void pauseDownload() {
    }

    public void resumeDownload() {
    }

    public void unInit() {
    }

    public void unzipMainobbToFolder(ObbUnzipListener obbUnzipListener0) {
    }

    public static ObbHelper valueOf(String s) {
    }

    public static ObbHelper[] values() {
    }
}

