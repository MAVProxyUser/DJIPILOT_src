package com.dji.industry.pilot.playback;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap.CompressFormat;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager.LayoutParams;
import android.view.animation.DecelerateInterpolator;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.bumptech.glide.Glide;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.domain.model.DownloadingModel;
import com.dji.industry.pilot.domain.model.Team;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.domain.model.media.SortingMode;
import com.dji.industry.pilot.pano.object.PanoramaViewerMode;
import com.dji.industry.pilot.playback.adapters.MediaPagerAdapter;
import com.dji.industry.pilot.playback.fragments.SpherePanoramaFragment.SpherePanoramaCallback;
import com.dji.industry.pilot.playback.util.ColorPalette;
import com.dji.industry.pilot.playback.view.HackyViewPager;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonAlertDialog;
import com.dji.industry.pilot.view.CommonProgressDialog.OnClosedListener;
import com.dji.industry.pilot.view.CommonProgressDialog;
import com.yalantis.ucrop.UCrop.Options;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;

public class MediaPreviewActivity extends SharedMediaActivity {
    private static final String ACTION_REVIEW;
    RelativeLayout ActivityBackground;
    private static final String gbF;
    static final String gbG;
    private boolean gbH;
    private boolean gbI;
    MediaPagerAdapter gbJ;
    HackyViewPager mViewPager;
    Toolbar toolbar;

    private void EC() {

        class com.dji.industry.pilot.playback.MediaPreviewActivity.2 implements OnPageChangeListener {
            final MediaPreviewActivity gbK;

            com.dji.industry.pilot.playback.MediaPreviewActivity.2(MediaPreviewActivity mediaPreviewActivity0) {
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


        class com.dji.industry.pilot.playback.MediaPreviewActivity.1 implements SpherePanoramaCallback {
            final MediaPreviewActivity gbK;

            com.dji.industry.pilot.playback.MediaPreviewActivity.1(MediaPreviewActivity mediaPreviewActivity0) {
            }

            @Override  // com.dji.industry.pilot.pano.object.OnViewerModeChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaViewerMode panoramaViewerMode0) {
            }

            @Override  // com.dji.industry.pilot.pano.object.OnSpherePanoramaViewClickListener
            public void onClick() {
            }
        }

    }

    private void Mmmmmmmmmm(Throwable throwable0) throws Exception {
    }

    private void Q(float f) {
        WindowManager.LayoutParams windowManager$LayoutParams0 = this.getWindow().getAttributes();
        windowManager$LayoutParams0.screenBrightness = f;
        this.getWindow().setAttributes(windowManager$LayoutParams0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadingModel downloadingModel0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator valueAnimator0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, SortingMode sortingMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity mediaPreviewActivity0, boolean z) {
    }

    private void bs(View view0) {
    }

    private void bt(View view0) {
    }

    public static boolean bu(List list0) {
    }

    private void bv(List list0) throws Exception {
    }

    private void bxN() {
    }

    private boolean bxO() {
    }

    private void bxP() {
    }

    private void bxQ() {
        this.gdc = new CommonProgressDialog(this);
        this.gdc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MediaPreviewActivity.PV8LYIrIlAZbVvlpdI9B_14uAZk(this));
        this.gdc.setProgress(0);
        this.gdc.mo("");
        this.gdc.show();
        this.addCompositeDisposable(this.gda.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bze().getCurrentMedia()).subscribe(new -..Lambda.MediaPreviewActivity.tX6W-CAFyExcwHaHoZj81fEIqPs(this)));
    }

