package dji.internal.assets;

import android.content.Context;
import dji.log.DJILog;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.sdk.sdkmanager.DJISDKManager;

public class DJIAssetManager {
    static class LazyHolder {
        private static final DJIAssetManager joR;

        static {
            LazyHolder.joR = new DJIAssetManager(null);
        }

        static DJIAssetManager cXC() {
        }
    }

    private static final String TAG;
    private Context context;
    private AssetsInstallerListener joM;
    private AssetsInstaller joP;

    private DJIAssetManager() {
    }

    DJIAssetManager(dji.internal.assets.DJIAssetManager.1 dJIAssetManager$10) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAssetManager dJIAssetManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAssetManager dJIAssetManager0) {
    }

    public static boolean cG(Context context0) {
    }

    private void cXA() {
    }

    private void cXB() {
    }

    private void cXz() {
        if(this.context == null) {
            return;
        }
        String s = DJISDKManager.getInstance().getSDKVersion();
        DjiSharedPreferencesManager.Wwwwwwww(this.context, "key_assets_installed_version", s);
    }

    public void destroy() {
    }

    public static DJIAssetManager getInstance() {
    }

    public void init(Context context0) {
    }

    class dji.internal.assets.DJIAssetManager.1 implements AssetsInstallerListener {
        final DJIAssetManager joQ;

        dji.internal.assets.DJIAssetManager.1(DJIAssetManager dJIAssetManager0) {
        }

        @Override  // dji.internal.assets.AssetsInstaller$AssetsInstallerListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Exception exception0) {
            DJILog.e("DJIAssetManager", "assets installation error:" + s + " exception:" + (exception0 == null ? null : exception0.getMessage()), new Object[0]);
        }

        @Override  // dji.internal.assets.AssetsInstaller$AssetsInstallerListener
        public void onProgress(int v) {
        }

        @Override  // dji.internal.assets.AssetsInstaller$AssetsInstallerListener
        public void onStart() {
        }

        @Override  // dji.internal.assets.AssetsInstaller$AssetsInstallerListener
        public void onSuccess() {
        }
    }

}

