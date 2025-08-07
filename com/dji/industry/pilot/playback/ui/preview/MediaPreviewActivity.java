package com.dji.industry.pilot.playback.ui.preview;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager;
import com.dji.industry.pandora.uikit.toolbar.Toolbar;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.playback.R.id;
import com.dji.industry.pilot.playback.R.string;
import com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.PhotoPanoramaMode;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.pano.object.PanoramaViewerMode;
import com.dji.industry.pilot.playback.ui.BaseMediaActivity;
import com.dji.industry.pilot.playback.ui.DownloadUIDelegate;
import com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter.Callback;
import com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter.SpherePanoramaViewHolder;
import com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter;
import com.dji.industry.pilot.playback.ui.video.VideoPlayActivity;
import com.dji.industry.pilot.playback.ui.widget.BottomActionView;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.List;

public class MediaPreviewActivity extends BaseMediaActivity implements OnPageChangeListener, View, Callback {
    private ViewPager cii;
    private boolean dHk;
    private ChangeBounds fGb;
    private static final String ggM;
    private static final String ggN;
    private static final int ggO;
    private BottomActionView ggR;
    private ImageView ggS;
    private ConstraintSet ggY;
    private int ghb;
    private Album ghd;
    private DownloadUIDelegate ghi;
    private Disposable ghj;
    private TextView gjL;
    private ProgressBar gjM;
    private Drawable gjN;
    private Presenter gjO;
    private int gjP;
    private Media gjQ;
    private WeakReference gjR;
    private Disposable gjS;
    private MediaPreviewAdapter gjt;
    private CompositeDisposable mCompositeDisposable;
    private ConstraintLayout mRootView;
    private Toolbar mToolbar;

    public MediaPreviewActivity() {
        this.mCompositeDisposable = new CompositeDisposable();
        this.gjR = null;
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void R(float f) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$Callback
    public void U(float f) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void Uuuuuuuuuuu(long v) {
    }

    private void Vm() {
    }

    private void W(android.view.View view0) {
    }

    private boolean Wwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$Callback
    public void Wwwwwwwwwwwwwwwwwwwww(Media media0) {
        if((media0.getDurationInSeconds() < 1.0f)) {
            ToastBox.iT(string.playback_video_too_short);
            return;
        }
        if(!this.gjO.byF()) {
            ToastBox.iU(string.playback_play_video_unsupported);
            return;
        }
        Intent intent0 = VideoPlayActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.ghb, this.ghd.bAf().indexOf(media0));
        intent0.setFlags(0x10000);
        this.startActivity(intent0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
    }

    static Album Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
        return mediaPreviewActivity0.ghd;
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
    }

    static Media Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
        return mediaPreviewActivity0.gjQ;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.preview.MediaPreviewContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, Boolean boolean0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0, Media media0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$Callback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaViewHolder mediaPreviewAdapter$SpherePanoramaViewHolder0, PanoramaViewerMode panoramaViewerMode0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void bAT() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void bAU() {
        this.hideLoadingDialog();
        ToastBox.iT(string.playback_star_not_delete_title);
    }

    private void bAX() {

        class com.dji.industry.pilot.playback.ui.preview.MediaPreviewActivity.1 implements com.dji.industry.pilot.playback.ui.widget.BottomActionView.Callback {
            final MediaPreviewActivity gjT;

            com.dji.industry.pilot.playback.ui.preview.MediaPreviewActivity.1(MediaPreviewActivity mediaPreviewActivity0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.widget.BottomActionView$Callback
            public void Wwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.widget.BottomActionView$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.widget.BottomActionView$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
                menu0.findItem(id.action_edit).setVisible(MediaPreviewActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gjT));
                menu0.findItem(id.action_download).setVisible(MediaPreviewActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gjT));
                menu0.findItem(id.action_upload).setVisible(MediaPreviewActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gjT));
                menu0.findItem(id.action_share).setVisible(MediaPreviewActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gjT));
            }

            @Override  // com.dji.industry.pilot.playback.ui.widget.BottomActionView$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
            }

            private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Button button0, HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, Observable observable0, List list0) throws Exception {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, Button button0, List list0) throws Exception {
            }

            private void bB(android.view.View view0) {
            }

            public static void lambda$LxbYDFuAcfgoJtRSjVOk4_w2_Rg(com.dji.industry.pilot.playback.ui.preview.MediaPreviewActivity.1 mediaPreviewActivity$10, HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, Button button0, List list0) {
            }

            public static void lambda$aDYa9_bFWnbub5olhp1CMOO6a-4(com.dji.industry.pilot.playback.ui.preview.MediaPreviewActivity.1 mediaPreviewActivity$10, android.view.View view0) {
            }

            public static ObservableSource lambda$yGmfIBRMigvRqvDof5YiEnHiUr4(com.dji.industry.pilot.playback.ui.preview.MediaPreviewActivity.1 mediaPreviewActivity$10, Button button0, HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, Observable observable0, List list0) {
                return mediaPreviewActivity$10.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(button0, hyperAnalyticGroupMedia0, observable0, list0);
            }
        }

    }

    private void bBb() {
    }

    private void bBc() {
        this.dHk = false;
        TransitionManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRootView, this.fGb);
        this.kn(false).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRootView);
        this.bBd();
    }

    private void bBd() {
    }

    private boolean bBg() {
    }

    private boolean bBh() {
        Album album0 = this.ghd;
        if(album0 != null) {
            Media media0 = (Media)album0.bAf().get(this.gjP);
            return (media0.isImage()) && media0.getPhotoPanoramaMode() != PhotoPanoramaMode.PANORAMA_MODE_SPHERE;
        }
        return false;
    }

    private boolean bCb() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void bzH() {
        this.ghi.bzH();
    }

    private void cB(Boolean boolean0) throws Exception {
    }

    private boolean canDownload() {
    }

    private boolean canEdit() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void kl(boolean z) {
    }

    private ConstraintSet kn(boolean z) {
    }

    public static void lambda$0Sh_aMz3nsLROgqtGBVfb06qYKw(MediaPreviewActivity mediaPreviewActivity0, Boolean boolean0) {
    }

    public static void lambda$3_oavY3U6fqqk4sOF_TJb4LjkZI(MediaPreviewActivity mediaPreviewActivity0, android.view.View view0) {
    }

    public static void lambda$WIHwkbmGD1NLRw7DMgR7EYaRGME(MediaPreviewActivity mediaPreviewActivity0, Album album0) {
    }

    public static boolean lambda$Wdw5vTKolnvv6Q5ifTy8AsuKHuo(MediaPreviewActivity mediaPreviewActivity0, MenuItem menuItem0) {
    }

    public static void lambda$XImBMtLLINoTUZTTrUhqA7PlyOo(MediaPreviewActivity mediaPreviewActivity0, Album album0) {
        mediaPreviewActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwww(album0);
    }

    public static void lambda$Y0VG7qjgQXp_-G0T77MiSRrdhSg(MediaPreviewActivity mediaPreviewActivity0, Media media0, Boolean boolean0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onBackPressed() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$Callback
    public void onClickItem(Media media0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void onDownloadFail(String s) {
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

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public void onResume() {
    }
}

