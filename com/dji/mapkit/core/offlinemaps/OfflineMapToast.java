package com.dji.mapkit.core.offlinemaps;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class OfflineMapToast {
    public static void Kkkkk(Context context0, int v) {
    }

    public static void Kkkkkkkkkkk(Context context0, String s) {
        View view0 = LayoutInflater.from(context0).inflate(layout.offline_map_toast_view, null);
        ((TextView)view0.findViewById(id.offline_map_toast_content_text_view)).setText(s);
        Toast toast0 = new Toast(context0);
        toast0.setGravity(81, 0, context0.getResources().getDimensionPixelSize(dimen.offline_map_toast_y_offset));
        toast0.setDuration(1);
        toast0.setView(view0);
        toast0.show();
    }
}

