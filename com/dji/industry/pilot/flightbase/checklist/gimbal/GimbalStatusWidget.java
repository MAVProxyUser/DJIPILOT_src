package com.dji.industry.pilot.flightbase.checklist.gimbal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.dji.industry.pilot.R.styleable;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout;
import dji.keysdk.DJIKey;

public class GimbalStatusWidget extends BaseCheckListItemLayout implements KeyView {
    private DJIKey cBS;
    private KeyPresenter drg;
    private Boolean dto;
    private DJIKey duI;
    private CameraIndex duJ;

    public GimbalStatusWidget(Context context0) {
    }

    public GimbalStatusWidget(Context context0, AttributeSet attributeSet0) {
    }

    public GimbalStatusWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
        if(attributeSet0 == null) {
            return;
        }
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.GimbalStatusWidget);
        switch(typedArray0.getInt(0, 0)) {
            case 0: {
                this.duJ = CameraIndex.CAMERA_1;
                typedArray0.recycle();
                return;
            }
            case 1: {
                this.duJ = CameraIndex.CAMERA_2;
                typedArray0.recycle();
                return;
            }
            case 2: {
                this.duJ = CameraIndex.CAMERA_3;
                typedArray0.recycle();
                return;
            }
            default: {
                typedArray0.recycle();
                return;
            }
        }
    }

    private void amQ() {
    }

    private void asD() {
    }

    private void asK() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.asD();
        this.asK();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

