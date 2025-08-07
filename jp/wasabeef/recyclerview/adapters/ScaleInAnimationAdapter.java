package jp.wasabeef.recyclerview.adapters;

import android.animation.Animator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView.Adapter;

public class ScaleInAnimationAdapter extends AnimationAdapter {
    private static final float DEFAULT_SCALE_FROM;
    private final float mFrom;

    public ScaleInAnimationAdapter(Adapter recyclerView$Adapter0) {
        this(recyclerView$Adapter0, 0.5f);
    }

    public ScaleInAnimationAdapter(Adapter recyclerView$Adapter0, float f) {
    }

    @Override  // jp.wasabeef.recyclerview.adapters.AnimationAdapter
    protected Animator[] getAnimators(View view0) {
    }
}

