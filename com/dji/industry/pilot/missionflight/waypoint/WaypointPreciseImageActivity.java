package com.dji.industry.pilot.missionflight.waypoint;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.OnClick;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.SimpleClickListener;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.data.cache.converter.PreciseShotInfo;
import com.dji.industry.pilot.missionflight.waypoint.precise.PreciseCropView;
import com.dji.industry.pilot.missionflight.waypoint.precise.PreciseImageAdapter;
import com.dji.industry.pilot.missionflight.waypoint.precise.PreciseImageModel;
import com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMediaDownloader.DownloadListener;
import com.dji.industry.pilot.missionflight.waypoint.precise.PreciseZoomImageView;
import com.google.gson.reflect.TypeToken;
import dji.common.error.DJIError;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class WaypointPreciseImageActivity extends AppActivity {
    private CompositeDisposable cCd;
    PreciseZoomImageView contentImage;
    PreciseCropView contentImageCrop;
    RecyclerView contentImageList;
    ImageView contentSaveBtn;
    RelativeLayout contentSwitchBtnLayout;
    ImageView contentSwitchLeftBtn;
    ImageView contentSwitchRightBtn;
    public static final String fQt;
    public static final String fQu;
    private List fQv;
    private PreciseImageAdapter fQw;
    private boolean fQx;
    ImageView titleBackBtn;
    TextView titleImageIndex;
    TextView titleImageTag;
    View titleLayout;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, float f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPreciseImageActivity waypointPreciseImageActivity0, int v) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseImageModel preciseImageModel0) throws Exception {
    }

    static PreciseImageAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPreciseImageActivity waypointPreciseImageActivity0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseImageModel preciseImageModel0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPreciseImageActivity waypointPreciseImageActivity0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseImageModel preciseImageModel0, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointPreciseImageActivity.5 implements DownloadListener {
            final ObservableEmitter dcB;
            final PreciseImageModel fQA;
            final WaypointPreciseImageActivity fQy;

            com.dji.industry.pilot.missionflight.waypoint.WaypointPreciseImageActivity.5(WaypointPreciseImageActivity waypointPreciseImageActivity0, PreciseImageModel preciseImageModel0, ObservableEmitter observableEmitter0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMediaDownloader$DownloadListener
            public void Wwwwwwwwwwwwwwwwww(DJIError dJIError0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMediaDownloader$DownloadListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseShotInfo preciseShotInfo0) {
            }
        }

    }

    private void bsY() {
    }

    private List bsZ() {
    }

    private void bta() {
    }

    private void cd(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    public static void lambda$FpX1E10E1Y2ft_DxHiekcJovHjA(WaypointPreciseImageActivity waypointPreciseImageActivity0, PreciseImageModel preciseImageModel0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$MyPHm6WLH1RasisttHx3xNpcJ5I(WaypointPreciseImageActivity waypointPreciseImageActivity0) {
        waypointPreciseImageActivity0.bta();
    }

    public static ObservableSource lambda$NUNhEjCuB35I9ywxVNKnbWb3XB0(WaypointPreciseImageActivity waypointPreciseImageActivity0, PreciseImageModel preciseImageModel0) {
    }

    public static boolean lambda$TKG9271nQMhzs8yEy1jw5IXEWt8(PreciseImageModel preciseImageModel0) {
    }

    public static void lambda$hfIg2E7F-nt42ktE6KlG-hx-rUk(WaypointPreciseImageActivity waypointPreciseImageActivity0, Object object0) {
    }

    public static void lambda$sOjDYv1FyYrps3LzSZ2_vBcRx_E(WaypointPreciseImageActivity waypointPreciseImageActivity0, Matrix matrix0) {
    }

    public static void lambda$xNJlGwm-Hw-qNKsVujKcEh6EOSU(WaypointPreciseImageActivity waypointPreciseImageActivity0, RectF rectF0, float f) {
    }

    public void onBack() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointPreciseImageActivity.1 extends TypeToken {
            final WaypointPreciseImageActivity fQy;

            com.dji.industry.pilot.missionflight.waypoint.WaypointPreciseImageActivity.1(WaypointPreciseImageActivity waypointPreciseImageActivity0) {
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.WaypointPreciseImageActivity.2 extends SimpleClickListener {
            final WaypointPreciseImageActivity fQy;

            com.dji.industry.pilot.missionflight.waypoint.WaypointPreciseImageActivity.2(WaypointPreciseImageActivity waypointPreciseImageActivity0) {
            }

            @Override  // com.chad.library.adapter.base.listener.SimpleClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
            }

            @Override  // com.chad.library.adapter.base.listener.SimpleClickListener
            public void onItemChildLongClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
            }

            @Override  // com.chad.library.adapter.base.listener.SimpleClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
            }

            @Override  // com.chad.library.adapter.base.listener.SimpleClickListener
            public void onItemLongClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    private void onItemSelect(int v) {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointPreciseImageActivity.3 implements RequestListener {
            final WaypointPreciseImageActivity fQy;

            com.dji.industry.pilot.missionflight.waypoint.WaypointPreciseImageActivity.3(WaypointPreciseImageActivity waypointPreciseImageActivity0) {
            }

            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GlideDrawable glideDrawable0, String s, Target target0, boolean z, boolean z1) {
            }

            @Override  // com.bumptech.glide.request.RequestListener
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0, Object object0, Target target0, boolean z) {
            }

            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0, String s, Target target0, boolean z) {
            }

            @Override  // com.bumptech.glide.request.RequestListener
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Target target0, boolean z, boolean z1) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((GlideDrawable)object0), ((String)object1), target0, z, z1);
            }
        }

    }

    public void onLoadNextImage() {
    }

    @OnClick({0x7F0A02DC})  // id:content_switch_left_btn
    public void onLoadPreImage() {
        this.onItemSelect(this.fQw.getSelectPosition() - 1);
    }

    public void onSave() {
    }

    public void onSwitchFullScreen() {
    }

    private void tD(int v) {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointPreciseImageActivity.4 implements DownloadListener {
            final WaypointPreciseImageActivity fQy;
            final PreciseImageModel fQz;
            final int val$position;

            com.dji.industry.pilot.missionflight.waypoint.WaypointPreciseImageActivity.4(WaypointPreciseImageActivity waypointPreciseImageActivity0, PreciseImageModel preciseImageModel0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMediaDownloader$DownloadListener
            public void Wwwwwwwwwwwwwwwwww(DJIError dJIError0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseImageModel preciseImageModel0, PreciseShotInfo preciseShotInfo0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMediaDownloader$DownloadListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseShotInfo preciseShotInfo0) {
                AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.WaypointPreciseImageActivity.4.EpJBKAk_n8wzKNkCpDuvijZMW4M(this, this.fQz, preciseShotInfo0, this.val$position));
            }

            public static void lambda$0dk8IBwjtryDHjgKM7IY9N7jpHs(com.dji.industry.pilot.missionflight.waypoint.WaypointPreciseImageActivity.4 waypointPreciseImageActivity$40, int v) {
            }

            private void tE(int v) {
            }
        }

    }
}

