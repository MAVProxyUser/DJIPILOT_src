package dji.publics.DJIUI;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

public class DJIStateTextView extends DJITextView {
    private float mStateAlpha;
    private View mView;

    public DJIStateTextView(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.widget.TextView
    protected void drawableStateChanged() {
    }

    public void setRelativeStateView(View view0) {
        this.mView = view0;
    }

    public void setRelativeStateView(View view0, float f) {
    }
}

