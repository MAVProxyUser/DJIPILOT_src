package com.dji.industry.pilot.flightbase.checklist.leds;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class LEDsHideModeWidget extends RelativeLayout implements OnCheckedChangedListener, KeyView {
    private KeyPresenter dtQ;
    private DJIKey duy;
    FlightControllerRepository dvE;
    private CompositeDisposable mCompositeDisposable;
    SwitcherCell mLEDsHideMode;

    public LEDsHideModeWidget(Context context0) {
        this(context0, null);
    }

    public LEDsHideModeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public LEDsHideModeWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.initView();
        this.Oooooooooo(this.getContext());
    }

    private void Illllllllllllllllllllll(Boolean boolean0) throws Exception {
    }

    private void Oooooooooo(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.dk(false);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            ToastBox.iT(0x7F1100F7);  // string:app_operator_fail "Failed to operate, please try again."
            this.dk(((boolean)(((int)z) ^ 1)));
        }
    }

    private void asD() {
    }

    private void dk(boolean z) {
    }

    private void dl(boolean z) {
    }

    private void initView() {
    }

    public static void lambda$_0DUBEZ75R-e2jmoPEYMkDwz0n0(LEDsHideModeWidget lEDsHideModeWidget0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$ogliBv6rVNkkgGtjgPsc8y9_MnA(LEDsHideModeWidget lEDsHideModeWidget0, Boolean boolean0) {
    }

    public static void lambda$uHKQ-KxzCLp4EYJC68YYaV0JIrY(LEDsHideModeWidget lEDsHideModeWidget0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$zvYIriYl6R1p8k7yKeqEUiUZKzs(LEDsHideModeWidget lEDsHideModeWidget0, boolean z, Boolean boolean0) {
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

