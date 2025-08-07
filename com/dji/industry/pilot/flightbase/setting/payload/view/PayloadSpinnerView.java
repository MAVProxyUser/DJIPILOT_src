package com.dji.industry.pilot.flightbase.setting.payload.view;

import android.content.Context;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.model.PayloadWidgetModel;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import dji.common.payload.PayloadWidget.PayloadWidgetType;
import dji.keysdk.DJIKey;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class PayloadSpinnerView extends SpinnerCell implements OnItemSelectedListener, KeyView {
    private static final String TAG;
    private PayloadDataRepository dLW;
    private CompositeDisposable dTP;
    private KeyPresenter drg;
    private PayloadWidgetModel eha;
    private DJIKey ehb;

    public PayloadSpinnerView(Context context0, PayloadWidgetModel payloadWidgetModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Boolean boolean0) throws Exception {
        LogUtil.d("PayLoadSpinnerView", "setValueForPayloadWidget result:" + boolean0);
        if(!boolean0.booleanValue()) {
            v = v1;
        }
        this.oW(v);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetModel payloadWidgetModel0) {
    }

    public static void lambda$PY_UCR26POZ6K555cG-lFnVBnr8(PayloadSpinnerView payloadSpinnerView0, int v, int v1, Boolean boolean0) {
        payloadSpinnerView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, boolean0);
    }

    public static void lambda$R1nyXsafdLoMXq3kfJTIBXw8lhI(PayloadSpinnerView payloadSpinnerView0, int v, Throwable throwable0) {
    }

    private void oW(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
        Disposable disposable0 = this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ehb, new Object[]{this.eha.getIndex(), PayloadWidgetType.find(this.eha.aak().getValue()), v1}).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.PayloadSpinnerView.PY_UCR26POZ6K555cG-lFnVBnr8(this, v1, v), new -..Lambda.PayloadSpinnerView.R1nyXsafdLoMXq3kfJTIBXw8lhI(this, v));
        this.dTP.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

