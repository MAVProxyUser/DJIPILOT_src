package jp.wasabeef.recyclerview.animators;

import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public class ScaleInRightAnimator extends BaseItemAnimator {
    public ScaleInRightAnimator() {
    }

    public ScaleInRightAnimator(Interpolator interpolator0) {
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Kkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
        float f = (float)recyclerView$ViewHolder0.itemView.getWidth();
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0.itemView, f);
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Kkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
        float f = (float)recyclerView$ViewHolder0.itemView.getWidth();
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0.itemView, f);
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0.itemView, 0.0f);
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0.itemView, 0.0f);
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        ViewCompat.Kkkk(recyclerView$ViewHolder0.itemView).Wwwwwwwww(0.0f).Wwwwwww(0.0f).Wwwwwwwwwwwwwwwwww(this.ok()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mInterpolator).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DefaultRemoveVpaListener(this, recyclerView$ViewHolder0)).Wwwwwwwwwwwwwwwww(this.Kkkk(recyclerView$ViewHolder0)).start();
    }
}

