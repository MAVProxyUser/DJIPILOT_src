package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.GimbalControlEvent;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.hwangjr.rxbus.RxBus;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import io.reactivex.disposables.Disposable;

public class RequestGimbalControlButton extends AppCompatImageButton implements View.OnClickListener, KeyView {
    private static final String TAG;
    private Disposable csu;
    private final KeyPresenter drg;
    private final DJIKey duy;
    private Presenter eWD;
    private boolean fcP;
    private boolean fep;
    private final DJIKey fet;

    public RequestGimbalControlButton(Context context0) {
    }

    public RequestGimbalControlButton(Context context0, AttributeSet attributeSet0) {
    }

    public RequestGimbalControlButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwww(boolean z, boolean z1) {
    }

    public static void lambda$U1MCg-mBcywXZGT-OIy_IXXnNl0(RequestGimbalControlButton requestGimbalControlButton0, Boolean boolean0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fet);
        this.drg.onStart();
        RxBus.aWN().register(this);
        Presenter liveVideoContract$Presenter0 = this.eWD;
        if(liveVideoContract$Presenter0 != null) {
            this.csu = liveVideoContract$Presenter0.bek().subscribe(new -..Lambda.RequestGimbalControlButton.U1MCg-mBcywXZGT-OIy_IXXnNl0(this));
        }
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(view0 == this) {
            Presenter liveVideoContract$Presenter0 = this.eWD;
            if(liveVideoContract$Presenter0 == null) {
                DJILog.d("RequestGimbalControlButton", "listen to gimbal mode error, mPresenter is null.", new Object[0]);
                return;
            }
            liveVideoContract$Presenter0.hO(this.fep).subscribe();
        }
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.drg.onStop();
        RxBus.aWN().unregister(this);
        if(this.csu != null && !this.csu.isDisposed()) {
            this.csu.dispose();
        }
    }

    public void onEventGimbalControlChange(GimbalControlEvent gimbalControlEvent0) {
    }

    public void setForceInvisible(boolean z) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

