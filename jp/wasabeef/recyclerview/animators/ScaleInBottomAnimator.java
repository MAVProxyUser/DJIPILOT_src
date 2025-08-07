package jp.wasabeef.recyclerview.animators;

import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public class ScaleInBottomAnimator extends BaseItemAnimator {
    public ScaleInBottomAnimator() {
    }

    public ScaleInBottomAnimator(Interpolator interpolator0) {
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Kkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
        float f = (float)recyclerView$ViewHolder0.itemView.getHeight();
        recyclerView$ViewHolder0.itemView.setPivotY(f);
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Kkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }
}

