package com.dji.industry.pilot.pano.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SimpleTarget;
import com.dji.industry.pilot.pano.object.OnSpherePanoramaViewClickListener;
import com.dji.industry.pilot.pano.object.OnViewerModeChangeListener;
import com.dji.industry.pilot.pano.object.PanoramaViewerMode;
import com.dji.industry.pilot.pano.render.SpherePanoramaRender.OnRenderListener;
import com.dji.industry.pilot.pano.render.SpherePanoramaRender;
import com.dji.industry.pilot.pano.util.GLUtils;
import com.dji.industry.pilot.pano.util.SpherePanoramaTouchHelper;
import dji.log.DJILogUtils;

public class SpherePanoramaView extends RelativeLayout implements OnSpherePanoramaViewClickListener, OnViewerModeChangeListener, OnRenderListener {
    private PanoramaViewerMode gaH;
    private OnViewerModeChangeListener gaM;
    private GLSurfaceView gbm;
    private String gbs;
    private SpherePanoramaRender gbt;
    private final SpherePanoramaTouchHelper gbu;
    private OnSpherePanoramaViewClickListener gbv;
    private ImageView mImageView;

    public SpherePanoramaView(Context context0) {
        this(context0, null);
    }

    public SpherePanoramaView(Context context0, AttributeSet attributeSet0) {
    }

    public SpherePanoramaView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void SY() {
        if(this.mImageView == null) {
            this.mImageView = new ImageView(this.getContext());
            this.mImageView.setImageDrawable(this.getResources().getDrawable(0x7F08074E));  // drawable:progress_animation_list
            RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(this.getResources().getDimensionPixelSize(0x7F070A55), this.getResources().getDimensionPixelSize(0x7F070A55));  // dimen:s_28_dp
            relativeLayout$LayoutParams0.addRule(13);
            this.addView(this.mImageView, relativeLayout$LayoutParams0);
        }
        this.mImageView.setVisibility(0);
        ((AnimationDrawable)this.mImageView.getDrawable()).start();
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwww(View view0, MotionEvent motionEvent0) {
    }

    static SpherePanoramaRender Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaView spherePanoramaView0) {
    }

    @Override  // com.dji.industry.pilot.pano.object.OnViewerModeChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaViewerMode panoramaViewerMode0) {
    }

    private void aLb() {
        ImageView imageView0 = this.mImageView;
        if(imageView0 != null) {
            ((AnimationDrawable)imageView0.getDrawable()).stop();
            this.removeView(this.mImageView);
            this.mImageView = null;
        }
    }

    private void bxI() {
    }

    @Override  // com.dji.industry.pilot.pano.render.SpherePanoramaRender$OnRenderListener
    public void bxz() {
    }

    public void destroy() {
    }

    public PanoramaViewerMode getViewerMode() {
        return this.gaH;
    }

    public static void lambda$c_i6fELUJLmxGmiJBQQAd0-kp7M(SpherePanoramaView spherePanoramaView0) {
    }

    public static boolean lambda$rvVPiMR_P5SVTUAvcjCcJIDvIvw(SpherePanoramaView spherePanoramaView0, View view0, MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.pano.object.OnSpherePanoramaViewClickListener
    public void onClick() {
    }

    public void setImagePath(String s) {
        this.gbs = s;
    }

    public void setOnViewClickListener(OnSpherePanoramaViewClickListener onSpherePanoramaViewClickListener0) {
    }

    public void setViewerMode(PanoramaViewerMode panoramaViewerMode0) {
    }

    public void setViewerModeChangeListener(OnViewerModeChangeListener onViewerModeChangeListener0) {
    }

    public void setup() {

        class com.dji.industry.pilot.pano.view.SpherePanoramaView.1 extends SimpleTarget {
            final SpherePanoramaView gbw;

            com.dji.industry.pilot.pano.view.SpherePanoramaView.1(SpherePanoramaView spherePanoramaView0) {
            }

            private void Kkkkkkkkkkkkkkkk(Bitmap bitmap0) {
                if(SpherePanoramaView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gbw) != null) {
                    SpherePanoramaView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gbw).Kkkkkkkkkkkkkkkkkk(bitmap0);
                }
            }

            @Override  // com.bumptech.glide.request.target.BaseTarget
            public void Kkkkkkkkkkkkkkkk(Drawable drawable0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, GlideAnimation glideAnimation0) {
            }

            @Override  // com.bumptech.glide.request.target.BaseTarget
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0, Drawable drawable0) {
                GLUtils.loge(DJILogUtils.exceptionToString(exception0));
            }

            @Override  // com.bumptech.glide.request.target.Target
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, GlideAnimation glideAnimation0) {
            }

            public static void lambda$IIFqZS3CEQCcdgAJZdSk4CckxBI(com.dji.industry.pilot.pano.view.SpherePanoramaView.1 spherePanoramaView$10, Bitmap bitmap0) {
            }
        }

    }
}

