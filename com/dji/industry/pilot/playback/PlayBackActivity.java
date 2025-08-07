package com.dji.industry.pilot.playback;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.DownloadingModel;
import com.dji.industry.pilot.domain.model.Team;
import com.dji.industry.pilot.domain.model.media.FilterMode;
import com.dji.industry.pilot.domain.model.media.SortingMode;
import com.dji.industry.pilot.domain.model.media.SortingOrder;
import com.dji.industry.pilot.playback.adapters.BucketAdapter;
import com.dji.industry.pilot.playback.adapters.MediaAdapter;
import com.dji.industry.pilot.playback.view.GridSpacingItemDecoration;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonProgressDialog;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.hwangjr.rxbus.RxBus;
import com.mikepenz.iconics.IconicsDrawable;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class PlayBackActivity extends SharedMediaActivity {
    private static final String TAG;
    private static final int gbO;
    public static final String gbP;
    public static final String gbQ;
    private boolean gbR;
    private BottomSheetDialog gbS;
    private BottomSheetBehavior gbT;
    private MediaAdapter gbU;
    private GridSpacingItemDecoration gbV;
    private BucketAdapter gbW;
    private int gbX;
    private FilterMode gbY;
    private SortingMode gbZ;
    private SortingOrder gca;
    private ArrayList gcb;
    private ArrayList gcc;
    private ArrayList gcd;
    private boolean gce;
    private CompositeDisposable gcf;
    private StorageLocation gcg;
    private int gch;
    private View.OnLongClickListener gci;
    private View.OnClickListener gcj;
    TextView mPickAlbumTv;
    RecyclerView rvMedia;
    SwipeRefreshLayout swipeRefreshLayout;
    Toolbar toolbar;

    private void ED() {
    }

    private void IIl(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.byp();
    }

    private void Kkkk(View view0, int v) {
    }

    private void Mmmmmmmmm(Throwable throwable0) throws Exception {
    }

    public static Intent QQOOOO(Context context0) {
    }

    private void Www() {
    }

    private static void Wwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    private static void Wwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwww(Intent intent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackActivity playBackActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackActivity playBackActivity0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackActivity playBackActivity0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackActivity playBackActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackActivity playBackActivity0) {
    }

    static MediaAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackActivity playBackActivity0) {
        return playBackActivity0.gbU;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackActivity playBackActivity0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackActivity playBackActivity0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, FilterMode filterMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, SortingMode sortingMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackActivity playBackActivity0, List list0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackActivity playBackActivity0, Queue queue0, int v, int v1, CommonProgressDialog commonProgressDialog0, Team team0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageLocation settingsDefinitions$StorageLocation0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Queue queue0, int v, int v1, CommonProgressDialog commonProgressDialog0, int v2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Queue queue0, int v, int v1, CommonProgressDialog commonProgressDialog0, int v2, DownloadingModel downloadingModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Queue queue0, int v, int v1, CommonProgressDialog commonProgressDialog0, Team team0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Queue queue0, int v, int v1, CommonProgressDialog commonProgressDialog0, Team team0, DownloadingModel downloadingModel0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackActivity playBackActivity0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackActivity playBackActivity0, boolean z) {
    }

    private void bu(View view0) {
    }

    private void bv(View view0) {
        this.byn();
    }

    private void bw(List list0) {
    }

    private void bx(List list0) throws Exception {
    }

    private void bxP() {
    }

    private void bxR() {

        class com.dji.industry.pilot.playback.PlayBackActivity.4 implements OnClickListener {
            final PlayBackActivity gck;

            com.dji.industry.pilot.playback.PlayBackActivity.4(PlayBackActivity playBackActivity0) {
            }

            private void Vb() {
                this.gck.gda.uK(-1);
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Team team0) throws Exception {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }

            public static void lambda$m6SMfgWGdaDFuktF5lME1Ug1Pcw(com.dji.industry.pilot.playback.PlayBackActivity.4 playBackActivity$40, Team team0) {
            }

            public static void lambda$qu9ay9tBWES4WAlsiI9_ZflkdQI(com.dji.industry.pilot.playback.PlayBackActivity.4 playBackActivity$40) {
            }
        }

    }

    protected void bxS() {

        class com.dji.industry.pilot.playback.PlayBackActivity.5 implements OnClickListener {
            final PlayBackActivity gck;

            com.dji.industry.pilot.playback.PlayBackActivity.5() {
                PlayBackActivity.this = playBackActivity0;
                super();
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private void bxT() {
        this.showLoadingDialog();
        this.gcf.Wwwwwwwwwwwwwwwwwwwwwwww(this.gda.by(this.bze().getSelectedMedia()).subscribe(new -..Lambda.PlayBackActivity.V6hWwPImVaLIweF3YPsi_mW2TfY(this), new -..Lambda.PlayBackActivity.2wHw9OOHPHpSYJEA7qsYzOLnYB0(this)));
    }

    @Override  // com.dji.industry.pilot.playback.SharedMediaActivity
    public void byc() {
    }

    private int byg() {
    }

    private void byh() {
    }

    private void byi() {
    }

    private View byj() {
    }

    private void byk() {
    }

    private void byl() {
        this.gcd.clear();
        this.gcc.clear();
        this.gcb.clear();
    }

    private void bym() {
    }

    private void byn() {
    }

    @Override  // com.dji.industry.pilot.playback.SharedMediaActivity
    protected void byo() {
        this.swipeRefreshLayout.setRefreshing(true);
        super.byo();
        this.rvMedia.scrollToPosition(0);
    }

    private void byp() {

        class com.dji.industry.pilot.playback.PlayBackActivity.3 implements OnClickListener {
            final PlayBackActivity gck;
            final List gcl;

            com.dji.industry.pilot.playback.PlayBackActivity.3(PlayBackActivity playBackActivity0, List list0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private boolean byq() {
    }

    private void byr() {
    }

    private void bys() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
        return 0x7F0D024B;  // layout:playback_activity
    }

    @Override  // com.dji.industry.pilot.playback.SharedMediaActivity
    protected void kh(boolean z) {
    }

    public static void lambda$0dZeYHnEff4DHv4gPnBgM1uGE58(PlayBackActivity playBackActivity0, IconicsDrawable iconicsDrawable0, Boolean boolean0) {
    }

    public static void lambda$2wHw9OOHPHpSYJEA7qsYzOLnYB0(PlayBackActivity playBackActivity0, Throwable throwable0) {
    }

    public static void lambda$3imrql7NeB0BsO5e5c785kuOCfk(PlayBackActivity playBackActivity0, View view0) {
    }

    public static void lambda$CQEQ_Wws4OANU7ftoVzAwSjqwTQ(PlayBackActivity playBackActivity0, StorageLocation settingsDefinitions$StorageLocation0) {
    }

    public static void lambda$JqeoVltHNzSX0Oeu93lf3b76jcM(PlayBackActivity playBackActivity0, Queue queue0, int v, int v1, CommonProgressDialog commonProgressDialog0, int v2, DownloadingModel downloadingModel0) {
    }

    public static void lambda$Mjmwx9ulayCYh0G0ElV_JhZFZ4g(CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$SfjtCRP8xxuwkDqy4hBTzjBuiIE(PlayBackActivity playBackActivity0, View view0, int v) {
    }

    public static void lambda$V6hWwPImVaLIweF3YPsi_mW2TfY(PlayBackActivity playBackActivity0, List list0) {
    }

    public static void lambda$Wxg-feLt9sEwR7RGz-WZNBU4adU(CompoundButton compoundButton0, boolean z) {
        PlayBackActivity.Wwwwwwwwwwwwwwwwwww(compoundButton0, z);
    }

    public static void lambda$fUIfKpl9crUCjT8bxSENo8TRui8(PlayBackActivity playBackActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$i22Lrk8sUxblVJ7fhY3YiZhC4-w(PlayBackActivity playBackActivity0) {
    }

    public static void lambda$rb7tOiUv7Xg7Mhm0BB-MKf1pzuw(PlayBackActivity playBackActivity0, Queue queue0, int v, int v1, CommonProgressDialog commonProgressDialog0, Team team0, DownloadingModel downloadingModel0) {
    }

    public static void lambda$sz27mlVmxr3_edkap7jYE_peV4E(PlayBackActivity playBackActivity0, View view0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public final void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onAircraftConnected() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onAircraftDisconnected() {
        super.onAircraftDisconnected();
        this.bze().clearSelectedPhotos();
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    public void onClickPickAlbum() {
    }

    @Override  // com.dji.industry.pilot.playback.SharedMediaActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.isNeedStop) {
            return;
        }
        this.byh();
        this.gbZ = SortingMode.fromValue(SharedPreferencesUtil.getInt("sorting_mode", SortingMode.DATE.getValue(), false));
        this.gca = SortingOrder.fromValue(SharedPreferencesUtil.getInt("sorting_order", SortingOrder.DESCENDING.getValue(), false));
        Intent intent0 = this.getIntent();
        if(intent0 != null) {
            this.gda.uJ(CameraIndex.find(intent0.getIntExtra("play_back_camera_index", CameraIndex.CAMERA_1.value())).value());
        }
        this.kh(true);
        this.gce = true;
        RxBus.aWN().register(this);
        this.gcf = new CompositeDisposable();
    }

    @Override  // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu0) {
    }

    @Override  // com.dji.industry.pilot.playback.SharedMediaActivity
    public void onDestroy() {
    }

    public void onEventCameraModeChange(CameraMode settingsDefinitions$CameraMode0) {
    }

    public void onEventLoadFinish(Boolean boolean0) {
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
    }

    class com.dji.industry.pilot.playback.PlayBackActivity.1 implements View.OnLongClickListener {
        final PlayBackActivity gck;

        com.dji.industry.pilot.playback.PlayBackActivity.1(PlayBackActivity playBackActivity0) {
        }

        @Override  // android.view.View$OnLongClickListener
        public boolean onLongClick(View view0) {
        }
    }


    class com.dji.industry.pilot.playback.PlayBackActivity.2 implements View.OnClickListener {
        final PlayBackActivity gck;

        com.dji.industry.pilot.playback.PlayBackActivity.2(PlayBackActivity playBackActivity0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }


    class com.dji.industry.pilot.playback.PlayBackActivity.6 {
        static final int[] dpB;

        static {
        }
    }

}

