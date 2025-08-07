package com.dji.mapkit.mapbox.offlinemap.dialog;

import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import com.dji.mapkit.core.offlinemaps.OfflineMapDialog;
import com.dji.mapkit.core.utils.NetworkUtils;
import com.dji.mapkit.mapbox.offlinemap.R.string;
import com.dji.mapkit.mapbox.offlinemap.callback.OnDownloadTaskCallback;

public class OfflineDownloadUtils {
    private static final int heB;
    private static OnDownloadTaskCallback heC;

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, OnDownloadTaskCallback onDownloadTaskCallback0) {
    }

    static void access$100(Context context0) {
    }

    static OnDownloadTaskCallback bYq() {
    }

    private static void bs(Context context0) {
        int v = NetworkUtils.QQOOOOOOOOO(context0);
        if(v == 2) {
            OfflineDownloadUtils.bt(context0);
            return;
        }
        if(v == 1) {
            OfflineDownloadUtils.heC.bYd();
        }
    }

    private static void bt(Context context0) {
        OfflineMapDialog offlineMapDialog0 = new OfflineMapDialog(context0);
        offlineMapDialog0.lT(true);
        offlineMapDialog0.lU(true);
        offlineMapDialog0.setTitle(string.offline_map_network_type_in_mobile);
        offlineMapDialog0.setContent(string.offline_map_network_type_in_mobile_hint);
        offlineMapDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(new View.OnClickListener() {
            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                OfflineDownloadUtils.bYq().bYd();
            }
        });
        offlineMapDialog0.show();
    }

    private static void bu(Context context0) {

        final class com.dji.mapkit.mapbox.offlinemap.dialog.OfflineDownloadUtils.2 implements View.OnClickListener {
            final Context val$context;

            com.dji.mapkit.mapbox.offlinemap.dialog.OfflineDownloadUtils.2(Context context0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    private static void bv(Context context0) {
    }
}

