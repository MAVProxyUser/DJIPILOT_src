package jp.wasabeef.recyclerview.adapters;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.AdapterDataObserver;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.RecyclerView;

public abstract class AnimationAdapter extends Adapter {
    private Adapter mAdapter;
    private int mDuration;
    private Interpolator mInterpolator;
    private int mLastPosition;
    private boolean nvo;

    public AnimationAdapter(Adapter recyclerView$Adapter0) {
    }

    public Adapter enK() {
    }

    protected abstract Animator[] getAnimators(View arg1);

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
        return this.mAdapter.getItemCount();
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public long getItemId(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemViewType(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onViewAttachedToWindow(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onViewDetachedFromWindow(ViewHolder recyclerView$ViewHolder0) {
        super.onViewDetachedFromWindow(recyclerView$ViewHolder0);
        this.mAdapter.onViewDetachedFromWindow(recyclerView$ViewHolder0);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onViewRecycled(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void registerAdapterDataObserver(AdapterDataObserver recyclerView$AdapterDataObserver0) {
    }

    public void setDuration(int v) {
        this.mDuration = v;
    }

    public void setInterpolator(Interpolator interpolator0) {
        this.mInterpolator = interpolator0;
    }

    public void setStartPosition(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void unregisterAdapterDataObserver(AdapterDataObserver recyclerView$AdapterDataObserver0) {
        super.unregisterAdapterDataObserver(recyclerView$AdapterDataObserver0);
        this.mAdapter.unregisterAdapterDataObserver(recyclerView$AdapterDataObserver0);
    }

    public void xl(boolean z) {
    }
}

