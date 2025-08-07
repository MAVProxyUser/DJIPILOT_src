package com.dji.industry.pilot.subsamplingimage;

import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.ImageViewState;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.utils.BitmapUtils;
import dji.log.DJILog;

public class SubSamplingImageActivity extends ThemedActivity implements OnImageEventListener {
    static class Source {
        private String AB;
        private Object arm;
        private ImageSource gol;

        public Source(String s, Object object0, ImageSource imageSource0) {
        }

        public ImageSource bDh() {
            return this.gol;
        }

        public Object getData() {
        }

        public String getType() {
        }
    }

    private static final String RESOURCE;
    private static final String TAG;
    private static final String TITLE;
    private static final String goh;
    private static final String goi;
    private Source goj;
    SubsamplingScaleImageView mImageView;
    ImageView mIvLoading;
    Toolbar mToolbar;
    TextView mTvTitle;

    private void Uk() {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubSamplingImageActivity subSamplingImageActivity0) {
    }

    private void az(View view0) {
        this.onBackPressed();
    }

    private boolean bDf() {
    }

    private void bDg() {
        int[] arr_v;
        int v = this.mImageView.getWidth();
        int v1 = this.mImageView.getHeight();
        switch(this.goj.getType()) {
            case "asset": {
                arr_v = BitmapUtils.Kkkkkkkkkkkkk(this, ((String)this.goj.getData()));
                break;
            }
            case "file_path": {
                arr_v = BitmapUtils.lT(((String)this.goj.getData()));
                break;
            }
            case "resource": {
                arr_v = BitmapUtils.Kkkkkkkkkk(this, ((Integer)this.goj.getData()).intValue());
                break;
            }
            default: {
                arr_v = null;
            }
        }
        if(arr_v != null) {
            int v2 = arr_v[0];
            int v3 = arr_v[1];
            float f = ((float)v) / ((float)v2);
            float f1 = ((float)v1) / ((float)v3);
            if((f > f1)) {
                f1 = f;
            }
            this.mImageView.setMaxTileSize(v, v1);
            this.mImageView.setMaxScale(f1);
            this.mImageView.setMinScale(f1);
            this.mImageView.setMinimumScaleType(2);
            this.mImageView.setQuickScaleEnabled(false);
            this.mImageView.setImage(this.goj.bDh(), new ImageViewState(f1, new PointF(0.0f, 0.0f), 0));
            return;
        }
        DJILog.e("SubSamplingImageActivity", "cannot decode file!", new Object[0]);
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    public static void lambda$jA8e011k_gGC3uu8RQ-ZhKDYmOg(SubSamplingImageActivity subSamplingImageActivity0, View view0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.isNeedStop) {
            return;
        }
        if(!this.bDf()) {
            this.finish();
            return;
        }
        this.Uk();
        this.startLoading();
        this.mImageView.setOnImageEventListener(this);
        this.mImageView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            final SubSamplingImageActivity gok;

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
            }
        });
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
    public void onImageLoadError(Exception exception0) {
    }

    @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
    public void onImageLoaded() {
    }

    @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
    public void onPreviewLoadError(Exception exception0) {
    }

    @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
    public void onPreviewReleased() {
    }

    @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
    public void onReady() {
    }

    @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnImageEventListener
    public void onTileLoadError(Exception exception0) {
    }

    private void startLoading() {
    }

    private void stopLoading() {
    }
}

