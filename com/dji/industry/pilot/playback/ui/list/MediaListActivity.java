package com.dji.industry.pilot.playback.ui.list;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ScaleDrawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.ActionMode.Callback;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.dji.industry.pandora.uikit.dialog.FilterPopupWindow.FilterGroup;
import com.dji.industry.pandora.uikit.dialog.FilterPopupWindow.FilterItem;
import com.dji.industry.pandora.uikit.toolbar.Toolbar;
import com.dji.industry.pandora.uikit.topaction.ListTopSheetView;
import com.dji.industry.pandora.uikit.topaction.TopSheetView;
import com.dji.industry.pilot.playback.R.drawable;
import com.dji.industry.pilot.playback.R.layout;
import com.dji.industry.pilot.playback.R.string;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.ui.BaseMediaActivity;
import com.dji.industry.pilot.playback.ui.DownloadUIDelegate;
import com.dji.industry.pilot.playback.ui.list.adapter.TopSheetAdapter;
import com.dji.industry.pilot.playback.ui.widget.BottomActionView.Callback;
import com.dji.industry.pilot.playback.ui.widget.BottomActionView;
import com.dji.industry.pilot.playback.ui.widget.LoadingStateView.State;
import com.dji.industry.pilot.playback.ui.widget.LoadingStateView;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;

public class MediaListActivity extends BaseMediaActivity implements View {
    private ActionMode cnb;
    private CompositeDisposable csJ;
    private Vibrator faD;
    private int fcY;
    private BottomActionView ggR;
    private LoadingStateView ggW;
    private ConstraintSet ggY;
    private Album ghd;
    private DownloadUIDelegate ghi;
    private static final String gib;
    private static final int gic;
    private MediaListView gid;
    private ListTopSheetView gie;
    private Presenter gif;
    private List gig;
    private boolean gih;
    private TopSheetAdapter gii;
    private ScaleDrawable gij;
    private ScaleDrawable gik;
    private boolean gil;
    private boolean gim;
    private static final int gin;
    private static final int gio;
    private static final int gip;
    private Disposable giq;
    private ConstraintLayout mRootView;
    private Toolbar mToolbar;

    public static Intent Kkkkkkkkkkkkkkkk(Context context0, int v) {
        Intent intent0 = new Intent(context0, MediaListActivity.class);
        intent0.putExtra("extra_camera_index", v);
        return intent0;
    }

    public static Intent QQOOOO(Context context0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void R(float f) {
        this.ghi.R(f);
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void Uuuuuuuuuuu(long v) {
    }

    private void Wwwwwwwwwwwwwwwwwww(Media media0) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
    }

    static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwww(MediaListActivity mediaListActivity0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListActivity mediaListActivity0) {
        return mediaListActivity0.canDownload();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListActivity mediaListActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListActivity mediaListActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListActivity mediaListActivity0) {
    }

    static BottomActionView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListActivity mediaListActivity0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
    }

