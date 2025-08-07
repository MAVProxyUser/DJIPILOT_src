package com.dji.industry.pilot.flightbase.setting.perception.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class SingleVisionSensorSwitcherCell extends SwitcherCell implements OnCheckedChangedListener, KeyView {
    private DJIKey dTY;
    private Model dqS;
    private KeyPresenter drg;
    private DJIKey eib;
    private CompositeDisposable mCompositeDisposable;
    private boolean oQ;

    public SingleVisionSensorSwitcherCell(Context context0) {
    }

    public SingleVisionSensorSwitcherCell(Context context0, AttributeSet attributeSet0) {
    }

    public SingleVisionSensorSwitcherCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Ss(Boolean boolean0) throws Exception {
    }

    public static void lambda$oQ5hrKVy3xUvBu2OQdH8cUFoePE(SingleVisionSensorSwitcherCell singleVisionSensorSwitcherCell0, Boolean boolean0) {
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

