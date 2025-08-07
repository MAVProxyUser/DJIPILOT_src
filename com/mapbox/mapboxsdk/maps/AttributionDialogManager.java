package com.mapbox.mapboxsdk.maps;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Toast;
import com.mapbox.mapboxsdk.MapStrictMode;
import com.mapbox.mapboxsdk.Mapbox;
import com.mapbox.mapboxsdk.R.string;
import com.mapbox.mapboxsdk.attribution.Attribution;
import java.lang.ref.WeakReference;
import java.util.Set;

public class AttributionDialogManager implements DialogInterface.OnClickListener, View.OnClickListener {
    static class AttributionBuilder {
        private final WeakReference bOJ;
        private final MapboxMap gZy;

        AttributionBuilder(MapboxMap mapboxMap0, Context context0) {
        }

        static Set Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributionBuilder attributionDialogManager$AttributionBuilder0) {
        }

        private Set ctw() {
        }
    }

    private final Context context;
    private final MapboxMap gZy;
    private static final String igE;
    private static final String igF;
    private static final String igG;
    private static final String igH;
    private Set igI;
    private AlertDialog igJ;

    public AttributionDialogManager(Context context0, MapboxMap mapboxMap0) {
    }

    private boolean Bv(int v) {
    }

    private void Bw(int v) {
        String s = ((Attribution[])this.igI.toArray(new Attribution[this.igI.size()]))[v].getUrl();
        if((s.contains("https://www.mapbox.com/map-feedback")) || (s.contains("https://apps.mapbox.com/feedback"))) {
            s = this.qk(Mapbox.getAccessToken());
        }
        this.ql(s);
    }

    protected void Wwwwwwww(String[] arr_s) {
    }

    private String[] ctv() {
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        Context context0 = view0.getContext();
        this.igI = AttributionBuilder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new AttributionBuilder(this.gZy, context0));
        if(!((this.context instanceof Activity) ? ((Activity)this.context).isFinishing() : false)) {
            this.Wwwwwwww(this.ctv());
        }
    }

    public void onStop() {
    }

    String qk(String s) {
    }

    private void ql(String s) {
        try {
            Intent intent0 = new Intent("android.intent.action.VIEW");
            intent0.setData(Uri.parse(s));
            this.context.startActivity(intent0);
        }
        catch(ActivityNotFoundException activityNotFoundException0) {
            Toast.makeText(this.context, string.mapbox_attributionErrorNoBrowser, 1).show();
            MapStrictMode.ac(activityNotFoundException0);
        }
    }
}

