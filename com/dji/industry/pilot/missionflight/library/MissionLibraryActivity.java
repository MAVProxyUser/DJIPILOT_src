package com.dji.industry.pilot.missionflight.library;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.MessageQueue.IdleHandler;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import butterknife.OnClick;
import com.codekidlabs.storagechooser.StorageChooser.Builder;
import com.codekidlabs.storagechooser.StorageChooser;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcControlFlightListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.gdpr.PrivacyAuthManager.PrivacyRequestType;
import com.dji.industry.pilot.gdpr.PrivacyAuthManager;
import com.dji.industry.pilot.gdpr.PrivacyDataType;
import com.dji.industry.pilot.missionflight.library.adapter.MissionListPagerAdapter;
import com.dji.industry.pilot.missionflight.library.widget.FilterMissionPopup;
import com.dji.industry.pilot.missionflight.library.widget.MissionCreateTypePopup.OnClickListener;
import com.dji.industry.pilot.missionflight.library.widget.MissionCreateTypePopup.Source;
import com.dji.industry.pilot.missionflight.library.widget.MissionListSearchPanel.OnKeywordsChangeListener;
import com.dji.industry.pilot.missionflight.library.widget.MissionListSearchPanel;
import com.dji.industry.pilot.missionflight.library.widget.SelectBottomView.OnSelectBottomViewClickListener;
import com.dji.industry.pilot.missionflight.library.widget.SelectBottomView;
import com.dji.industry.pilot.missionflight.library.widget.SelectTopView.OnSelectTopViewClickListener;
import com.dji.industry.pilot.missionflight.library.widget.SelectTopView;
import com.dji.industry.pilot.missionflight.library.widget.WaypointCreateTypePopup;
import com.dji.industry.pilot.missionflight.utils.kml.ExportNameListView;
import com.dji.industry.pilot.missionflight.utils.kml.KMLUtil;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDialogUtil.DialogCompletionCallback;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionViewPager;
import com.dji.industry.pilot.utils.MissionReportInnerUtil;
import com.google.android.material.tabs.TabLayout.Tab;
import com.google.android.material.tabs.TabLayout.ViewPagerOnTabSelectedListener;
import com.google.android.material.tabs.TabLayout;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import java.util.List;

