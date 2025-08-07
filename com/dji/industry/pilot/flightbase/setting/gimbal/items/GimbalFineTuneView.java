package com.dji.industry.pilot.flightbase.setting.gimbal.items;

import android.content.Context;
import android.media.SoundPool;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.ActionCallback;
import dji.publics.DJIUI.DJILinearLayout;
import dji.publics.DJIUI.DJIStateImageView;
import dji.publics.DJIUI.DJITextView;
import java.util.List;
import java.util.Locale;

public class GimbalFineTuneView extends DJILinearLayout implements View.OnClickListener, KeyView {
    private float afV;
    private static final int dXf;
    private static final int dXg;
    private static final int dXh;
    private static final int dXi;
    private DJITextView dXj;
    private DJITextView dXk;
    private DJITextView dXl;
    private DJIStateImageView dXm;
    private DJITextView dXn;
    private DJIStateImageView dXo;
    private DJITextView dXp;
    private DJIKey dXq;
    private DJIKey dXr;
    private DJIKey dXs;
    private DJIKey dXt;
    private DJIKey dXu;
    private DJIKey dXv;
    private DJIKey dXw;
    private int dXx;
    private int dXy;
    private SoundPool dXz;
    private KeyPresenter dtQ;
    private CameraIndex duJ;

    public GimbalFineTuneView(Context context0) {
    }

    public GimbalFineTuneView(Context context0, AttributeSet attributeSet0) {
    }

    public GimbalFineTuneView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.dXm = null;
        this.dXn = null;
        this.dXo = null;
        this.dXx = 2;
        this.dXy = 0;
        this.duJ = CameraIndex.CAMERA_1;
        this.afV = 1.401298E-45f;
        this.dXz = null;
    }

    private void Wwww(int v, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, float f) {

        class com.dji.industry.pilot.flightbase.setting.gimbal.items.GimbalFineTuneView.1 implements ActionCallback {
            final GimbalFineTuneView dXA;

            com.dji.industry.pilot.flightbase.setting.gimbal.items.GimbalFineTuneView.1(GimbalFineTuneView gimbalFineTuneView0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    private void aEW() {
    }

    private void aFA() {
    }

    private void aFB() {
        if(KeyManager.getInstance() != null && this.dXv != null && KeyManager.getInstance().getValue(this.dXv) != null) {
            float f = -((float)(((Float)KeyManager.getInstance().getValue(this.dXv))));
            if(this.afV != f) {
                this.afV = f;
                DJITextView dJITextView0 = this.dXn;
                Locale locale0 = Locale.US;
                Object[] arr_object = new Object[1];
                int v = Float.compare(f, 0.0f);
                if(v == 0) {
                    f = 0.0f;
                }
                arr_object[0] = f;
                dJITextView0.setText(String.format(locale0, "%.1f", arr_object));
                if(v == 0) {
                    this.dXn.setEnabled(false);
                    return;
                }
                this.dXn.setEnabled(true);
            }
        }
    }

    private void aFC() {
        int v = this.dXx;
        if(v == 1) {
            this.aFA();
            return;
        }
        switch(v) {
            case 3: {
                this.aFB();
                return;
            }
            case 2: 
            case 4: {
                this.aFz();
                return;
            }
            default: {
                return;
            }
        }
    }

    private void aFu() {
    }

    private void aFv() {
    }

    private void aFw() {
    }

    private void aFx() {
    }

    private void aFy() {
    }

    private void aFz() {
        if(KeyManager.getInstance() != null && this.dXu != null && KeyManager.getInstance().getValue(this.dXu) != null) {
            float f = (float)(((Float)KeyManager.getInstance().getValue(this.dXu)));
            if(this.afV != f) {
                this.afV = f;
                DJITextView dJITextView0 = this.dXn;
                Locale locale0 = Locale.US;
                Object[] arr_object = new Object[1];
                int v = Float.compare(f, 0.0f);
                if(v == 0) {
                    f = 0.0f;
                }
                arr_object[0] = f;
                dJITextView0.setText(String.format(locale0, "%.1f", arr_object));
                if(v == 0) {
                    this.dXn.setEnabled(false);
                    return;
                }
                this.dXn.setEnabled(true);
            }
        }
    }

    private void asD() {
    }

    @Override  // dji.publics.DJIUI.DJILinearLayout
    public void go() {
    }

    @Override  // dji.publics.DJIUI.DJILinearLayout
    public void hide() {
    }

    public void init() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    private void ow(int v) {
    }

    private void ox(int v) {
    }

    public void setKeyIndex(CameraIndex cameraIndex0) {
    }

    public void setSupportFineTune(List list0, int v) {
    }

    @Override  // dji.publics.DJIUI.DJILinearLayout
    public void show() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

