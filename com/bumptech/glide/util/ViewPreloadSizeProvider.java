package com.bumptech.glide.util;

import android.view.View;
import com.bumptech.glide.ListPreloader.PreloadSizeProvider;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.ViewTarget;

public class ViewPreloadSizeProvider implements PreloadSizeProvider, SizeReadyCallback {
    static final class SizeViewTarget extends ViewTarget {
        public SizeViewTarget(View view0, SizeReadyCallback sizeReadyCallback0) {
            super(view0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sizeReadyCallback0);
        }

        @Override  // com.bumptech.glide.request.target.Target
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, GlideAnimation glideAnimation0) {
        }
    }

    private int[] bBU;
    private SizeViewTarget bCd;

    public ViewPreloadSizeProvider() {
    }

    public ViewPreloadSizeProvider(View view0) {
    }

    @Override  // com.bumptech.glide.request.target.SizeReadyCallback
    public void Llll(int v, int v1) {
    }

    @Override  // com.bumptech.glide.ListPreloader$PreloadSizeProvider
    public int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    public void setView(View view0) {
    }
}