    private void bxR() {
        if(this.bze().getCurrentMedia() == null) {
            return;
        }
        if(this.gda.byz()) {
            if(MediaPreviewActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bze().getCurrentMedia())) {
                com.dji.industry.pilot.playback.MediaPreviewActivity.3 mediaPreviewActivity$30 = new OnClickListener() {
                    final MediaPreviewActivity gbK;

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aB(boolean z) {
                    }

                    @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
                    public void aC(boolean z) {
                    }
                };
                CommonAlertDialog commonAlertDialog0 = new CommonAlertDialog(this, 0x7F120100);  // style:NoTitleDialog
                commonAlertDialog0.setTitle("Upload Files");
                commonAlertDialog0.setContent("Files will be uploaded to AWS and once uploaded will be viewable in DJI\'s FlightHub system.");
                commonAlertDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaPreviewActivity$30);
                commonAlertDialog0.Wwwwwwwwwwww(false, null);
                commonAlertDialog0.show();
                return;
            }
            ToastBox.iT(0x7F1116A6);  // string:playback_can_not_upload_file_type_error "Only image files are currently supported."
            return;
        }
        ToastBox.iT(0x7F1102EA);  // string:common_fh_not_connected "Connect to FlightHub to use this function."
    }

    protected void bxS() {
        String s;
        if(this.bze().getCurrentMedia() == null) {
            return;
        }
        CommonAlertDialog commonAlertDialog0 = new CommonAlertDialog(this, 0x7F120100);  // style:NoTitleDialog
        if(this.bze().getCurrentMedia().getMimeType().startsWith("image")) {
            s = "Deleted the chosen photos from your device?";
        }
        else {
            s = this.bze().getCurrentMedia().getMimeType().startsWith("video") ? "Deleted the chosen videos from your device?" : "Deleted selected items from device?";
        }
        commonAlertDialog0.setTitle(s);
        commonAlertDialog0.setContent("Deleted selected items from device?");
        commonAlertDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnClickListener() {
            final MediaPreviewActivity gbK;

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        });
        commonAlertDialog0.Wwwwwwwwwwww(false, null);
        commonAlertDialog0.show();
    }

    private void bxT() {
        this.showLoadingDialog();
        ArrayList arrayList0 = new ArrayList(1);
        arrayList0.add(this.bze().getCurrentMedia());
        this.addCompositeDisposable(this.gda.by(arrayList0).subscribe(new -..Lambda.MediaPreviewActivity.BRzRdkPmPuALqT4nOMRwIX5hVSU(this), new -..Lambda.MediaPreviewActivity.MA2T2QF4Z9eRVQckmLBVDRAPv4M(this)));
    }

    private Options bxU() {
        Options uCrop$Options0 = new Options();
        uCrop$Options0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap.CompressFormat.PNG);
        uCrop$Options0.EH(90);
        uCrop$Options0.EL(this.bzm());
        uCrop$Options0.EK(this.getPrimaryColor());
        uCrop$Options0.setStatusBarColor((this.bzi() ? ColorPalette.vE(this.getPrimaryColor()) : this.getPrimaryColor()));
        uCrop$Options0.setCropFrameColor(this.bzm());
        uCrop$Options0.pj(true);
        return uCrop$Options0;
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void bxV() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    protected void bxW() {
    }

    public void bxX() {
    }

    private void bxY() {
    }

    private void bxZ() {
        this.runOnUiThread(new -..Lambda.MediaPreviewActivity.avTucxnzlot8jUYBF0NzGYE4XRA(this));
    }

    private void bya() {
    }

    private void byb() {
    }

    @Override  // com.dji.industry.pilot.playback.SharedMediaActivity
    public void byc() {
    }

    private void byd() {
        this.toolbar.animate().translationY(0.0f).setInterpolator(new DecelerateInterpolator()).setDuration(0xF0L).start();
        this.gbH = false;
        this.byb();
    }

    private void bye() {
    }

    private void byf() {
        this.gda.byy();
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    private void kf(boolean z) {
        Intent intent0 = new Intent(this, PlayBackActivity.class);
        Bundle bundle0 = new Bundle();
        if(!z) {
            intent0.putExtras(bundle0);
        }
        this.startActivity(intent0);
        this.finish();
    }

    private void kg(boolean z) {

        class com.dji.industry.pilot.playback.MediaPreviewActivity.4 implements Consumer {
            final MediaPreviewActivity gbK;
            OnClosedListener gbL;

            com.dji.industry.pilot.playback.MediaPreviewActivity.4(MediaPreviewActivity mediaPreviewActivity0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadingModel downloadingModel0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadingModel downloadingModel0) throws Exception {
                if(this.gbL == null) {
                    this.gbL = new -..Lambda.MediaPreviewActivity.4.4J9AUnswrZaSpNjyx0YXxOP4jUM(this, downloadingModel0);
                }
                if(downloadingModel0.isSuccess()) {
                    this.gbK.gdb = false;
                    this.gbK.gdc.dismiss();
                    ToastBox.iT(0x7F1116D6);  // string:playback_upload_success "File uploaded successfully."
                    return;
                }
                if(!TextUtils.isEmpty(downloadingModel0.getError())) {
                    this.gbK.gdb = false;
                    this.gbK.gdc.mn(downloadingModel0.getError());
                    return;
                }
                this.gbK.gdc.setProgress(((int)(((float)downloadingModel0.apq()) * 100.0f / ((float)downloadingModel0.getTotal()))));
                this.gbK.gdc.mn((downloadingModel0.app() >> 10) + "KB/s");
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public static void lambda$4J9AUnswrZaSpNjyx0YXxOP4jUM(com.dji.industry.pilot.playback.MediaPreviewActivity.4 mediaPreviewActivity$40, DownloadingModel downloadingModel0) {
            }
        }


        class com.dji.industry.pilot.playback.MediaPreviewActivity.5 implements Function {
            final MediaPreviewActivity gbK;
            final boolean gbM;

            com.dji.industry.pilot.playback.MediaPreviewActivity.5(boolean z) {
                MediaPreviewActivity.this = mediaPreviewActivity0;
                this.gbM = z;
                super();
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Team team0) throws Exception {
                MediaPreviewActivity.this.gdc.show();
                return MediaPreviewActivity.this.gda.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPreviewActivity.this.bze().getCurrentMedia(), this.gbM, team0);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    public static void lambda$BRzRdkPmPuALqT4nOMRwIX5hVSU(MediaPreviewActivity mediaPreviewActivity0, List list0) {
        mediaPreviewActivity0.bv(list0);
    }

    public static void lambda$HdAIbQPukojJ8wo8YVbpXWDxIUQ(MediaPreviewActivity mediaPreviewActivity0) {
    }

    public static void lambda$MA2T2QF4Z9eRVQckmLBVDRAPv4M(MediaPreviewActivity mediaPreviewActivity0, Throwable throwable0) {
    }

    public static void lambda$PV8LYIrIlAZbVvlpdI9B_14uAZk(MediaPreviewActivity mediaPreviewActivity0) {
    }

    public static void lambda$avTucxnzlot8jUYBF0NzGYE4XRA(MediaPreviewActivity mediaPreviewActivity0) {
    }

    public static void lambda$kIuEAUgTYpSL69CgXcWfTiTRl0M(MediaPreviewActivity mediaPreviewActivity0, View view0) {
        mediaPreviewActivity0.bs(view0);
    }

    public static void lambda$tX6W-CAFyExcwHaHoZj81fEIqPs(MediaPreviewActivity mediaPreviewActivity0, DownloadingModel downloadingModel0) {
    }

    public static void lambda$uHQ8tpu3CAww1c4bnYVcYJMmHUk(MediaPreviewActivity mediaPreviewActivity0, ValueAnimator valueAnimator0) {
    }

    public static void lambda$xmRLcg2MNOjwto3tloXDmOY_GK8(MediaPreviewActivity mediaPreviewActivity0, View view0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onAircraftDisconnected() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // com.dji.industry.pilot.playback.SharedMediaActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.isNeedStop) {
            return;
        }
        if(bundle0 != null) {
            this.mViewPager.setLocked(bundle0.getBoolean("isLocked", false));
        }
        this.EC();
        this.bxN();
    }

    @Override  // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onLowMemory() {
        super.onLowMemory();
        Glide.Illllllllllllllllllllllll(this.getApplicationContext()).Az();
        Glide.Illllllllllllllllllllllll(this.getApplicationContext()).dJ(80);
        System.gc();
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }

    @Override  // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onRestartFlight() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onResume() {
        super.onResume();
        if(this.isNeedStop) {
            return;
        }
        this.bxN();
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void onSaveInstanceState(Bundle bundle0) {
    }

    class com.dji.industry.pilot.playback.MediaPreviewActivity.7 {
        static final int[] dpB;

        static {
        }
    }

}

