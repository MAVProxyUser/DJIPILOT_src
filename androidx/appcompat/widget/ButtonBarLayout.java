package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.R.id;
import androidx.appcompat.R.styleable;

public class ButtonBarLayout extends LinearLayout {
    private static final int oh;
    private boolean oj;
    private int ol;
    private int om;

    public ButtonBarLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.ol = -1;
        this.om = 0;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.ButtonBarLayout);
        this.oj = typedArray0.getBoolean(styleable.ButtonBarLayout_allowStacking, true);
        typedArray0.recycle();
    }

    private int Illllllllllllllllllllll(int v) {
    }

    @Override  // android.view.View
    public int getMinimumHeight() {
    }

    @Override  // android.widget.LinearLayout
    protected void onMeasure(int v, int v1) {
    }

    public void setAllowStacking(boolean z) {
    }

    private void setStacked(boolean z) {
        this.setOrientation(((int)z));
        this.setGravity((z ? 5 : 80));
        View view0 = this.findViewById(id.spacer);
        if(view0 != null) {
            view0.setVisibility((z ? 8 : 4));
        }
        for(int v = this.getChildCount() - 2; v >= 0; --v) {
            this.bringChildToFront(this.getChildAt(v));
        }
    }

    private boolean sometimesNaive() {
    }
}

