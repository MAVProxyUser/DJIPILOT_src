package com.dji.industry.pilot.flightbase.setting.flyc.items;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class DynamicHomeWidget extends LinearLayout implements OnCheckedChangedListener, KeyView {
    private DJIKey dLx;
    private DJIKey dUr;
    private KeyPresenter drg;
    private CompositeDisposable mCompositeDisposable;
    SwitcherCell mSwitcherCell;

    public DynamicHomeWidget(Context context0) {
        this(context0, null);
    }

    public DynamicHomeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public DynamicHomeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void IN() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            this.mSwitcherCell.setOnCheckedChangedListener(null);
            this.mSwitcherCell.setChecked(((boolean)(((int)z) ^ 1)));
            this.mSwitcherCell.setOnCheckedChangedListener(this);
        }
    }

    private void asD() {
    }

    private void atd() {
    }

    private void er(boolean z) {
    }

    private void initialize(Context context0) {
    }

    public static void lambda$tyX2E2phpXsjlJOVnvA2IxZ18ns(DynamicHomeWidget dynamicHomeWidget0, boolean z, Boolean boolean0) {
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

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dLx)) {
            this.atd();
        }
    }
}

