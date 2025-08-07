package jp.wasabeef.recyclerview.adapters;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView.Adapter;

public class SlideInRightAnimationAdapter extends AnimationAdapter {
    public SlideInRightAnimationAdapter(Adapter recyclerView$Adapter0) {
        super(recyclerView$Adapter0);
    }

    @Override  // jp.wasabeef.recyclerview.adapters.AnimationAdapter
    protected Animator[] getAnimators(View view0) {
        return new Animator[]{ObjectAnimator.ofFloat(view0, "translationX", new float[]{((float)view0.getRootView().getWidth()), 0.0f})};
    }
}

