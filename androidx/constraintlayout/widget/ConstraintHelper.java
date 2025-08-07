package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.Helper;

public abstract class ConstraintHelper extends View {
    protected int[] Dj;
    protected Context Dk;
    protected Helper Dl;
    protected boolean Dm;
    private String Dn;
    protected int mCount;

    public ConstraintHelper(Context context0) {
    }

    public ConstraintHelper(Context context0, AttributeSet attributeSet0) {
    }

    public ConstraintHelper(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(String s) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintLayout constraintLayout0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintLayout constraintLayout0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintLayout constraintLayout0) {
    }

    public void ec() {
    }

    public int[] getReferencedIds() {
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    private void setIds(String s) {
        if(s == null) {
            return;
        }
        int v;
        for(v = 0; true; v = v1 + 1) {
            int v1 = s.indexOf(44, v);
            if(v1 == -1) {
                break;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwww(s.substring(v, v1));
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwww(s.substring(v));
    }

    public void setReferencedIds(int[] arr_v) {
    }

    @Override  // android.view.View
    public void setTag(int v, Object object0) {
    }
}