public class MissionLibraryActivity extends AppActivity implements MultiRcControlFlightListener, View, OnKeywordsChangeListener, OnSelectBottomViewClickListener, OnSelectTopViewClickListener {
    private static long eQz;
    private final List fyA;
    private final List fyB;
    private boolean fyC;
    private ExportNameListView fyD;
    private StorageChooser fyE;
    private FilterMissionPopup fyF;
    private WaypointCreateTypePopup fyG;
    private String fyH;
    private boolean fyI;
    private OnClickListener fyJ;
    Presenter fyr;
    public static final int fys;
    public static final int fyt;
    private MissionListSearchPanel fyu;
    private MissionListPagerAdapter fyv;
    private boolean fyw;
    private boolean fyx;
    private List fyy;
    private List fyz;
    ImageView mFilterBtn;
    ImageView mSearchBtn;
    ViewStub mSearchStub;
    SelectBottomView mSelectBottomView;
    TextView mSelectBtn;
    SelectTopView mSelectTopView;
    TabLayout mTabLayout;
    ConstraintLayout mToolBar;
    MissionViewPager mViewPager;

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$View
    public void A(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$View
    public void B(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$View
    public void C(List list0) {
    }

    private void ED() {
    }

    private void F(int v, int v1) {
        this.fyr.G(v, v1);
    }

    public static Intent QQOOOO(Context context0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionLibraryActivity missionLibraryActivity0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionLibraryActivity missionLibraryActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionLibraryActivity missionLibraryActivity0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionLibraryActivity missionLibraryActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionLibraryActivity missionLibraryActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, long v, boolean z) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionLibraryActivity missionLibraryActivity0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, long v, boolean z) {
        if(PrivacyAuthManager.getInstance().axQ()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionType0, v, z);
            return;
        }
        -..Lambda.MissionLibraryActivity.A21fn2AgAuPjkTOJ4fFZXRn8760 -$$Lambda$MissionLibraryActivity$A21fn2AgAuPjkTOJ4fFZXRn87600 = new -..Lambda.MissionLibraryActivity.A21fn2AgAuPjkTOJ4fFZXRn8760(this, missionType0, v, z);
        PrivacyAuthManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, PrivacyRequestType.MissionFlight, -$$Lambda$MissionLibraryActivity$A21fn2AgAuPjkTOJ4fFZXRn87600);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, long v, boolean z, PrivacyDataType privacyDataType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, Source missionCreateTypePopup$Source0, int v) {
        MissionReportInnerUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionType0, missionCreateTypePopup$Source0, v);
        boolean z = false;
        if(missionCreateTypePopup$Source0 == Source.CREATE) {
            switch(v) {
                case 1: 
                case 2: {
                    break;
                }
                default: {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionType0);
                    return;
                }
            }
            if(v == 2) {
                z = true;
            }
            this.iC(z);
            return;
        }
        this.fyE = new Builder().Wwwwwww(this).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getFragmentManager()).Zzzzzz(false).Zz(true).C("file").Zzzzz(true).Eq().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KMLUtil.bsk()).Er();
        this.fyE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionLibraryActivity.s83zyQHrH0us81VM99LKuXs_0Sw(this, missionType0));
        this.fyE.show();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, String s) {
        this.fyr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionType0, s);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabLayout tabLayout0, int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogCompletionCallback missionDialogUtil$DialogCompletionCallback0, DialogCompletionCallback missionDialogUtil$DialogCompletionCallback1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DialogCompletionCallback missionDialogUtil$DialogCompletionCallback0, DialogCompletionCallback missionDialogUtil$DialogCompletionCallback1) {
    }

    private void bku() {
    }

    private void blS() {
    }

    private void blT() {
    }

    private void blU() {
    }

    private List blV() {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$View
    public void blW() {
        this.fyy.clear();
        this.ED();
    }

    private int blX() {
        return this.mTabLayout.getSelectedTabPosition();
    }

    public OnClickListener blY() {
    }

    private void blZ() {
    }

    private void bma() {
        this.fyE = null;
    }

    private void bmb() {
    }

    private void bmc() {
    }

    static long bmd() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.widget.MissionListSearchPanel$OnKeywordsChangeListener
    public void gf(String s) {
    }

    private void iA(boolean z) {
    }

    private void iB(boolean z) {
    }

    private void iC(boolean z) {
    }

    private void initialize() {

        class com.dji.industry.pilot.missionflight.library.MissionLibraryActivity.2 extends ViewPagerOnTabSelectedListener {
            final MissionLibraryActivity fyK;

            com.dji.industry.pilot.missionflight.library.MissionLibraryActivity.2(MissionLibraryActivity missionLibraryActivity0, ViewPager viewPager0) {
            }

            @Override  // com.google.android.material.tabs.TabLayout$ViewPagerOnTabSelectedListener
            public void onTabSelected(Tab tabLayout$Tab0) {
                super.onTabSelected(tabLayout$Tab0);
                if(MissionLibraryActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fyK) == 0) {
                    List list0 = MissionLibraryActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fyK);
                    MissionLibraryActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fyK, list0);
                }
                else if(MissionLibraryActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fyK) == 1) {
                    List list1 = MissionLibraryActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fyK);
                    MissionLibraryActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fyK, list1);
                }
                MissionLibraryActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fyK);
            }
        }

    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isFullscreenTheme() {
        return true;
    }

    public void iz(boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$View
    public void jA(String s) {
    }

    private void jB(String s) {
    }

    private void jC(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.MissionLibraryContract$View
    public void jz(String s) {
    }

    public static void lambda$4MHSyEH1YSUDntzjsAgcHZhHhgk(MissionLibraryActivity missionLibraryActivity0) {
    }

    public static void lambda$6sgGD_RDSF5sbpVnMxVyIKvU_Xo(MissionLibraryActivity missionLibraryActivity0, MissionType missionType0, Source missionCreateTypePopup$Source0, int v) {
    }

    public static void lambda$LVh95I_sJ916hVqfL1Y5j5r5BnU(MissionLibraryActivity missionLibraryActivity0, MissionInfoModel missionInfoModel0) {
        missionLibraryActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionInfoModel0);
    }

    public static void lambda$MEprnTuzovHxj0TdWLLrLBk_lpg(MissionLibraryActivity missionLibraryActivity0, String s) {
    }

    public static void lambda$PMXu9TBFW6AF6JdHoIo23xUeAR4(MissionLibraryActivity missionLibraryActivity0, boolean z) {
    }

    public static void lambda$UXlhNtzpyS6wkZ7MQ-JzqrhEuwg(MissionLibraryActivity missionLibraryActivity0) {
        missionLibraryActivity0.bma();
    }

    public static void lambda$VIARDBY_sIAlhnE7y269JPStyPo(MissionLibraryActivity missionLibraryActivity0) {
    }

    public static void lambda$mpRjJucjvrJS4jAE2C0ecLXb8u8(MissionLibraryActivity missionLibraryActivity0, int v, int v1) {
    }

    public static void lambda$s83zyQHrH0us81VM99LKuXs_0Sw(MissionLibraryActivity missionLibraryActivity0, MissionType missionType0, String s) {
    }

    public static void lambda$uVKE9PsCugEMBvOduVgVBwSQ_f4(MissionLibraryActivity missionLibraryActivity0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    public void onBackClick() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.widget.SelectBottomView$OnSelectBottomViewClickListener
    public void onCollectClick() {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.widget.SelectBottomView$OnSelectBottomViewClickListener
    public void onCopyClick() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {

        class com.dji.industry.pilot.missionflight.library.MissionLibraryActivity.1 implements MessageQueue.IdleHandler {
            final MissionLibraryActivity fyK;

            com.dji.industry.pilot.missionflight.library.MissionLibraryActivity.1(MissionLibraryActivity missionLibraryActivity0) {
            }

            @Override  // android.os.MessageQueue$IdleHandler
            public boolean queueIdle() {
            }
        }

    }

    @Override  // com.dji.industry.pilot.missionflight.library.widget.SelectBottomView$OnSelectBottomViewClickListener
    public void onDeleteClick() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.widget.SelectTopView$OnSelectTopViewClickListener
    public void onDoneClick() {
    }

    @Override  // com.dji.industry.pilot.missionflight.library.widget.SelectBottomView$OnSelectBottomViewClickListener
    public void onExportClick() {
    }

    @OnClick({0x7F0A03EB})  // id:filter_btn
    public void onFilterClick() {
        if(this.fyF == null) {
            this.fyF = new FilterMissionPopup(this, new -..Lambda.MissionLibraryActivity.mpRjJucjvrJS4jAE2C0ecLXb8u8(this));
        }
        this.fyF.showAsDropDown(this.mFilterBtn, AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.getResources().getDimension(0x7F07077B)), AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.getResources().getDimension(0x7F07077C)), 0x800005);  // dimen:mission_list_title_filter_wnd_margin_end
    }

    @Override  // com.dji.industry.pilot.domain.model.MultiRcAuthority$MultiRcControlFlightListener
    public void onMultiRcControlFlightStateChanged(MultiRcAuthority multiRcAuthority0) {
    }

    @OnClick({0x7F0A0C35})  // id:search_btn
    public void onSearchClick() {
        if(this.fyu == null) {
            this.fyu = (MissionListSearchPanel)this.mSearchStub.inflate();
            this.fyu.setOnKeywordsChangeListener(this);
            this.fyu.setOnItemClickListener(new -..Lambda.MissionLibraryActivity.LVh95I_sJ916hVqfL1Y5j5r5BnU(this));
        }
        this.iB(true);
    }

    @OnClick({0x7F0A0C50})  // id:select_btn
    public void onSelectClick() {
        this.iA(true);
    }

    @Subscribe(tags = {@Tag("tag_notify_snapshot_update")}, thread = EventThread.MAIN_THREAD)
    public void onSnapShotUpdateEvent(Boolean boolean0) {
        this.fyv.bmm();
        FilterMissionPopup filterMissionPopup0 = this.fyF;
        if(filterMissionPopup0 != null) {
            filterMissionPopup0.reset();
        }
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStop() {
        super.onStop();
        if(this.fyw) {
            this.iB(false);
        }
    }

    public void rN(int v) {
        if(this.fyz.size() > v && v >= 0) {
            MissionInfoModel missionInfoModel0 = ((MissionDroneInfo)this.fyz.get(v)).aaz();
            if(this.fyx) {
                if(this.fyy.contains(missionInfoModel0)) {
                    this.fyy.remove(missionInfoModel0);
                }
                else {
                    this.fyy.add(missionInfoModel0);
                }
                this.ED();
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionInfoModel0.WM(), missionInfoModel0.Ny().longValue());
        }
    }

    class com.dji.industry.pilot.missionflight.library.MissionLibraryActivity.3 {
        static final int[] fyL;

        static {
        }
    }

}

