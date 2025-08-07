package com.dji.industry.pilot.playback.pano.view;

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
import com.dji.industry.pilot.playback.R.dimen;
import com.dji.industry.pilot.playback.R.drawable;
import com.dji.industry.pilot.playback.pano.object.OnSpherePanoramaViewClickListener;
import com.dji.industry.pilot.playback.pano.object.OnViewerModeChangeListener;
import com.dji.industry.pilot.playback.pano.object.PanoramaViewerMode;
import com.dji.industry.pilot.playback.pano.render.SpherePanoramaRender.OnRenderListener;
import com.dji.industry.pilot.playback.pano.render.SpherePanoramaRender;
import com.dji.industry.pilot.playback.pano.util.SpherePanoramaTouchHelper;

public class SpherePanoramaView extends RelativeLayout implements OnSpherePanoramaViewClickListener, OnViewerModeChangeListener, OnRenderListener {
    private GLSurfaceView gbm;
    private String gbs;
    private PanoramaViewerMode ggk;
    private OnViewerModeChangeListener ggl;
    private SpherePanoramaRender ggt;
    private final SpherePanoramaTouchHelper ggu;
    private OnSpherePanoramaViewClickListener ggv;
    private ImageView mImageView;

    public SpherePanoramaView(Context context0) {
    }

    public SpherePanoramaView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public SpherePanoramaView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.ggu = new SpherePanoramaTouchHelper();
        this.SY();
    }

    private void SY() {
        if(this.mImageView == null) {
            this.mImageView = new ImageView(this.getContext());
            this.mImageView.setImageDrawable(this.getResources().getDrawable(drawable.progress_animation_list));
            RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(this.getResources().getDimensionPixelSize(dimen.s_28_dp), this.getResources().getDimensionPixelSize(dimen.s_28_dp));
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

    private void aLb() {
    }

    private void bxI() {
    }

    @Override  // com.dji.industry.pilot.playback.pano.render.SpherePanoramaRender$OnRenderListener
    public void bxz() {
    }

    public void destroy() {
    }

    public PanoramaViewerMode getViewerMode() {
    }

    public static boolean lambda$3tktIV9EWt1_rvhaPAdOkDeLZBY(SpherePanoramaView spherePanoramaView0, View view0, MotionEvent motionEvent0) {
    }

    public static void lambda$ICuYx8mE49kD0iBlfI80t6P3iqk(SpherePanoramaView spherePanoramaView0) {
    }

    @Override  // com.dji.industry.pilot.playback.pano.object.OnSpherePanoramaViewClickListener
    public void onClick() {
    }

    @Override  // com.dji.industry.pilot.playback.pano.object.OnViewerModeChangeListener
    public void onViewerModeChanged(PanoramaViewerMode panoramaViewerMode0) {
    }

    public void setImagePath(String s) {
    }

    public void setOnViewClickListener(OnSpherePanoramaViewClickListener onSpherePanoramaViewClickListener0) {
    }

    public void setViewerMode(PanoramaViewerMode panoramaViewerMode0) {
    }

    public void setViewerModeChangeListener(OnViewerModeChangeListener onViewerModeChangeListener0) {
    }

    public void setup() {

        class com.dji.industry.pilot.playback.pano.view.SpherePanoramaView.1 extends SimpleTarget {
            final SpherePanoramaView ggw;

            com.dji.industry.pilot.playback.pano.view.SpherePanoramaView.1(SpherePanoramaView spherePanoramaView0) {
            }

            private void Kkkkkkkkkkkkkkkk(Bitmap bitmap0) {
            }

            @Override  // com.bumptech.glide.request.target.BaseTarget
            public void Kkkkkkkkkkkkkkkk(Drawable drawable0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, GlideAnimation glideAnimation0) {
            }

            @Override  // com.bumptech.glide.request.target.BaseTarget
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0, Drawable drawable0) {
            }

            @Override  // com.bumptech.glide.request.target.Target
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, GlideAnimation glideAnimation0) {
            }

            public static void lambda$6ql5monBxSWXq_7YjsS8uuWAISc(com.dji.industry.pilot.playback.pano.view.SpherePanoramaView.1 spherePanoramaView$10, Bitmap bitmap0) {
            }
        }

    }
}

