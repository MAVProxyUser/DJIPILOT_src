package dji.assets.utils;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

public class K_AssetInstaller {
    public interface K_AssetsInstallerListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, Exception arg2);

        void cNs();

        void cNt();
    }

    private K_AssetsInstallerListener iTo;

    public void Wwwwwwwwwwwwwww(Context context0, String s, String s1) throws IOException {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, String s2) {
        String s3 = (s1 + K_FileUtil.cr(s)).replace(s2, "").replace("//", "/");
        File file0 = new File(s3);
        try {
            K_FileUtil.Illlllllllllllllllllll(file0);
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("copyToStorageFromAsset create dir", iOException0);
        }
        AssetManager assetManager0 = context0.getAssets();
        int v = 0;
        String[] arr_s = new String[0];
        try {
            arr_s = assetManager0.list(s);
        }
        catch(IOException iOException1) {
            iOException1.printStackTrace();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("copyToStorageFromAsset list assetDir", iOException1);
        }
        while(v < arr_s.length) {
            if(!TextUtils.isEmpty(arr_s[v])) {
                String s4 = K_FileUtil.cq(s) + arr_s[v];
                try {
                    String[] arr_s1 = assetManager0.list(s4);
                }
                catch(IOException iOException2) {
                    iOException2.printStackTrace();
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("copyToStorageFromAsset, list absAssetFilePath", iOException2);
                    goto label_39;
                }
                if(arr_s1.length == 0) {
                    String s5 = K_FileUtil.cq(s3) + arr_s[v];
                    try {
                        this.Wwwwwwwwwwwwwww(context0, s4, s5);
                    }
                    catch(IOException iOException3) {
                        iOException3.printStackTrace();
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("copyToStorageFromAsset, file:" + s5, iOException3);
                    }
                }
                else {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, s4, s1, s2);
                }
            }
        label_39:
            ++v;
        }
        return s3;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Exception exception0) {
        K_AssetsInstallerListener k_AssetInstaller$K_AssetsInstallerListener0 = this.iTo;
        if(k_AssetInstaller$K_AssetsInstallerListener0 != null) {
            k_AssetInstaller$K_AssetsInstallerListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, exception0);
        }
    }

    static K_AssetsInstallerListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(K_AssetInstaller k_AssetInstaller0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(K_AssetsInstallerListener k_AssetInstaller$K_AssetsInstallerListener0) {
    }

    public void cw(Context context0) {
        String[] arr_s;
        AssetManager assetManager0 = context0.getAssets();
        try {
            arr_s = assetManager0.list("expansion");
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("list assets:expansion", iOException0);
            arr_s = null;
        }
        new Thread(new Runnable(arr_s, context0) {
            final String[] iTp;
            final K_AssetInstaller iTq;
            final Context val$context;

            @Override
            public void run() {
            }
        }).start();
    }
}

