package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
import com.dji.industry.pandora.uikit.dialog.AlertDialog.Builder.ColorStyle;
import com.dji.industry.pandora.uikit.dialog.AlertDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.AlertDialog.DialogAction;
import com.dji.industry.pandora.uikit.dialog.AlertDialog;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.FlightMode;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import io.reactivex.disposables.CompositeDisposable;

public class APASButton extends AppCompatImageButton implements View.OnClickListener, KeyView {
    private static final String TAG;
    private DJIKey dTY;
    private Model dqS;
    private KeyPresenter drg;
    private boolean dwL;
    private DJIKey eSJ;
    private DJIKey eSO;
    private FlightMode eTH;
    private DJIKey fcm;
    private DJIKey fcn;
    private DJIKey fco;
    private DJIKey fcp;
    private DJIKey fcq;
    private DJIKey fcr;
    private boolean fcs;
    private boolean fct;
    private boolean fcu;
    private boolean fcv;
    private boolean fcw;
    private RcModeChannel fcx;
    private static boolean fcy;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    public APASButton(Context context0) {
    }

    public APASButton(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public APASButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwww(boolean z, boolean z1) {
        if(z) {
            if(z1) {
                this.setImageResource(0x7F0800E7);  // drawable:apas_active
                return;
            }
            this.setImageResource(0x7F0800E8);  // drawable:apas_disabled
            return;
        }
        this.setImageResource(0x7F0800E6);  // drawable:apas
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
    }

    private void bgA() {
    }

    private boolean bgz() {
    }

    public static void lambda$H7-5ms_w33ilZLMzD9k1pSlpx9w(APASButton aPASButton0, AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(!APASButton.fcy && !this.fcs) {
            Builder alertDialog$Builder0 = new Builder(this.getContext());
            alertDialog$Builder0.fD(0x7F1100D9).fG(0x7F1100D5).fJ(0x7F1100D4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStyle.PRIMARY).fM(0x7F1100D3).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.APASButton.H7-5ms_w33ilZLMzD9k1pSlpx9w(this));  // string:apas_title "Safety Warnings"
            alertDialog$Builder0.QA().show();
            return;
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fcm, Boolean.valueOf(((boolean)(this.fcs ^ 1)))).subscribe());
        this.Wwwwwwwwwww(((boolean)(this.fcs ^ 1)), this.fct);
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

