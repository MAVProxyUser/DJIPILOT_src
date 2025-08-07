package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

public class DrawableImageViewTarget extends ImageViewTarget {
    public DrawableImageViewTarget(ImageView imageView0) {
    }

    @Override  // com.bumptech.glide.request.target.ImageViewTarget
    protected void Illllllllllll(Object object0) {
    }

    protected void Kkkkkkkkkkkkkk(Drawable drawable0) {
        ((ImageView)this.view).setImageDrawable(drawable0);
    }
}

