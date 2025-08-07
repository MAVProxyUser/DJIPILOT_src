package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;

public class Constraints extends ViewGroup {
    public static class LayoutParams extends androidx.constraintlayout.widget.ConstraintLayout.LayoutParams {
        public boolean HM;
        public float HN;
        public float HO;
        public float HP;
        public float HQ;
        public float HR;
        public float HS;
        public float HT;
        public float HU;
        public float HV;
        public float alpha;
        public float elevation;
        public float rotation;

        public LayoutParams(int v, int v1) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(LayoutParams constraints$LayoutParams0) {
        }
    }

    ConstraintSet Ij;
    public static final String TAG;

    public Constraints(Context context0) {
        super(context0);
        super.setVisibility(8);
    }

    public Constraints(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet0);
        super.setVisibility(8);
    }

    public Constraints(Context context0, AttributeSet attributeSet0, int v) {
    }

    public LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
        Log.v("Constraints", " ################# init");
    }

    protected LayoutParams ei() {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet0);
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public ConstraintSet getConstraintSet() {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }
}

