package androidx.constraintlayout.widget;

import android.content.Context;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;

public class Group extends ConstraintHelper {
    public Group(Context context0) {
    }

    public Group(Context context0, AttributeSet attributeSet0) {
    }

    public Group(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // androidx.constraintlayout.widget.ConstraintHelper
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    @Override  // androidx.constraintlayout.widget.ConstraintHelper
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintLayout constraintLayout0) {
    }

    @Override  // androidx.constraintlayout.widget.ConstraintHelper
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintLayout constraintLayout0) {
        int v = this.getVisibility();
        float f = Build.VERSION.SDK_INT < 21 ? 0.0f : this.getElevation();
        for(int v1 = 0; v1 < this.mCount; ++v1) {
            View view0 = constraintLayout0.Sssss(this.Dj[v1]);
            if(view0 != null) {
                view0.setVisibility(v);
                if(((f > 0.0f)) && Build.VERSION.SDK_INT >= 21) {
                    view0.setElevation(f);
                }
            }
        }
    }
}

