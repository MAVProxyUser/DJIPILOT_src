package com.dji.industry.pilot.flightbase.setting.flyc.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class DeviceLockedWidget extends SwitcherCell implements OnCheckedChangedListener, KeyView {
    private DJIKey dUp;
    private boolean dUq;
    private KeyPresenter dtQ;
    private CompositeDisposable mCompositeDisposable;

    public DeviceLockedWidget(Context context0) {
    }

    public DeviceLockedWidget(Context context0, AttributeSet attributeSet0) {
    }

    private void Ss(Boolean boolean0) throws Exception {
    }

    private void initialize() {
    }

    public static void lambda$IC7GksQcBwrz429xhmXa5DQjhl8(DeviceLockedWidget deviceLockedWidget0, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.isInEditMode()) {
            return;
        }
        this.dtQ.onStart();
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

