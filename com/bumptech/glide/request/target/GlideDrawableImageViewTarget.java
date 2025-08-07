package com.bumptech.glide.request.target;

import android.widget.ImageView;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;

public class GlideDrawableImageViewTarget extends ImageViewTarget {
    private static final float bBt;
    private GlideDrawable bBu;
    private int byZ;

    public GlideDrawableImageViewTarget(ImageView imageView0) {
    }

    public GlideDrawableImageViewTarget(ImageView imageView0, int v) {
        super(imageView0);
        this.byZ = v;
    }

    @Override  // com.bumptech.glide.request.target.ImageViewTarget
    protected void Illllllllllll(Object object0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GlideDrawable glideDrawable0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GlideDrawable glideDrawable0, GlideAnimation glideAnimation0) {
        if(!glideDrawable0.isAnimated() && (((Math.abs(((float)((ImageView)this.view).getWidth()) / ((float)((ImageView)this.view).getHeight()) - 1.0f) <= 0.05f)) && ((Math.abs(((float)glideDrawable0.getIntrinsicWidth()) / ((float)glideDrawable0.getIntrinsicHeight()) - 1.0f) <= 0.05f)))) {
            glideDrawable0 = new SquaringDrawable(glideDrawable0, ((ImageView)this.view).getWidth());
        }
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(glideDrawable0, glideAnimation0);
        this.bBu = glideDrawable0;
        glideDrawable0.ec(this.byZ);
        glideDrawable0.start();
    }

    @Override  // com.bumptech.glide.request.target.ImageViewTarget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, GlideAnimation glideAnimation0) {
    }

    @Override  // com.bumptech.glide.request.target.BaseTarget
    public void onStart() {
    }

    @Override  // com.bumptech.glide.request.target.BaseTarget
    public void onStop() {
    }
}

