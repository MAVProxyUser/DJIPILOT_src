package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.zhy.autolayout.AutoRelativeLayout;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class RtkEnabledWidget extends AutoRelativeLayout implements OnCheckedChangedListener, KeyView {
    private static final String TAG;
    private KeyPresenter drg;
    private DJIKey dwi;
    private boolean etq;
    private DJIKey etx;
    private DJIKey euG;
    private DJIKey euH;
    private boolean euI;
    private HomePointDataSourceType euJ;
    CompositeDisposable mCompositeDisposable;
    SwitcherCell mRTKEnabledSwitchCell;

    static {
    }

    public RtkEnabledWidget(Context context0) {
    }

    public RtkEnabledWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RtkEnabledWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RtkEnabledWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void init(Context context0) {
    }

    public static void lambda$Fn7ulBFC6pkmf-AlNB5h0SsIs5o(RtkEnabledWidget rtkEnabledWidget0, boolean z, Boolean boolean0) {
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

    private void setRtkSwitch(boolean z) {
        this.mRTKEnabledSwitchCell.setOnCheckedChangedListener(null);
        this.mRTKEnabledSwitchCell.setChecked(z);
        this.mRTKEnabledSwitchCell.setOnCheckedChangedListener(this);
        SharedPreferencesUtil.putBoolean("pref_key_user_rtk_enable", z, false);
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

