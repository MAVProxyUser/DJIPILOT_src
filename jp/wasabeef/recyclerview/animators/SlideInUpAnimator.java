package jp.wasabeef.recyclerview.animators;

import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public class SlideInUpAnimator extends BaseItemAnimator {
    public SlideInUpAnimator() {
    }

    public SlideInUpAnimator(Interpolator interpolator0) {
        this.mInterpolator = interpolator0;
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Kkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        ViewCompat.Kkkk(recyclerView$ViewHolder0.itemView).Wwwwwwwwwwwwwwww(0.0f).Wwwwwwwwwwwwwwwwwww(1.0f).Wwwwwwwwwwwwwwwwww(this.oj()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mInterpolator).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DefaultAddVpaListener(this, recyclerView$ViewHolder0)).Wwwwwwwwwwwwwwwww(this.Kkk(recyclerView$ViewHolder0)).start();
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        ViewCompat.Kkkk(recyclerView$ViewHolder0.itemView).Wwwwwwwwwwwwwwww(((float)recyclerView$ViewHolder0.itemView.getHeight())).Wwwwwwwwwwwwwwwwwww(0.0f).Wwwwwwwwwwwwwwwwww(this.ok()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mInterpolator).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DefaultRemoveVpaListener(this, recyclerView$ViewHolder0)).Wwwwwwwwwwwwwwwww(this.Kkkk(recyclerView$ViewHolder0)).start();
    }
}

