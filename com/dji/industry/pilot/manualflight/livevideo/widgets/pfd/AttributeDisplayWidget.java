package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.ButterKnife;
import com.dji.industry.pilot.R.styleable;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.utils.RxBusUtil;
import dji.keysdk.DJIKey;

public abstract class AttributeDisplayWidget extends ConstraintLayout implements KeyView {
    protected final KeyPresenter drg;
    private final Object foc;

    public AttributeDisplayWidget(Context context0) {
    }

    public AttributeDisplayWidget(Context context0, AttributeSet attributeSet0) {
    }

    public AttributeDisplayWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.foc = new Object() {
            final AttributeDisplayWidget fod;

            public void onEventUnitChanged(Integer integer0) {
            }
        };
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.AttributeDisplayWidget);
        int v1 = typedArray0.getResourceId(0, 0);
        typedArray0.recycle();
        AttributeDisplayWidget.inflate(context0, v1, this);
        ButterKnife.bind(this);
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
    }

    protected void bji() {
    }

    protected abstract void bjj();

    protected abstract ScrollableAttributeDashBoard getDashBoard();

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.drg.onStop();
        RxBusUtil.unregister(this.foc);
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

