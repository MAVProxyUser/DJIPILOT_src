package jp.wasabeef.recyclerview.animators;

import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public class FlipInBottomXAnimator extends BaseItemAnimator {
    public FlipInBottomXAnimator() {
    }

    public FlipInBottomXAnimator(Interpolator interpolator0) {
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Kkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        ViewCompat.Kkkk(recyclerView$ViewHolder0.itemView).Wwwwwwwwwwwww(-90.0f).Wwwwwwwwwwwwwwwwww(this.ok()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mInterpolator).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DefaultRemoveVpaListener(this, recyclerView$ViewHolder0)).Wwwwwwwwwwwwwwwww(this.Kkkk(recyclerView$ViewHolder0)).start();
    }
}

