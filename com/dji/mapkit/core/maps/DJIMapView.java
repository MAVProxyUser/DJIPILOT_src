package com.dji.mapkit.core.maps;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.dji.mapkit.core.Mapkit;
import com.dji.mapkit.core.MapkitOptions;
import com.dji.mapkit.core.R.string;
import com.dji.mapkit.core.providers.MapProvider;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

public class DJIMapView extends FrameLayout {
    public interface OnDJIMapReadyCallback {
        void onDJIMapReady(DJIMap arg1);
    }

    private DJIMapViewInternal gUs;
    private static final int gUt;
    private static final int gUu;
    private static final int gUv;

    public DJIMapView(Activity activity0, MapkitOptions mapkitOptions0) {
    }

    public DJIMapView(Context context0) {
    }

    public DJIMapView(Context context0, AttributeSet attributeSet0) {
    }

    public DJIMapView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, MapkitOptions mapkitOptions0) {
        List list0 = mapkitOptions0.bSg();
        int v = 0;
        while(v < list0.size()) {
            String s = Mapkit.yi(((Integer)list0.get(v)).intValue());
            try {
                this.gUs = ((MapProvider)Class.forName(s).getConstructor().newInstance()).dispatchMapViewRequest(activity0, mapkitOptions0);
            }
            catch(NoClassDefFoundError | ClassNotFoundException | InvocationTargetException | InstantiationException | NoSuchMethodException | IllegalAccessException illegalAccessException0) {
                illegalAccessException0.printStackTrace();
                goto label_21;
            }
            if(this.gUs != null) {
                break;
            }
        label_21:
            ++v;
        }
        DJIMapViewInternal dJIMapViewInternal0 = this.gUs;
        if(dJIMapViewInternal0 != null) {
            this.addView(((View)dJIMapViewInternal0));
            return;
        }
        this.gUs = new DJIEmptyMapView();
        Toast.makeText(this.getContext(), this.getContext().getString(string.provider_init_failed), 1).show();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDJIMapReadyCallback dJIMapView$OnDJIMapReadyCallback0) {
        this.gUs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMapView$OnDJIMapReadyCallback0);
    }

    public DJIMapViewInternal getInternalMapView() {
    }

    public void onCreate(Bundle bundle0) {
    }

    public void onDestroy() {
    }

    public void onLowMemory() {
        this.gUs.onLowMemory();
    }

    public void onPause() {
    }

    public void onResume() {
        this.gUs.onResume();
    }

    public void onSaveInstanceState(Bundle bundle0) {
    }

    public void onStart() {
    }

    public void onStop() {
    }
}

