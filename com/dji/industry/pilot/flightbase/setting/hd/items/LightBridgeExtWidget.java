package com.dji.industry.pilot.flightbase.setting.hd.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.product.Model;
import dji.common.remotecontroller.RCMode;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

public class LightBridgeExtWidget extends SwitcherCell implements OnCheckedChangedListener, KeyView {
    private Model dFC;
    private DJIKey dTY;
    private DJIKey dZk;
    private boolean dZn;
    private RCMode dZo;
    private KeyPresenter dtQ;
    private DJIKey dtv;
    private CompositeDisposable mCompositeDisposable;

    public LightBridgeExtWidget(Context context0) {
    }

    public LightBridgeExtWidget(Context context0, AttributeSet attributeSet0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightBridgeExtWidget lightBridgeExtWidget0) {
    }

    private void aBb() {
    }

    private void initialize() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {

        class com.dji.industry.pilot.flightbase.setting.hd.items.LightBridgeExtWidget.1 implements Consumer {
            final boolean dRl;
            final LightBridgeExtWidget eau;

            com.dji.industry.pilot.flightbase.setting.hd.items.LightBridgeExtWidget.1(boolean z) {
                LightBridgeExtWidget.this = lightBridgeExtWidget0;
                this.dRl = z;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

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

