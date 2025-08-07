package com.dji.industry.pilot.playback.ui.hyperanalytic.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.viewpager.widget.PagerAdapter;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.ui.model.OnImageEventListenerAdapter;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Queue;

public class HyperMediaPreviewAdapter extends PagerAdapter {
    abstract class BaseViewHolder {
        final HyperMediaPreviewAdapter ghQ;
        View itemView;

        public BaseViewHolder(HyperMediaPreviewAdapter hyperMediaPreviewAdapter0, View view0) {
        }

        public abstract void Wwwwwwwwwwwwwwwwwwwwww(Media arg1);

        public void recycle() {
        }
    }

    public interface Callback {
        void U(float arg1);

        void Wwwwwwwwwwwwwwwwwwwww(Media arg1);

        void onClickItem(Media arg1);
    }

    class SimpleViewHolder extends BaseViewHolder {
        ProgressBar bDz;
        Disposable disposable;
        final HyperMediaPreviewAdapter ghQ;
        SubsamplingScaleImageView ghR;
        ImageView ghS;
        ImageView ghT;
        Media ghU;

        public SimpleViewHolder(HyperMediaPreviewAdapter hyperMediaPreviewAdapter0, View view0) {
        }

        private void Kkkkkkkkkkkkkk(Bitmap bitmap0) throws Exception {
        }

        @Override  // com.dji.industry.pilot.playback.ui.hyperanalytic.adapter.HyperMediaPreviewAdapter$BaseViewHolder
        public void Wwwwwwwwwwwwwwwwwwwwww(Media media0) {
            this.ghU = media0;
            this.bBp();
            this.bBq();
            this.ghR.setOnClickListener(new -..Lambda.HyperMediaPreviewAdapter.SimpleViewHolder.mZZ8FdsjtOItd7w8e5ipNYJLyDg(this, media0));
            this.ghR.setOnStateChangedListener(new OnStateChangedListener() {
                final SimpleViewHolder ghV;

                @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
                public void onCenterChanged(PointF pointF0, int v) {
                }

                @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
                public void onScaleChanged(float f, int v) {
                }
            });
            this.ghS.setClickable(true);
            this.ghS.setOnClickListener(new -..Lambda.HyperMediaPreviewAdapter.SimpleViewHolder.vPAa-G3HWdxnqBA055lJ0kUy_MM(this, media0));
            this.ghT.setClickable(true);
            this.ghT.setOnClickListener(new -..Lambda.HyperMediaPreviewAdapter.SimpleViewHolder.c0yB8mVLOyXHAvXTB-jy8Sxh8ZU(this));
            this.bDz.setVisibility(0);
            this.ghR.setOnImageEventListener(new OnImageEventListenerAdapter() {
                final SimpleViewHolder ghV;

                @Override  // com.dji.industry.pilot.playback.ui.model.OnImageEventListenerAdapter
                public void onImageLoadError(Exception exception0) {
                }

                @Override  // com.dji.industry.pilot.playback.ui.model.OnImageEventListenerAdapter
                public void onImageLoaded() {
                }
            });
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, View view0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, View view0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleViewHolder hyperMediaPreviewAdapter$SimpleViewHolder0) {
        }

        private void bBp() {
        }

        private void bBq() {
        }

        private void bBr() {
        }

        private void by(View view0) {
        }

        private void k(Throwable throwable0) throws Exception {
        }

        public static void lambda$AnPoGC0v_1yjxnmiJIMPkv7-zd8(SimpleViewHolder hyperMediaPreviewAdapter$SimpleViewHolder0, Throwable throwable0) {
        }

        public static void lambda$BBNrCuDkAdJmKTANEyXE9vQwFu8(SimpleViewHolder hyperMediaPreviewAdapter$SimpleViewHolder0, Bitmap bitmap0) {
        }

        public static void lambda$c0yB8mVLOyXHAvXTB-jy8Sxh8ZU(SimpleViewHolder hyperMediaPreviewAdapter$SimpleViewHolder0, View view0) {
        }

        public static void lambda$mZZ8FdsjtOItd7w8e5ipNYJLyDg(SimpleViewHolder hyperMediaPreviewAdapter$SimpleViewHolder0, Media media0, View view0) {
        }

        public static void lambda$vPAa-G3HWdxnqBA055lJ0kUy_MM(SimpleViewHolder hyperMediaPreviewAdapter$SimpleViewHolder0, Media media0, View view0) {
        }

        @Override  // com.dji.industry.pilot.playback.ui.hyperanalytic.adapter.HyperMediaPreviewAdapter$BaseViewHolder
        public void recycle() {
        }
    }

    private List gel;
    private Callback ghN;
    private static final int ghO;
    private Queue ghP;

    private BaseViewHolder Kkkkkkkkkkkkkk(Context context0, int v) {
    }

    protected BaseViewHolder Kkkkkkkkkkkkkkk(Context context0, int v) {
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperMediaPreviewAdapter hyperMediaPreviewAdapter0) {
        return hyperMediaPreviewAdapter0.ghN;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder hyperMediaPreviewAdapter$BaseViewHolder0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback hyperMediaPreviewAdapter$Callback0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
        return ((object0 instanceof BaseViewHolder)) && view0 == ((BaseViewHolder)object0).itemView;
    }

    public List bAf() {
        return this.gel;
    }

    public Callback bBo() {
    }

    public void bT(List list0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.gel.size();
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object object0) {
        return -2;
    }
}

