package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.yalantis.ucrop.callback.CropBoundsChangeListener;
import com.yalantis.ucrop.callback.OverlayViewChangeListener;

public class UCropView extends FrameLayout {
    private final GestureCropImageView iNL;
    private final OverlayView iQo;

    public UCropView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public UCropView(Context context0, AttributeSet attributeSet0, int v) {

        class com.yalantis.ucrop.view.UCropView.1 implements CropBoundsChangeListener {
            final UCropView iQp;

            com.yalantis.ucrop.view.UCropView.1() {
                UCropView.this = uCropView0;
                super();
            }

            @Override  // com.yalantis.ucrop.callback.CropBoundsChangeListener
            public void cj(float f) {
                UCropView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UCropView.this).setTargetAspectRatio(f);
            }
        }


        class com.yalantis.ucrop.view.UCropView.2 implements OverlayViewChangeListener {
            final UCropView iQp;

            com.yalantis.ucrop.view.UCropView.2() {
                UCropView.this = uCropView0;
                super();
            }

            @Override  // com.yalantis.ucrop.callback.OverlayViewChangeListener
            public void Wwwwwwwwwwww(RectF rectF0) {
            }
        }

    }

    static GestureCropImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UCropView uCropView0) {
    }

    static OverlayView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UCropView uCropView0) {
        return uCropView0.iQo;
    }

    public GestureCropImageView getCropImageView() {
    }

    public OverlayView getOverlayView() {
    }

    @Override  // android.widget.FrameLayout
    public boolean shouldDelayChildPressedState() {
    }
}

