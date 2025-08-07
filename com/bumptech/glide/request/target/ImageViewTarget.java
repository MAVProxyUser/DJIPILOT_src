package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.request.animation.GlideAnimation.ViewAdapter;
import com.bumptech.glide.request.animation.GlideAnimation;

public abstract class ImageViewTarget extends ViewTarget implements ViewAdapter {
    public ImageViewTarget(ImageView imageView0) {
    }

    protected abstract void Illllllllllll(Object arg1);

    @Override  // com.bumptech.glide.request.target.BaseTarget
    public void Kkkkkkkkkkkkkkk(Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.request.target.BaseTarget
    public void Kkkkkkkkkkkkkkkk(Drawable drawable0) {
        ((ImageView)this.view).setImageDrawable(drawable0);
    }

    @Override  // com.bumptech.glide.request.target.BaseTarget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0, Drawable drawable0) {
    }

    @Override  // com.bumptech.glide.request.target.Target
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, GlideAnimation glideAnimation0) {
    }

    @Override  // com.bumptech.glide.request.animation.GlideAnimation$ViewAdapter
    public Drawable getCurrentDrawable() {
        return ((ImageView)this.view).getDrawable();
    }

    @Override  // com.bumptech.glide.request.animation.GlideAnimation$ViewAdapter
    public void setDrawable(Drawable drawable0) {
    }
}

