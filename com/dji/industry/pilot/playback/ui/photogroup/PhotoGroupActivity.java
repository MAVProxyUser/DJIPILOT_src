package com.dji.industry.pilot.playback.ui.photogroup;

import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory.Options;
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
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.ChangeBounds;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager;
import com.dji.industry.pandora.uikit.toolbar.Toolbar;
import com.dji.industry.pilot.playback.R.id;
import com.dji.industry.pilot.playback.R.string;
import com.dji.industry.pilot.playback.data.model.GroupMedia;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.di.Injection;
import com.dji.industry.pilot.playback.pano.object.PanoramaViewerMode;
import com.dji.industry.pilot.playback.ui.BaseMediaActivity;
import com.dji.industry.pilot.playback.ui.DownloadUIDelegate;
import com.dji.industry.pilot.playback.ui.photogroup.adapter.PhotoGroupPagerAdapter;
import com.dji.industry.pilot.playback.ui.photogroup.adapter.PhotoGroupSmallAdapter;
import com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter.SpherePanoramaViewHolder;
import com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter;
import com.dji.industry.pilot.playback.ui.widget.BottomActionView.Callback;
import com.dji.industry.pilot.playback.ui.widget.BottomActionView;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class PhotoGroupActivity extends BaseMediaActivity implements View {
    private GestureDetector dDe;
    private boolean dHk;
    private static final String ggM;
    private static final String ggN;
    private static final int ggO;
    private static final long ggP;
    private BottomActionView ggR;
    private ImageView ggS;
    private ViewPager ggT;
    private ImageView ggU;
    private ConstraintSet ggY;
    private boolean ggZ;
    private int ghb;
    private Album ghd;
    private BitmapFactory.Options ghh;
    private DownloadUIDelegate ghi;
    private Disposable ghj;
    private static final int gjk;
    private Presenter gjl;
    private RecyclerView gjm;
    private ViewPager gjn;
    private int gjo;
    private int gjp;
    private GroupMedia gjq;
    private PhotoGroupSmallAdapter gjr;
    private PhotoGroupPagerAdapter gjs;
    private MediaPreviewAdapter gjt;
    private int gju;
    private List gjv;
    private boolean gjw;
    private Transition gjx;
    private ConstraintLayout mRootView;
    private Toolbar mToolbar;

    private void R() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void R(float f) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void Uuuuuuuuuuu(long v) {
    }

    private void Vm() {
    }

    private void Wwwwwwwwwwww(Media media0) {
    }

    private Rect Wwwwwwwwwwwww(Media media0) {
        android.view.View view0 = this.gjn.findViewWithTag(media0);
        if(view0 != null) {
            int[] arr_v = new int[2];
            view0.getLocationInWindow(arr_v);
            return new Rect(arr_v[0], arr_v[1], arr_v[0] + view0.getWidth(), arr_v[1] + view0.getHeight());
        }
        return null;
    }

    static ImageView Wwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    static ViewPager Wwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    private void Wwwwwwwwwwwwww(Media media0) {
    }

    private void Wwwwwwwwwwwwwww(Media media0) {
    }

    static void Wwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    static void Wwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    private boolean Wwwwwwwwwwwwwwww(Media media0) {
    }

    static void Wwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    private boolean Wwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    static RecyclerView Wwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    static int Wwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    static PhotoGroupSmallAdapter Wwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
        return photoGroupActivity0.gjr;
    }

    private void Wwwwwwwwwwwwwwwwwwwww(Menu menu0) {
    }

    static BottomActionView Wwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
        return photoGroupActivity0.ggR;
    }

    private Rect Wwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    static Toolbar Wwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    static ViewPager Wwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    static Presenter Wwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    static Album Wwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1) {
        Intent intent0 = new Intent(context0, PhotoGroupActivity.class);
        intent0.putExtra("extra_album_index", v);
        intent0.putExtra("extra_media_index", v1);
        return intent0;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
        return false;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.kK(this.getString(string.playback_deleting));
            this.gjl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ghd, list0);
        }
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
    }

    static GroupMedia Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
        return photoGroupActivity0.gjp;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0, int v) {
        photoGroupActivity0.gjp = v;
        return v;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, LayoutParams constraintLayout$LayoutParams0) {

        class com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupActivity.7 extends TransitionListenerAdapter {
            final PhotoGroupActivity gjy;

            com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupActivity.7(PhotoGroupActivity photoGroupActivity0) {
            }

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
                super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(transition0);
                PhotoGroupActivity.Wwwwwwwwwwwwwwwwwwwwwwww(this.gjy).setVisibility(0);
                PhotoGroupActivity.Wwwwwwwwwwwww(this.gjy).setVisibility(4);
                PhotoGroupActivity.Wwwwwwwwwwwwwwwwwwwwwww(this.gjy).invalidateOptionsMenu();
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, boolean z) {
        if(z) {
            this.gjr.Wwwwwwwwwwwwwwwwww(media0);
            this.gjs.Wwwwwwwwwwwwwwwwww(media0);
            if(!this.gjv.contains(media0)) {
                this.gjv.add(media0);
            }
        }
        else {
            this.gjr.Wwwwwwwwwww(media0);
            this.gjs.Wwwwwwwwwww(media0);
            this.gjv.remove(media0);
        }
        this.gjr.notifyItemChanged(this.gjq.getSubMediaList().indexOf(media0));
        this.ggR.Qo();
        this.mToolbar.invalidateOptionsMenu();
        this.kq(true);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0, Media media0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0, int v) {
        photoGroupActivity0.gju = v;
        return v;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, LayoutParams constraintLayout$LayoutParams0) {
        TransitionSet transitionSet0 = this.bBf();
        transitionSet0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new TransitionListenerAdapter() {
            final PhotoGroupActivity gjy;

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }
        });
        this.ggT.setVisibility(4);
        this.gjn.setVisibility(0);
        this.gjm.setVisibility(0);
        this.ggU.setVisibility(0);
        this.ggS.setVisibility(8);
        Rect rect0 = this.Wwwwwwwwwwwww(media0);
        TransitionManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRootView, transitionSet0);
        constraintLayout$LayoutParams0.leftMargin = rect0.left;
        constraintLayout$LayoutParams0.topMargin = rect0.top;
        constraintLayout$LayoutParams0.width = rect0.width();
        constraintLayout$LayoutParams0.height = rect0.height();
        this.ggU.setLayoutParams(constraintLayout$LayoutParams0);
        this.mRootView.setBackgroundResource(0x106000B);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0, Media media0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0, List list0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupActivity photoGroupActivity0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void bAT() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void bAU() {
    }

    private void bAX() {

        class com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupActivity.2 implements Callback {
            final PhotoGroupActivity gjy;

            com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupActivity.2(PhotoGroupActivity photoGroupActivity0) {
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

    private void bAZ() {

        class com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupActivity.6 implements OnPageChangeListener {
            final PhotoGroupActivity gjy;

            com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupActivity.6(PhotoGroupActivity photoGroupActivity0) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageScrollStateChanged(int v) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageScrolled(int v, float f, int v1) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageSelected(int v) {
                if(PhotoGroupActivity.Wwwwwwwwwwwwww(this.gjy).getCurrentItem() != v) {
                    PhotoGroupActivity.Wwwwwwwwwwwwww(this.gjy).setCurrentItem(v, false);
                }
            }
        }


        class com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupActivity.5 implements com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter.Callback {
            final PhotoGroupActivity gjy;

            com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupActivity.5(PhotoGroupActivity photoGroupActivity0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$Callback
            public void U(float f) {
                if((PhotoGroupActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gjy)) && !this.gjy.dHk && ((f > 1.0f))) {
                    PhotoGroupActivity.Wwwwwwwwwwwwwww(this.gjy);
                }
            }

            @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$Callback
            public void Wwwwwwwwwwwwwwwwwwwww(Media media0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaViewHolder mediaPreviewAdapter$SpherePanoramaViewHolder0, PanoramaViewerMode panoramaViewerMode0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.preview.adapter.MediaPreviewAdapter$Callback
            public void onClickItem(Media media0) {
                if(this.gjy.dHk) {
                    PhotoGroupActivity.Wwwwwwwwwwwwwwww(this.gjy);
                    return;
                }
                PhotoGroupActivity.Wwwwwwwwwwwwwww(this.gjy);
            }
        }

    }

    private void bBL() {
    }

    private void bBU() {
    }

    private void bBV() {

        class com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupActivity.4 implements OnPageChangeListener {
            final PhotoGroupActivity gjy;

            com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupActivity.4(PhotoGroupActivity photoGroupActivity0) {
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


        class com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupActivity.3 implements com.dji.industry.pilot.playback.ui.photogroup.adapter.PhotoGroupPagerAdapter.Callback {
            final PhotoGroupActivity gjy;

            com.dji.industry.pilot.playback.ui.photogroup.PhotoGroupActivity.3(PhotoGroupActivity photoGroupActivity0) {
            }

            @Override  // com.dji.industry.pilot.playback.ui.photogroup.adapter.PhotoGroupPagerAdapter$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, boolean z) {
                this.gjy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(media0, z);
            }

            @Override  // com.dji.industry.pilot.playback.ui.photogroup.adapter.PhotoGroupPagerAdapter$Callback
            public void onClickItem(Media media0) {
            }
        }

    }

    private boolean bBW() {
    }

    private void bBb() {
    }

    private void bBc() {
    }

    private void bBd() {
    }

    private TransitionSet bBf() {
    }

    private boolean bBg() {
    }

    private boolean bBh() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void bzH() {
    }

    private boolean canDownload() {
    }

    private boolean canEdit() {
    }

    private void cf(List list0) {
    }

    @Override  // android.app.Activity
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void kl(boolean z) {
    }

    private ConstraintSet kn(boolean z) {
        if(this.ggY == null) {
            this.ggY = new ConstraintSet();
        }
        this.ggY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRootView);
        if(z) {
            this.ggY.clear(id.toolbar, 3);
            this.ggY.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(id.toolbar, 4, 0, 3);
            if(this.gjv.size() > 0) {
                this.ggY.clear(id.bottom_action, 4);
                this.ggY.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(id.bottom_action, 3, 0, 4);
                return this.ggY;
            }
        }
        else {
            this.ggY.clear(id.toolbar, 4);
            this.ggY.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(id.toolbar, 3, 0, 3);
            if(this.gjv.size() > 0) {
                this.ggY.clear(id.bottom_action, 3);
                this.ggY.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(id.bottom_action, 4, 0, 4);
            }
        }
        return this.ggY;
    }

    private void kq(boolean z) {
    }

    private ConstraintSet kr(boolean z) {
    }

    public static boolean lambda$9-7jnqy6kNkLc6rTJT6jVGVcIAk(PhotoGroupActivity photoGroupActivity0, MenuItem menuItem0) {
    }

    public static void lambda$9nlIQDS6cTHYgnDk_VzpBoQblxk(PhotoGroupActivity photoGroupActivity0, Media media0, LayoutParams constraintLayout$LayoutParams0) {
    }

    public static void lambda$AwSZ-5Lu8nD-gDWs7Q0jOr0DUhs(PhotoGroupActivity photoGroupActivity0, Media media0) {
    }

    public static void lambda$N0QHa_NoEsS9CVYj7OIBZZS_HVo(PhotoGroupActivity photoGroupActivity0, List list0, Boolean boolean0) {
    }

    public static void lambda$R_vIqI982MzewjecZs6efUIv8bQ(PhotoGroupActivity photoGroupActivity0, Album album0) {
    }

    public static void lambda$UztuYurAEyEW7ze1YuUcFPZ30GA(PhotoGroupActivity photoGroupActivity0, Media media0, LayoutParams constraintLayout$LayoutParams0) {
    }

    public static void lambda$YeXPEnjN1eX1y0owH1Dm3njsVMM(PhotoGroupActivity photoGroupActivity0, Menu menu0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onBackPressed() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.isNeedStop) {
            return;
        }
        this.mRootView = (ConstraintLayout)this.findViewById(id.root_view);
        this.mToolbar = (Toolbar)this.findViewById(id.toolbar);
        this.gjm = (RecyclerView)this.findViewById(id.small_recycler_view);
        this.gjn = (ViewPager)this.findViewById(id.view_pager);
        this.ggR = (BottomActionView)this.findViewById(id.bottom_action);
        this.ggT = (ViewPager)this.findViewById(id.view_pager_fullscreen);
        this.ggU = (ImageView)this.findViewById(id.transition_iv);
        this.ggS = (ImageView)this.findViewById(id.top_left_iv);
        this.gjx = new ChangeBounds();
        this.gjx.setInterpolator(new FastOutSlowInInterpolator()).setDuration(200L);
        Intent intent0 = this.getIntent();
        if(intent0 != null) {
            this.ghb = intent0.getIntExtra("extra_album_index", 0);
            this.gjo = intent0.getIntExtra("extra_media_index", 0);
        }
        this.Vm();
        this.bAX();
        this.gjl = Injection.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getApplicationContext(), this);
        this.gjl.onStart();
        this.gjl.uJ(this.ghb);
        this.ghi = new DownloadUIDelegate(this, this.gjl);
        this.dDe = new GestureDetector(this, new SwipeDownGestureListener() {
            final PhotoGroupActivity gjy;

            @Override  // com.dji.industry.pilot.playback.ui.photogroup.SwipeDownGestureListener
            public void bBj() {
            }
        });
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$MediaControlView
    public void onDownloadFail(String s) {
        this.ghi.onDownloadFail(s);
    }

    private void selectAll() {
    }
}

