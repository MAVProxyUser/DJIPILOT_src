package com.dji.industry.pilot.playback.ui.preview.adapter;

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
import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.pano.object.PanoramaViewerMode;
import com.dji.industry.pilot.playback.pano.view.SpherePanoramaView;
import com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticImageView;
import com.dji.industry.pilot.playback.ui.model.OnImageEventListenerAdapter;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class MediaPreviewAdapter extends PagerAdapter {
    abstract class BaseViewHolder {
        final MediaPreviewAdapter gjY;
        View itemView;

        public BaseViewHolder(MediaPreviewAdapter mediaPreviewAdapter0, View view0) {
        }

        public abstract void Wwwwwwwwwwwwwwwwwwwwww(Media arg1);

        public void recycle() {
        }
    }

    public interface Callback {
        void U(float arg1);

        void Wwwwwwwwwwwwwwwwwwwww(Media arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaViewHolder arg1, PanoramaViewerMode arg2);

        void onClickItem(Media arg1);
    }

    class HyperAnalyticViewHolder extends BaseViewHolder {
        ProgressBar bDz;
        final MediaPreviewAdapter gjY;
        HyperAnalyticImageView gjZ;
        HyperAnalyticGroupMedia gka;

        public HyperAnalyticViewHolder(MediaPreviewAdapter mediaPreviewAdapter0, View view0) {
        }

        @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$BaseViewHolder
        public void Wwwwwwwwwwwwwwwwwwwwww(Media media0) {

            class com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter.HyperAnalyticViewHolder.1 implements OnStateChangedListener {
                final HyperAnalyticViewHolder gkb;

                com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter.HyperAnalyticViewHolder.1(HyperAnalyticViewHolder mediaPreviewAdapter$HyperAnalyticViewHolder0) {
                }

                @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
                public void onCenterChanged(PointF pointF0, int v) {
                }

                @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
                public void onScaleChanged(float f, int v) {
                }
            }


            class com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter.HyperAnalyticViewHolder.2 extends OnImageEventListenerAdapter {
                final HyperAnalyticViewHolder gkb;

                com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter.HyperAnalyticViewHolder.2(HyperAnalyticViewHolder mediaPreviewAdapter$HyperAnalyticViewHolder0) {
                }

                @Override  // com.dji.industry.pilot.playback.ui.model.OnImageEventListenerAdapter
                public void onImageLoaded() {
                }
            }

        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, View view0) {
        }

        public static void lambda$A3mI8386DAbsmjPjkeL2vSgDEp0(HyperAnalyticViewHolder mediaPreviewAdapter$HyperAnalyticViewHolder0, Media media0, View view0) {
        }

        @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$BaseViewHolder
        public void recycle() {
        }
    }

    class SimpleViewHolder extends BaseViewHolder {
        ProgressBar bDz;
        Disposable disposable;
        SubsamplingScaleImageView ghR;
        ImageView ghS;
        ImageView ghT;
        Media ghU;
        final MediaPreviewAdapter gjY;

        public SimpleViewHolder(MediaPreviewAdapter mediaPreviewAdapter0, View view0) {
        }

        private void Kkkkkkkkkkkkkk(Bitmap bitmap0) throws Exception {
        }

        @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$BaseViewHolder
        public void Wwwwwwwwwwwwwwwwwwwwww(Media media0) {

            class com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter.SimpleViewHolder.1 implements OnStateChangedListener {
                final SimpleViewHolder gkc;

                com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter.SimpleViewHolder.1(SimpleViewHolder mediaPreviewAdapter$SimpleViewHolder0) {
                }

                @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
                public void onCenterChanged(PointF pointF0, int v) {
                }

                @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
                public void onScaleChanged(float f, int v) {
                }
            }


            class com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter.SimpleViewHolder.2 extends OnImageEventListenerAdapter {
                final SimpleViewHolder gkc;

                com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter.SimpleViewHolder.2() {
                    SimpleViewHolder.this = mediaPreviewAdapter$SimpleViewHolder0;
                }

                @Override  // com.dji.industry.pilot.playback.ui.model.OnImageEventListenerAdapter
                public void onImageLoadError(Exception exception0) {
                }

                @Override  // com.dji.industry.pilot.playback.ui.model.OnImageEventListenerAdapter
                public void onImageLoaded() {
                    super.onImageLoaded();
                    SimpleViewHolder.this.bDz.setVisibility(8);
                }
            }

        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, View view0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, View view0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleViewHolder mediaPreviewAdapter$SimpleViewHolder0) {
        }

        private void bBp() {
            int v = 0;
            this.bDz.setVisibility(0);
            this.ghR.setZoomEnabled(this.ghU.isImage());
            ImageView imageView0 = this.ghS;
            if(this.ghU.isImage()) {
                v = 8;
            }
            imageView0.setVisibility(v);
            this.ghT.setVisibility(8);
            this.ghR.setMinimumScaleType(3);
            this.ghR.setMaxScale(10.0f);
            this.ghR.setDoubleTapZoomScale(2.0f);
            this.ghR.resetScaleAndCenter();
            this.ghR.recycle();
            RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.disposable);
        }

        private void bBq() {
        }

        private void bBr() {
        }

        private void by(View view0) {
        }

        private void k(Throwable throwable0) throws Exception {
        }

        public static void lambda$6QfMHoF76Bp1h9E7iSMl8dGzYAQ(SimpleViewHolder mediaPreviewAdapter$SimpleViewHolder0, Media media0, View view0) {
        }

        public static void lambda$EV_HmY4MgJVSN5kUp6GTL7d41mA(SimpleViewHolder mediaPreviewAdapter$SimpleViewHolder0, View view0) {
            mediaPreviewAdapter$SimpleViewHolder0.by(view0);
        }

        public static void lambda$gRGu88Ug32UGf7cpMFlkaeBKsuw(SimpleViewHolder mediaPreviewAdapter$SimpleViewHolder0, Bitmap bitmap0) {
        }

        public static void lambda$swytylbum1VsFQJcTiTYitQjeoU(SimpleViewHolder mediaPreviewAdapter$SimpleViewHolder0, Throwable throwable0) {
        }

        @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$BaseViewHolder
        public void recycle() {
        }
    }

    public class SpherePanoramaViewHolder extends BaseViewHolder {
        Disposable disposable;
        final MediaPreviewAdapter gjY;
        public SpherePanoramaView gkd;

        public SpherePanoramaViewHolder(MediaPreviewAdapter mediaPreviewAdapter0, View view0) {
        }

        private void Wwwwwwwww(Media media0) {
            if(this.gjY.gjV != null) {
                this.gjY.gjV.onClickItem(media0);
            }
        }

        @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$BaseViewHolder
        public void Wwwwwwwwwwwwwwwwwwwwww(Media media0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, Bitmap bitmap0) throws Exception {
            this.gkd.setImagePath(media0.getPreviewPath());
            this.gkd.setup();
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaViewerMode panoramaViewerMode0) {
            if(this.gjY.gjV != null) {
                this.gjY.gjV.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, panoramaViewerMode0);
            }
        }

        public static void lambda$EzbyeaFZs9_eR2yJ1KmvszODDQc(SpherePanoramaViewHolder mediaPreviewAdapter$SpherePanoramaViewHolder0, PanoramaViewerMode panoramaViewerMode0) {
        }

        public static void lambda$P8iptEKtbu0Y2hLhMZYYN4VA90w(SpherePanoramaViewHolder mediaPreviewAdapter$SpherePanoramaViewHolder0, Media media0, Bitmap bitmap0) {
        }

        public static void lambda$zb5xV7zgsASB4fGTJjc3JXqSz3g(SpherePanoramaViewHolder mediaPreviewAdapter$SpherePanoramaViewHolder0, Media media0) {
        }

        @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$BaseViewHolder
        public void recycle() {
        }
    }

    private static final int VIEW_TYPE_NORMAL;
    private List gel;
    private Callback gjV;
    private static final int gjW;
    private static final int gjX;

    private BaseViewHolder Kkkkkkkkkkkk(Context context0, int v) {
    }

    protected BaseViewHolder Kkkkkkkkkkkkk(Context context0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder mediaPreviewAdapter$BaseViewHolder0, int v) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback mediaPreviewAdapter$Callback0) {
        this.gjV = mediaPreviewAdapter$Callback0;
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
        return ((object0 instanceof BaseViewHolder)) && view0 == ((BaseViewHolder)object0).itemView;
    }

    public List bAf() {
    }

    public Callback bCc() {
    }

    public void bT(List list0) {
        this.gel.clear();
        this.gel.addAll(list0);
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object object0) {
    }

    protected int vA(int v) {
    }
}

