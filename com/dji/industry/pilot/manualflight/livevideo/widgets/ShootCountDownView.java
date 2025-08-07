package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.keysdk.DJIKey;

public class ShootCountDownView extends AppCompatTextView implements KeyView {
    private KeyPresenter drg;
    private DJIKey dsT;
    private CameraIndex duJ;
    private DJIKey dvq;
    private CameraType dwG;
    private int dwT;
    private DJIKey ffX;
    private DJIKey ffY;
    private boolean ffZ;
    private boolean fga;
    private int fgb;

    public ShootCountDownView(Context context0) {
        super(context0);
        this.dwT = 0;
    }

    public ShootCountDownView(Context context0, AttributeSet attributeSet0) {
    }

    public ShootCountDownView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void bhm() {
        if(this.duJ != null && this.dwT != this.duJ.value()) {
            this.setVisibility(8);
            return;
        }
        if((this.ffZ) && (this.fga)) {
            this.setText((this.fgb <= 0 ? "" : String.valueOf(this.fgb)));
            if(this.getVisibility() != 0) {
                this.setVisibility(0);
                return;
            }
        }
        else if(this.getVisibility() != 8) {
            this.setVisibility(8);
        }
    }

    @Override  // android.widget.TextView
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    public void onMainCameraIndexChanged(CameraIndex cameraIndex0) {
    }

    public void onViewStateChanged(SimpleEvent simpleEvent0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dsT)) {
            if(!((Boolean)object0).booleanValue() && this.getVisibility() == 0) {
                this.setVisibility(8);
                return;
            }
        }
        else if((dJIKey0.equals(this.ffX)) || (dJIKey0.equals(this.ffY)) || (dJIKey0.equals(this.dvq))) {
            this.bhm();
        }
    }
}

