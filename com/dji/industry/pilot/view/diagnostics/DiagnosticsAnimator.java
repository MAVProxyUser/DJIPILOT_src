package com.dji.industry.pilot.view.diagnostics;

import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.dji.industry.pandora.logger.LogUtil;
import jp.wasabeef.recyclerview.animators.BaseItemAnimator.DefaultAddVpaListener;
import jp.wasabeef.recyclerview.animators.BaseItemAnimator;

public class DiagnosticsAnimator extends BaseItemAnimator {
    public interface OnAnimationEndListener {
        void onAnimationEnd();
    }

    private OnAnimationEndListener gKw;

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    public void Kkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
        float f = (float)(-recyclerView$ViewHolder0.itemView.getRootView().getWidth());
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0.itemView, f);
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        LogUtil.d("animateAddImpl", new Object[0]);
        ViewCompat.Kkkk(recyclerView$ViewHolder0.itemView).Wwwwwwwwwwwwwwwww(0.0f).Wwwwwwwwwwwwwwwwww(this.oj()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FastOutSlowInInterpolator()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DefaultAddVpaListener(this, recyclerView$ViewHolder0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.DiagnosticsAnimator.IKRLU4vtsbGq0t9a03urWYQoobs(this)).start();
    }

    @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnAnimationEndListener diagnosticsAnimator$OnAnimationEndListener0) {
    }

    public OnAnimationEndListener bPZ() {
    }

    private void bQa() {
        OnAnimationEndListener diagnosticsAnimator$OnAnimationEndListener0 = this.gKw;
        if(diagnosticsAnimator$OnAnimationEndListener0 != null) {
            diagnosticsAnimator$OnAnimationEndListener0.onAnimationEnd();
        }
    }

    private void bQb() {
        OnAnimationEndListener diagnosticsAnimator$OnAnimationEndListener0 = this.gKw;
        if(diagnosticsAnimator$OnAnimationEndListener0 != null) {
            diagnosticsAnimator$OnAnimationEndListener0.onAnimationEnd();
        }
    }

    public static void lambda$FJzJw7zk82Z2I-Vo8BZX0UYRuAo(DiagnosticsAnimator diagnosticsAnimator0) {
    }

    public static void lambda$IKRLU4vtsbGq0t9a03urWYQoobs(DiagnosticsAnimator diagnosticsAnimator0) {
    }
}

