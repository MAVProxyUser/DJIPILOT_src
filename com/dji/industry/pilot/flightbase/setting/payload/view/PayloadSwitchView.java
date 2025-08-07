package com.dji.industry.pilot.flightbase.setting.payload.view;

import android.content.Context;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.model.PayloadWidgetModel;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class PayloadSwitchView extends SwitcherCell implements OnCheckedChangedListener, KeyView {
    private static final String TAG;
    private PayloadDataRepository dLW;
    private CompositeDisposable dTP;
    private KeyPresenter drg;
    private PayloadWidgetModel eha;
    private DJIKey ehb;

    public PayloadSwitchView(Context context0, PayloadWidgetModel payloadWidgetModel0) {
        super(context0);
        this.eha = payloadWidgetModel0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadWidgetModel0);
    }

    private void Wwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetModel payloadWidgetModel0) {
    }

    private void asD() {
    }

    private void fo(boolean z) {
    }

    public static void lambda$0Kvz9JOtz8FJtFuoKaSJ6f83kbs(PayloadSwitchView payloadSwitchView0, boolean z, Boolean boolean0) {
    }

    public static void lambda$zFav5TB4BZcjGD_r7zAjbOpZH8E(PayloadSwitchView payloadSwitchView0, boolean z, Throwable throwable0) {
        payloadSwitchView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, throwable0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

