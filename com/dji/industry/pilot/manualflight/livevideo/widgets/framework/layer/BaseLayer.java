package com.dji.industry.pilot.manualflight.livevideo.widgets.framework.layer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;

public abstract class BaseLayer extends ConstraintLayout {
    private static final String TAG;
    protected List fkW;

    public BaseLayer(Context context0) {
    }

    public BaseLayer(Context context0, AttributeSet attributeSet0) {
    }

    public BaseLayer(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwww(ViewGroup viewGroup0) {
        for(int v = 0; v < viewGroup0.getChildCount(); ++v) {
            View view0 = viewGroup0.getChildAt(v);
            try {
                this.fkW.add(((ILayer)view0));
            }
            catch(Exception unused_ex) {
            }
            if((view0 instanceof ViewGroup)) {
                this.Wwwwww(((ViewGroup)view0));
            }
        }
    }

    private void biw() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }
}

