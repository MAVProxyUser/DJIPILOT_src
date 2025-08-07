package jp.wasabeef.recyclerview.animators;

import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public class FadeInRightAnimator extends BaseItemAnimator {
    public FadeInRightAnimator() {
    }

    public FadeInRightAnimator(Interpolator interpolator0) {
        this.mInterpolator = interpolator0;
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Kkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        ViewCompat.Kkkk(recyclerView$ViewHolder0.itemView).Wwwwwwwwwwwwwwwww(0.0f).Wwwwwwwwwwwwwwwwwww(1.0f).Wwwwwwwwwwwwwwwwww(this.oj()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mInterpolator).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DefaultAddVpaListener(this, recyclerView$ViewHolder0)).Wwwwwwwwwwwwwwwww(this.Kkk(recyclerView$ViewHolder0)).start();
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }
}

