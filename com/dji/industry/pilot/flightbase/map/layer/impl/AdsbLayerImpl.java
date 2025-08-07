package com.dji.industry.pilot.flightbase.map.layer.impl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Bundle;
import android.util.SparseArray;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJIBitmapDescriptorFactory;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import dji.common.flightcontroller.adsb.AirSenseAirplaneState;
import dji.keysdk.DJIKey;
import dji.midware.data.manager.Dpad.DpadProductManager;
import io.reactivex.disposables.Disposable;
import java.util.Map;

public class AdsbLayerImpl extends BaseMapViewLayer {
    private AirSenseAirplaneState[] cKT;
    private DJIKey dHM;
    private DJIKey dHN;
    private double dHO;
    private double dHP;
    private boolean dHQ;
    private AirSenseAirplaneState[] dHR;
    private final Map dHS;
    private final Map dHT;
    private final SparseArray dHU;
    private Disposable dHV;
    private boolean dHW;
    private DJIKey dHi;
    private DJIKey dHj;
    private boolean duD;
    private Matrix mMatrix;

    private void Kkkkkkk(Long long0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    private void ayB() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer
    public void ayo() {
    }

    public static void lambda$IBc7Axrc9c50jWMWnnHkDx8NUNM(AdsbLayerImpl adsbLayerImpl0, Long long0) {
    }

    private DJIBitmapDescriptor ns(int v) {
        DJIBitmapDescriptor dJIBitmapDescriptor0 = (DJIBitmapDescriptor)this.dHU.get(v);
        if(dJIBitmapDescriptor0 == null) {
            Bitmap bitmap0 = BitmapFactory.decodeResource(Pandora.getContext().getResources(), v);
            if(DpadProductManager.getInstance().bGo()) {
                this.mMatrix.reset();
                this.mMatrix.setScale(0.75f, 0.75f);
                dJIBitmapDescriptor0 = DJIBitmapDescriptorFactory.Kkkkkkkkk(Bitmap.createBitmap(bitmap0, 0, 0, bitmap0.getWidth(), bitmap0.getHeight(), this.mMatrix, false));
            }
            else {
                dJIBitmapDescriptor0 = DJIBitmapDescriptorFactory.Kkkkkkkkk(bitmap0);
            }
            this.dHU.put(v, dJIBitmapDescriptor0);
        }
        return dJIBitmapDescriptor0;
    }

    public void onActionBarButtonChecked(Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.map.layer.impl.AdsbLayerImpl.1 {
        static final int[] dGu;

        static {
        }
    }

}

