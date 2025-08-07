package com.dji.industry.pilot.flightbase.setting.perception.items;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;

public class PerceptionStateView extends FrameLayout implements KeyView {
    private boolean drZ;
    private final KeyPresenter drg;
    private final DJIKey dsi;
    private final DJIKey ehO;
    private final DJIKey ehP;
    private final DJIKey ehQ;
    private final DJIKey ehR;
    private final DJIKey ehS;
    private final DJIKey ehT;
    private boolean ehU;
    private boolean ehV;
    private boolean ehW;
    private boolean ehX;
    private boolean ehY;
    private final boolean[] ehZ;
    ImageView mBehind;
    ImageView mDown;
    ImageView mFront;
    ImageView mLeft;
    ImageView mRight;
    ImageView mType;
    ImageView mUp;

    public PerceptionStateView(Context context0) {
    }

    public PerceptionStateView(Context context0, AttributeSet attributeSet0) {
    }

    public PerceptionStateView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void aDS() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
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

