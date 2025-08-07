package com.dji.industry.pilot.flightbase.setting.payload.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.model.PayloadWidgetModel;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class PayloadButtonView extends DividerLinearLayout implements View.OnTouchListener, KeyView {
    private static final String TAG;
    private PayloadDataRepository dLW;
    private CompositeDisposable dTP;
    private KeyPresenter drg;
    private PayloadWidgetModel eha;
    private DJIKey ehb;

    public PayloadButtonView(Context context0, PayloadWidgetModel payloadWidgetModel0) {
        super(context0);
        this.eha = payloadWidgetModel0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadWidgetModel0);
    }

    private static void IIlll(Throwable throwable0) throws Exception {
        LogUtil.e("PayLoadButtonView", "setValueForPayloadWidget error:" + throwable0.getMessage());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetModel payloadWidgetModel0) {
    }

    private static void Xxxxx(Boolean boolean0) throws Exception {
    }

    public static void lambda$5hfsnLQBPb3VhQHmZodiT8PFuDI(Boolean boolean0) {
    }

    public static void lambda$WCphcek54Llwjyy0sxkbMLZtl78(Throwable throwable0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        this.drg.onStop();
        if(this.dTP != null && !this.dTP.isDisposed()) {
            this.dTP.dispose();
        }
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }

    private void setPayLoadValue(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