    static Album Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListActivity mediaListActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TopSheetView topSheetView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListActivity mediaListActivity0) {
        mediaListActivity0.bBt();
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
    }

    static ActionMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListActivity mediaListActivity0, ActionMode actionMode0) {
    }

    static MediaListView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListActivity mediaListActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterGroup filterPopupWindow$FilterGroup0, FilterItem filterPopupWindow$FilterItem0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterGroup filterPopupWindow$FilterGroup0, int[] arr_v, int[] arr_v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TopSheetView topSheetView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, boolean z) {
        ActionMode actionMode0 = this.cnb;
        if(actionMode0 != null) {
            Object[] arr_object = {this.gid.getSelectedItems().size()};
            actionMode0.setTitle(this.getString(string.playback_selected_items, arr_object));
            int v = this.gid.getSelectedItems().isEmpty() ^ 1;
            if(v != this.gih) {
                this.gih = v;
            }
            this.ggR.Qo();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, Throwable throwable0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListActivity mediaListActivity0, List list0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListActivity mediaListActivity0, boolean z) {
    }

    private void bA(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void bAT() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void bAU() {
    }

    private void bAX() {

        class com.dji.industry.pilot.playback.ui.list.MediaListActivity.2 implements Callback {
            final MediaListActivity gir;

            com.dji.industry.pilot.playback.ui.list.MediaListActivity.2(MediaListActivity mediaListActivity0) {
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
            }
        }

    }

    private boolean bBh() {
        Iterator iterator0 = this.gid.getSelectedItems().iterator();
        int v = 1;
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(!((Media)object0).isVideo()) {
                continue;
            }
            v = 0;
        }
        return v != 0 && (this.gih);
    }

    private boolean bBi() {
    }

    private void bBs() {

        class com.dji.industry.pilot.playback.ui.list.MediaListActivity.1 implements ActionMode.Callback {
            final MediaListActivity gir;

            com.dji.industry.pilot.playback.ui.list.MediaListActivity.1(MediaListActivity mediaListActivity0) {
            }

            @Override  // android.view.ActionMode$Callback
            public boolean onActionItemClicked(ActionMode actionMode0, MenuItem menuItem0) {
            }

            @Override  // android.view.ActionMode$Callback
            public boolean onCreateActionMode(ActionMode actionMode0, Menu menu0) {
            }

            @Override  // android.view.ActionMode$Callback
            public void onDestroyActionMode(ActionMode actionMode0) {
            }

            @Override  // android.view.ActionMode$Callback
            public boolean onPrepareActionMode(ActionMode actionMode0, Menu menu0) {
            }
        }

    }

    private void bBt() {
    }

    private void bBu() {
    }

    private void bBv() {
    }

    private void bBw() {
    }

    private void bBx() {
    }

    private void bBy() {
    }

    private void bz(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void bzH() {
        this.ghi.bzH();
        ActionMode actionMode0 = this.cnb;
        if(actionMode0 != null) {
            actionMode0.finish();
        }
    }

    private boolean canDownload() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$View
    public void ce(List list0) {
    }

    private void cf(List list0) {
    }

    @Override  // android.app.Activity
    public void finish() {
        Presenter mediaListContract$Presenter0 = this.gif;
        if(mediaListContract$Presenter0 != null) {
            mediaListContract$Presenter0.onStop();
            this.gif = null;
        }
        super.finish();
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public int getLayoutId() {
        return layout.activity_media_list;
    }

    private void initView() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.MediaListContract$View
    public void kM(String s) {
        this.gim = false;
        this.gid.setIsDataLoading(false);
        this.ggW.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State.ERROR, s, drawable.playback_ic_no_sdcard);
    }

    public void kN(String s) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void kl(boolean z) {
    }

    public static void lambda$167c8AOOZWf_vm6is_b32M78KC8(MediaListActivity mediaListActivity0, Album album0, Throwable throwable0) {
    }

    public static void lambda$2QAYC9ZeCPkpvPJ-eYZ-8ALtE9U(MediaListActivity mediaListActivity0, Media media0) {
    }

    public static void lambda$3P4KT03M1Z8kVkJb8M84i9cNsxQ(MediaListActivity mediaListActivity0, List list0, Boolean boolean0) {
    }

    public static void lambda$6JO3VFHFMuUvREYkfDJdHvXmuHI(MediaListActivity mediaListActivity0, Album album0) {
    }

    public static void lambda$8v2PxXLQdfh1fKn0LRoMCnVg41w(MediaListActivity mediaListActivity0, Media media0, boolean z) {
    }

    public static void lambda$B-LYcorEpDwkRBBxmVGk1u-4g3g(MediaListActivity mediaListActivity0, Media media0) {
    }

    public static void lambda$BGb5FAubpH1FQttV6VZczVEq0FY(MediaListActivity mediaListActivity0, android.view.View view0) {
    }

    public static void lambda$DFjGPfv4UMEaj62btLBa84_ULHU(MediaListActivity mediaListActivity0, FilterGroup filterPopupWindow$FilterGroup0, FilterItem filterPopupWindow$FilterItem0) {
    }

    public static void lambda$G6mlpWxAhti0RuYlu2RcLf7s3n8(MediaListActivity mediaListActivity0, TopSheetView topSheetView0) {
    }

    public static void lambda$QMg2c68BRILI2ZanCY380Il0MAc(MediaListActivity mediaListActivity0, android.view.View view0) {
    }

    public static void lambda$QybvhB9l_UOOPGB474UySMPSZBU(MediaListActivity mediaListActivity0) {
    }

    public static void lambda$UkfVypm3_1IXoD_VwocehPLe91s(MediaListActivity mediaListActivity0, Album album0) {
    }

    public static void lambda$qYuFTQbU2BtFpcXq_2ZP3XBSY50(MediaListActivity mediaListActivity0, Menu menu0) {
        mediaListActivity0.Wwwwwwwwwwwwwwwwwwwwww(menu0);
    }

    public static void lambda$vQO61dR9C9b3SGzWioQ1ePI0p-4(MediaListActivity mediaListActivity0, TopSheetView topSheetView0) {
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

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public void onResume() {
        super.onResume();
        this.gid.notifyDataSetChanged();
        this.bBv();
    }
}

