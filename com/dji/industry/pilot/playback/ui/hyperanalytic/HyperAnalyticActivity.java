package com.dji.industry.pilot.playback.ui.hyperanalytic;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.transition.ChangeBounds;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener;
import com.dji.industry.pandora.uikit.toolbar.Toolbar;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.playback.R.drawable;
import com.dji.industry.pilot.playback.R.id;
import com.dji.industry.pilot.playback.R.string;
import com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.data.model.album.FilterSortBy;
import com.dji.industry.pilot.playback.data.model.album.FilterSortOrder;
import com.dji.industry.pilot.playback.data.model.album.FilterType;
import com.dji.industry.pilot.playback.ui.BaseMediaActivity;
import com.dji.industry.pilot.playback.ui.DownloadUIDelegate;
import com.dji.industry.pilot.playback.ui.hyperanalytic.adapter.HyperMediaPreviewAdapter;
import com.dji.industry.pilot.playback.ui.photogroup.SwipeDownGestureListener;
import com.dji.industry.pilot.playback.ui.widget.BottomActionView.Callback;
import com.dji.industry.pilot.playback.ui.widget.BottomActionView;
import com.dji.industry.pilot.playback.ui.widget.LoadingStateView;
import com.dji.industry.pilot.playback.utils.PlaybackUtils;
import dji.sdk.media.SuperResInfoBean;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class HyperAnalyticActivity extends BaseMediaActivity implements View {
    private GestureDetector dDe;
    private boolean dHk;
    private ChangeBounds fGb;
    private static final String ggM;
    private static final String ggN;
    private static final int ggO;
    private static final long ggP;
    private HyperAnalyticImageView ggQ;
    private BottomActionView ggR;
    private ImageView ggS;
    private ViewPager ggT;
    private ImageView ggU;
    private ImageView ggV;
    private LoadingStateView ggW;
    private HyperMediaPreviewAdapter ggX;
    private ConstraintSet ggY;
    private boolean ggZ;
    private Presenter gha;
    private int ghb;
    private int ghc;
    private Album ghd;
    private HyperAnalyticGroupMedia ghe;
    private List ghf;
    private Disposable ghg;
    private BitmapFactory.Options ghh;
    private DownloadUIDelegate ghi;
    private Disposable ghj;
    private Disposable ghk;
    private CompositeDisposable mCompositeDisposable;
    private ConstraintLayout mRootView;
    private Toolbar mToolbar;
    private List mZoomMediaList;

    private void IIllllllll(Throwable throwable0) throws Exception {
    }

    public static Intent Kkkkkkkkkkkkkkkk(Context context0, int v) {
        Intent intent0 = new Intent(context0, HyperAnalyticActivity.class);
        intent0.putExtra("extra_album_index", v);
        return intent0;
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void R(float f) {
        this.ghi.R(f);
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void Uuuuuuuuuuu(long v) {
    }

    private void Vm() {
    }

    static BottomActionView Wwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static ImageView Wwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static TransitionSet Wwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static void Wwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static void Wwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static HyperMediaPreviewAdapter Wwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    private boolean Wwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static LoadingStateView Wwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static HyperAnalyticImageView Wwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    private Rect Wwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    static Presenter Wwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static Album Wwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static HyperAnalyticGroupMedia Wwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
        return true;
    }

    @Override  // com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
        if(this.isFinishing()) {
            return;
        }
        this.ghd = album0;
        RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghj);
        FilterSortOrder filterSortOrder0 = album0.bAm();
        FilterSortBy filterSortBy0 = album0.bAl();
        FilterType filterType0 = album0.bAk();
        if(this.ghc == -1) {
            album0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterType.PHOTO);
            album0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortBy.TIME);
            album0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder.DESC);
        }
        this.ghj = album0.bAr().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.HyperAnalyticActivity.-zgZ2SSncOBwIHm7jG0Fbq4iBnQ(this, album0, filterType0, filterSortBy0, filterSortOrder0), new -..Lambda.HyperAnalyticActivity.NLD5tI0_MteIPqAs6V2z5QBotU0(this));
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    static Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0, Media media0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CaptureItemArea hyperAnalyticImageView$CaptureItemArea0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CaptureItemArea hyperAnalyticImageView$CaptureItemArea0, List list0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
        this.hideLoadingDialog();
        ToastBox.iT(string.playback_delete_success);
        this.finish();
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SuperResInfoBean superResInfoBean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutParams constraintLayout$LayoutParams0, CaptureItemArea hyperAnalyticImageView$CaptureItemArea0) {
        TransitionSet transitionSet0 = this.bBf();
        transitionSet0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new TransitionListenerAdapter() {
            final HyperAnalyticActivity ghl;

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }
        });
        TransitionManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRootView, transitionSet0);
        constraintLayout$LayoutParams0.leftMargin = (int)hyperAnalyticImageView$CaptureItemArea0.rectF.left;
        constraintLayout$LayoutParams0.topMargin = (int)hyperAnalyticImageView$CaptureItemArea0.rectF.top;
        constraintLayout$LayoutParams0.width = (int)hyperAnalyticImageView$CaptureItemArea0.rectF.width();
        constraintLayout$LayoutParams0.height = (int)hyperAnalyticImageView$CaptureItemArea0.rectF.height();
        this.ggU.setLayoutParams(constraintLayout$LayoutParams0);
        this.ggR.Qo();
        this.bBd();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, CaptureItemArea hyperAnalyticImageView$CaptureItemArea0, Bitmap bitmap0) throws Exception {
        this.ggU.setImageBitmap(bitmap0);
        Rect rect0 = this.Wwwwwwwwwwwwwwwwwwwwwww(media0);
        LayoutParams constraintLayout$LayoutParams0 = (LayoutParams)this.ggU.getLayoutParams();
        constraintLayout$LayoutParams0.leftMargin = rect0.left;
        constraintLayout$LayoutParams0.topMargin = rect0.top;
        constraintLayout$LayoutParams0.width = rect0.width();
        constraintLayout$LayoutParams0.height = rect0.height();
        this.ggU.setVisibility(0);
        this.mToolbar.setTitle(PlaybackUtils.Uuuuuuuuuu(this.ghe.getTimeCreated()));
        this.ggZ = false;
        this.ggU.post(new -..Lambda.HyperAnalyticActivity.MyFoJtkJu7jrnIqXeUOZsENulME(this, constraintLayout$LayoutParams0, hyperAnalyticImageView$CaptureItemArea0));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, FilterType filterType0, FilterSortBy filterSortBy0, FilterSortOrder filterSortOrder0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0, Media media0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CaptureItemArea hyperAnalyticImageView$CaptureItemArea0) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.ghe.fetchSubMediaList().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HyperAnalyticActivity.xRnU8hVJvp-G0no6Pn7DRRWcuT4(this, hyperAnalyticImageView$CaptureItemArea0), -..Lambda.HyperAnalyticActivity.VSiLhBkpGPmSUYWOPgTSv4aU0y8.INSTANCE));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CaptureItemArea hyperAnalyticImageView$CaptureItemArea0, int v, Media media0, Bitmap bitmap0) throws Exception {

        class com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.7 implements Runnable {
            final HyperAnalyticActivity ghl;
            final int ghm;
            final Media ghn;
            final LayoutParams gho;

            com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.7(HyperAnalyticActivity hyperAnalyticActivity0, int v, Media media0, LayoutParams constraintLayout$LayoutParams0) {
            }

            @Override
            public void run() {
                TransitionSet transitionSet0 = HyperAnalyticActivity.Wwwwwwwwwwwww(this.ghl);
                transitionSet0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new TransitionListenerAdapter() {
                    final com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.7 ghp;

                    {
                        com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.7.this = hyperAnalyticActivity$70;
                    }

                    @Override  // androidx.transition.TransitionListenerAdapter
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(transition0);
                        com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.7.this.ghl.mToolbar.invalidateOptionsMenu();
                        com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.7.this.ghl.ggT.setCurrentItem(com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.7.this.ghm, false);
                    }

                    @Override  // androidx.transition.TransitionListenerAdapter
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
                    }
                });
                int v = 0;
                this.ghl.ggU.setVisibility(0);
                ImageView imageView0 = HyperAnalyticActivity.Wwwwwwwwwwww(this.ghl);
                if(!this.ghn.isOriginExist()) {
                    v = 8;
                }
                imageView0.setVisibility(v);
                TransitionManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghl.mRootView, transitionSet0);
                Rect rect0 = HyperAnalyticActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghl, this.ghn);
                this.gho.leftMargin = rect0.left;
                this.gho.topMargin = rect0.top;
                this.gho.width = rect0.width();
                this.gho.height = rect0.height();
                this.ghl.ggU.setLayoutParams(this.gho);
                this.ghl.mRootView.setBackgroundResource(0x106000C);
                HyperAnalyticActivity.Wwwwwwwwww(this.ghl).Qo();
                HyperAnalyticActivity.Wwwwwwwwwwwwwwww(this.ghl);
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CaptureItemArea hyperAnalyticImageView$CaptureItemArea0, List list0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticActivity hyperAnalyticActivity0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void bAT() {
        this.ghi.bAT();
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void bAU() {
    }

    private void bAX() {

        class com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.2 implements Callback {
            final HyperAnalyticActivity ghl;

            com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.2(HyperAnalyticActivity hyperAnalyticActivity0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.widget.BottomActionView$Callback
            public void Wwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.widget.BottomActionView$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.widget.BottomActionView$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.widget.BottomActionView$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
                menu0.findItem(id.action_delete).setVisible(HyperAnalyticActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghl));
            }
        }

    }

    private void bAY() {
        this.ggQ.setMinimumScaleType(3);
        this.ggQ.setMaxScale(10.0f);
        this.ggQ.setDoubleTapZoomScale(2.0f);
        this.ggQ.setOnClickListener(new -..Lambda.HyperAnalyticActivity.A3PSvdUgTHVGIg0QkOq0wAT3as0(this));
        this.ggQ.setOnStateChangedListener(new OnStateChangedListener() {
            final HyperAnalyticActivity ghl;

            @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
            public void onCenterChanged(PointF pointF0, int v) {
            }

            @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
            public void onScaleChanged(float f, int v) {
                if(((f > 1.0f)) && !HyperAnalyticActivity.Wwwwwwwwwwwwwwwwwwwwwww(this.ghl)) {
                    HyperAnalyticActivity.Wwwwwwwwwwwwwwwwwwwwww(this.ghl);
                }
            }
        });
        this.ggQ.setOnClickCaptureItemAreaListener(new -..Lambda.HyperAnalyticActivity.JgoSEAkR6nSg7neL-cl-hgsE2uM(this));
        this.ggQ.setOnPreviewImageLoadListener(new OnPreviewImageLoadListener() {
            final HyperAnalyticActivity ghl;

            @Override  // com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticImageView$OnPreviewImageLoadListener
            public void kL(String s) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticImageView$OnPreviewImageLoadListener
            public void onSuccess() {
            }
        });
        this.ggV.setVisibility(8);
        this.ggV.setOnClickListener(new -..Lambda.HyperAnalyticActivity._AteLwWk7PBoL800xCJ0uDbUi1E(this));
    }

    private void bAZ() {

        class com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.5 implements OnPageChangeListener {
            final HyperAnalyticActivity ghl;

            com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.5(HyperAnalyticActivity hyperAnalyticActivity0) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageScrollStateChanged(int v) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageScrolled(int v, float f, int v1) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageSelected(int v) {
            }
        }


        class com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.6 implements com.dji.industry.pilot.playback.ui.hyperanalytic.adapter.HyperMediaPreviewAdapter.Callback {
            final HyperAnalyticActivity ghl;

            com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.6(HyperAnalyticActivity hyperAnalyticActivity0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.hyperanalytic.adapter.HyperMediaPreviewAdapter$Callback
            public void U(float f) {
                if((HyperAnalyticActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghl)) && !HyperAnalyticActivity.Wwwwwwwwwwwwwwwwwwwwwww(this.ghl) && ((f > 1.0f))) {
                    HyperAnalyticActivity.Wwwwwwwwwwwwwwwwwwwwww(this.ghl);
                }
            }

            @Override  // com.dji.industry.pilot.playback.ui.hyperanalytic.adapter.HyperMediaPreviewAdapter$Callback
            public void Wwwwwwwwwwwwwwwwwwwww(Media media0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.hyperanalytic.adapter.HyperMediaPreviewAdapter$Callback
            public void onClickItem(Media media0) {
            }
        }

    }

    private void bBa() {
        HyperAnalyticImageView hyperAnalyticImageView0 = this.ggQ;
        if(hyperAnalyticImageView0 != null && this.ggW != null && this.ggV != null) {
            hyperAnalyticImageView0.setVisibility(0);
            this.ggQ.setImage(ImageSource.resource(drawable.bg_photo_not_exist));
            ImageView imageView0 = this.ggV;
            if(imageView0 != null) {
                imageView0.setVisibility(0);
            }
            this.ggW.setVisibility(8);
        }
    }

    private void bBb() {
    }

    private void bBc() {
    }

    private void bBd() {
    }

    private void bBe() {
    }

    private TransitionSet bBf() {
    }

    private boolean bBg() {
        return false;
    }

    private boolean bBh() {
    }

    private boolean bBi() {
        return this.ghe != null && !this.ggZ;
    }

    private void bw(android.view.View view0) {
    }

    private void bx(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void bzH() {
    }

    private void ca(List list0) throws Exception {
    }

    private boolean canDownload() {
    }

    private boolean canEdit() {
    }

    private void cb(List list0) throws Exception {
    }

    private ObservableSource cc(List list0) throws Exception {
        return this.ghe.fetchMissedMediaList();
    }

    private void cx(Boolean boolean0) throws Exception {
    }

    @Override  // android.app.Activity
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
    }

    private static void f(Throwable throwable0) throws Exception {
    }

    private static void g(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public int getLayoutId() {
    }

    private void h(Throwable throwable0) throws Exception {
    }

    private static void i(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void kl(boolean z) {
    }

    private ConstraintSet kn(boolean z) {
    }

    public static void lambda$-324AFCfu4jD4Ae4AdN3fDgAv3Q(HyperAnalyticActivity hyperAnalyticActivity0, CaptureItemArea hyperAnalyticImageView$CaptureItemArea0, int v, Media media0, Bitmap bitmap0) {
    }

    public static void lambda$-zgZ2SSncOBwIHm7jG0Fbq4iBnQ(HyperAnalyticActivity hyperAnalyticActivity0, Album album0, FilterType filterType0, FilterSortBy filterSortBy0, FilterSortOrder filterSortOrder0) {
    }

    public static void lambda$34fHF8wsYVq0XGnsWWn8tHyL2vw(HyperAnalyticActivity hyperAnalyticActivity0, Media media0, Boolean boolean0) {
    }

    public static void lambda$A3PSvdUgTHVGIg0QkOq0wAT3as0(HyperAnalyticActivity hyperAnalyticActivity0, android.view.View view0) {
    }

    public static ObservableSource lambda$BtecfJmqsO6JYrv1rztoaKuLEAg(HyperAnalyticActivity hyperAnalyticActivity0, List list0) {
    }

    public static void lambda$Cm4Aiibc1y4GRu-6kI6qgJkiAy4(Throwable throwable0) {
    }

    public static void lambda$JgoSEAkR6nSg7neL-cl-hgsE2uM(HyperAnalyticActivity hyperAnalyticActivity0, CaptureItemArea hyperAnalyticImageView$CaptureItemArea0) {
        hyperAnalyticActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hyperAnalyticImageView$CaptureItemArea0);
    }

    public static void lambda$MyFoJtkJu7jrnIqXeUOZsENulME(HyperAnalyticActivity hyperAnalyticActivity0, LayoutParams constraintLayout$LayoutParams0, CaptureItemArea hyperAnalyticImageView$CaptureItemArea0) {
    }

    public static void lambda$NLD5tI0_MteIPqAs6V2z5QBotU0(HyperAnalyticActivity hyperAnalyticActivity0, Throwable throwable0) {
    }

    public static void lambda$PROdkY6kvru_gcnxBZRLnxYLF2c(Throwable throwable0) {
    }

    public static void lambda$VSiLhBkpGPmSUYWOPgTSv4aU0y8(Throwable throwable0) {
    }

    public static void lambda$Yyoyz8eVtyDWEIVVoEGxc-z3VjE(HyperAnalyticActivity hyperAnalyticActivity0, CaptureItemArea hyperAnalyticImageView$CaptureItemArea0, List list0) {
    }

    public static void lambda$_AteLwWk7PBoL800xCJ0uDbUi1E(HyperAnalyticActivity hyperAnalyticActivity0, android.view.View view0) {
    }

    public static void lambda$atYOgimWuDtOvA7bVRp-cjPBn_I(HyperAnalyticActivity hyperAnalyticActivity0, List list0) {
    }

    public static ObservableSource lambda$b2K8ATWZe-7JIsdB8Q5pkUGSLDk(HyperAnalyticActivity hyperAnalyticActivity0, SuperResInfoBean superResInfoBean0) {
    }

    public static void lambda$cgafHouZrkAPUEK5wEuFAjvesWA(HyperAnalyticActivity hyperAnalyticActivity0, Media media0, CaptureItemArea hyperAnalyticImageView$CaptureItemArea0, Bitmap bitmap0) {
        hyperAnalyticActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(media0, hyperAnalyticImageView$CaptureItemArea0, bitmap0);
    }

    public static void lambda$g2oCLnAFFycAH-7sQe4DNXWNG-M(HyperAnalyticActivity hyperAnalyticActivity0, Throwable throwable0) {
        hyperAnalyticActivity0.IIllllllll(throwable0);
    }

    public static boolean lambda$jUvW1IA95wwWbFN5Pyu1DfpWBV8(HyperAnalyticActivity hyperAnalyticActivity0, MenuItem menuItem0) {
    }

    public static void lambda$neYA72LMMTzFHPn4BssSxeuiVBA(HyperAnalyticActivity hyperAnalyticActivity0, Boolean boolean0) {
    }

    public static void lambda$nq4ROW09SleG1jtmLIB3qqvN3yg(HyperAnalyticActivity hyperAnalyticActivity0, List list0) {
    }

    public static void lambda$xRnU8hVJvp-G0no6Pn7DRRWcuT4(HyperAnalyticActivity hyperAnalyticActivity0, CaptureItemArea hyperAnalyticImageView$CaptureItemArea0, List list0) {
        hyperAnalyticActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hyperAnalyticImageView$CaptureItemArea0, list0);
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onBackPressed() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public void onCreate(Bundle bundle0) {

        class com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.1 extends SwipeDownGestureListener {
            final HyperAnalyticActivity ghl;

            com.dji.industry.pilot.playback.ui.hyperanalytic.HyperAnalyticActivity.1(HyperAnalyticActivity hyperAnalyticActivity0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.photogroup.SwipeDownGestureListener
            public void bBj() {
                if(HyperAnalyticActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghl)) {
                    HyperAnalyticActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghl);
                }
            }
        }

    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void onDownloadFail(String s) {
    }
}

