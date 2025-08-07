package com.dji.industry.pilot.nfz;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.data.exception.DjiSdkErrorException;
import com.dji.industry.pilot.data.service.config.ServiceConfig;
import com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog.OnClickListener;
import com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog;
import com.dji.industry.pilot.nfz.adapter.NfzUnlockListAdapter;
import com.dji.industry.pilot.nfz.models.DetailModel;
import com.dji.industry.pilot.nfz.models.FilterSortBy;
import com.dji.industry.pilot.nfz.models.FilterSortOrder;
import com.dji.industry.pilot.nfz.widgets.NfzLicenseFilterPopup;
import com.dji.industry.pilot.utils.Navigator;
import dji.common.error.DJIFlySafeError;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import dji.common.flightcontroller.flyzone.UnlockedZoneGroup;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class NfzUnlockActivity extends AppActivity implements OnRefreshListener, OnItemChildClickListener, View {
    Presenter fZF;
    private NfzUnlockListAdapter fZO;
    private static final int fZQ;
    private Disposable fZR;
    private NfzLicenseFilterPopup fZS;
    private List fZT;
    TextView mNewUnlockLicenseDetailTv;
    android.view.View mNewUnlockLicenseLl;
    TextView mNewUnlockLicenseTv;
    TextView mNoLicenseTv;
    android.view.View mOtherUnlockLicensesGroup;
    TextView mOtherUnlockLicensesTv;
    RecyclerView mRecyclerView;
    SwipeRefreshLayout mSwipeRefreshLayout;
    Toolbar mToolbar;
    ImageView mUnlockInfoIv;
    TextView mUnlockLicensesTv;

    private void Cc(Throwable throwable0) throws Exception {
    }

    private void Ccc(Throwable throwable0) throws Exception {
        NfzUtils.log(("loadCustomUnlockZonesFromAircraft error=" + throwable0.getMessage()));
        this.mUnlockInfoIv.setVisibility(0);
        this.mSwipeRefreshLayout.setRefreshing(false);
    }

    private static void IIll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(boolean z, Boolean boolean0) throws Exception {
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkkkk(boolean z, Boolean boolean0) throws Exception {
    }

    private void Mmmmmmmmmmm(Throwable throwable0) throws Exception {
    }

    public static Intent QQOOOO(Context context0) {
    }

    private void Vm() {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s) throws Exception {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockActivity nfzUnlockActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockActivity nfzUnlockActivity0) {
        return nfzUnlockActivity0.mCompositeDisposable;
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockActivity nfzUnlockActivity0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockActivity nfzUnlockActivity0) {
    }

    static NfzUnlockListAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockActivity nfzUnlockActivity0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0, CustomUnlockZone customUnlockZone1) {
        return Integer.compare(customUnlockZone0.getID(), customUnlockZone1.getID());
    }

    static FilterSortOrder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockActivity nfzUnlockActivity0, int v) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0, CustomUnlockZone customUnlockZone1) {
    }

    static FilterSortBy Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockActivity nfzUnlockActivity0, int v) {
        return nfzUnlockActivity0.uD(v);
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnlockedZoneGroup unlockedZoneGroup0, List list0, List list1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ToggleButton toggleButton0, boolean z, int v, Throwable throwable0) throws Exception {
        toggleButton0.setChecked(((boolean)(((int)z) ^ 1)));
        this.fZO.notifyItemChanged(v);
        LogUtil.e(("设置白名单解禁区 enable: " + ((boolean)(((int)z))) + " 失败"), new Object[0]);
        LogUtil.e(throwable0.getMessage(), new Object[0]);
        ToastBox.iT(0x7F1100FE);  // string:app_setting_failure "Failed to set, please try again."
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockActivity nfzUnlockActivity0, List list0, FilterSortBy filterSortBy0, FilterSortOrder filterSortOrder0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortBy filterSortBy0, FilterSortOrder filterSortOrder0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnlockedZoneGroup unlockedZoneGroup0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, FilterSortBy filterSortBy0, FilterSortOrder filterSortOrder0) {
        if(NfzUtils.afG()) {
            this.fZO.setNewData(NfzUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, filterSortBy0, filterSortOrder0));
            this.mSwipeRefreshLayout.setRefreshing(false);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, Throwable throwable0) throws Exception {
    }

    public void aBR() {
    }

    private void bn(List list0) throws Exception {
    }

    private ObservableSource bo(List list0) throws Exception {
    }

    private ObservableSource bp(List list0) throws Exception {
    }

    private void bq(List list0) throws Exception {
    }

    private void br(android.view.View view0) {
    }

    public void bxh() {
    }

    public void bxi() {
    }

    private void co(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    public static void lambda$4QSnyJqt5o6sWQPo6W58nvh_cgQ(NfzUnlockActivity nfzUnlockActivity0, ToggleButton toggleButton0, boolean z, int v, Throwable throwable0) {
        nfzUnlockActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(toggleButton0, z, v, throwable0);
    }

    public static void lambda$61LAWH7nfyvdRsv153hufbZeyo4(NfzUnlockActivity nfzUnlockActivity0, FilterSortBy filterSortBy0, FilterSortOrder filterSortOrder0) {
    }

    public static void lambda$CBMtmR8CeBXn08jWkHCVa-Kdluk(boolean z, Boolean boolean0) {
    }

    public static int lambda$CsSx74fFRNB-_a3BVjKu0KUSWhE(CustomUnlockZone customUnlockZone0, CustomUnlockZone customUnlockZone1) {
        return NfzUnlockActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(customUnlockZone0, customUnlockZone1);
    }

    public static void lambda$GJyyuVvCulVTPLhZdE7Horsvlqk(NfzUnlockActivity nfzUnlockActivity0, List list0) {
    }

    public static Observable lambda$KvCWleJ9KOPceC6b-EIhM9gDpFQ(NfzUnlockActivity nfzUnlockActivity0, UnlockedZoneGroup unlockedZoneGroup0, List list0, List list1) {
    }

    public static void lambda$OLJqR-7olEqWrXMKbUDZ2r2TjFg(NfzUnlockActivity nfzUnlockActivity0, Throwable throwable0) {
    }

    public static void lambda$OSZZZazNr412Zs9haxDqUaSl720(NfzUnlockActivity nfzUnlockActivity0, boolean z, int v, Throwable throwable0) {
        nfzUnlockActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, v, throwable0);
    }

    public static void lambda$QLH05YMMe11eCIKyn3D4vkAteWY(NfzUnlockActivity nfzUnlockActivity0, android.view.View view0) {
        nfzUnlockActivity0.br(view0);
    }

    public static List lambda$QYvu0qHi_dtgcNO6kttIpECPLxI(NfzUnlockActivity nfzUnlockActivity0, List list0, String s) {
    }

    public static int lambda$RHBaMKCM2OjN4fO9ZKGPueXbeeY(CustomUnlockZone customUnlockZone0, CustomUnlockZone customUnlockZone1) {
    }

    public static ObservableSource lambda$V3T9a_DA8FIDtztXicXNuLCi90A(NfzUnlockActivity nfzUnlockActivity0, List list0) {
        return nfzUnlockActivity0.bp(list0);
    }

    public static void lambda$VJFb8cqnT-InBks2-GjLKW4SwZA(NfzUnlockActivity nfzUnlockActivity0, List list0) {
    }

    public static void lambda$_p8QlQz-uPgDoo1ll8ctqtSKcso(NfzUnlockActivity nfzUnlockActivity0, Boolean boolean0) {
    }

    public static void lambda$dZB84QUfm7Rfq6yhcka5dORbFZ4(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        NfzUnlockActivity.IIll(materialDialog0, dialogAction0);
    }

    public static void lambda$gYg8mBiGtjQdyBhLC9H2_o0JbIA(NfzUnlockActivity nfzUnlockActivity0, Throwable throwable0) {
    }

    public static ObservableSource lambda$iKr6eO_0OO0K5m5OJDrE6HalwDY(NfzUnlockActivity nfzUnlockActivity0, List list0) {
    }

    public static void lambda$o99fQX3MLY5eZE8xpbVX7kLZPHU(NfzUnlockActivity nfzUnlockActivity0, boolean z, Boolean boolean0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onAircraftConnected() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onAircraftDisconnected() {
        super.onAircraftDisconnected();
        this.bxi();
    }

    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
        switch(view0.getId()) {
            case 0x7F0A0915: {  // id:nfz_zone_license_content
                Object object0 = this.fZO.getData().get(v);
                Navigator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, ((object0 instanceof FlyZoneInformation) ? new DetailModel(((FlyZoneInformation)object0), this.fZF.cf(object0)) : new DetailModel(((CustomUnlockZone)object0), this.fZF.cf(object0))));
                return;
            }
            case 0x7F0A0918: {  // id:nfz_zone_license_enable_switch
                break;
            }
            default: {
                return;
            }
        }
        Object object1 = this.fZO.getData().get(v);
        int v1 = ((ToggleButton)view0).isChecked();
        if(!NfzUtils.bxo() && (this.fZF.isFlying())) {
            ((ToggleButton)view0).setChecked(((boolean)(v1 ^ 1)));
            ToastBox.iT(0x7F11155B);  // string:nfz_unlock_v4_license_open_fail_not_allow_open_in_sky "Aircraft in flight. 
                                      // Cannot enable license. Land and try again"
            return;
        }
        if((object1 instanceof FlyZoneInformation)) {
            if(((ToggleButton)view0).isChecked()) {
                NfzUnlockConfirmDialog nfzUnlockConfirmDialog0 = new NfzUnlockConfirmDialog(this);
                nfzUnlockConfirmDialog0.show();
                nfzUnlockConfirmDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnClickListener(((ToggleButton)view0), v, ((FlyZoneInformation)object1), ((boolean)v1)) {
                    final FlyZoneInformation dRk;
                    final boolean dRl;
                    final ToggleButton fZU;
                    final NfzUnlockActivity fZV;
                    final int val$position;

                    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
                    }

                    @Override  // com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog$OnClickListener
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
                    }

                    @Override  // com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog$OnClickListener
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
                    }

                    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, Throwable throwable0) throws Exception {
                        LogUtil.e(("设置授权解禁区 enable: " + z + " 失败"), new Object[0]);
                        LogUtil.e(throwable0.getMessage(), new Object[0]);
                        NfzUnlockActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fZV).notifyItemChanged(v);
                        if((throwable0 instanceof DjiSdkErrorException)) {
                            if(((DjiSdkErrorException)throwable0).getError() == DJIFlySafeError.USER_MISMATCH) {
                                ToastBox.iT(0x7F111558);  // string:nfz_unlock_v3_license_open_fail_user_not_match "User authentication failed."
                                return;
                            }
                            ToastBox.iT(0x7F111542);  // string:nfz_unlimit_fail_toast_simple_txt "Failed to unlock"
                        }
                    }

                    public static void lambda$OvVmDqya9LX5TMr6VHz5Nkmc5Hg(com.dji.industry.pilot.nfz.NfzUnlockActivity.1 nfzUnlockActivity$10, boolean z, Boolean boolean0) {
                        nfzUnlockActivity$10.Wwwwwwwwwwwwwwwwwwwwwwwwwww(z, boolean0);
                    }

                    public static void lambda$_ziwIXX7I-r9qvwXeGSFgapAafE(com.dji.industry.pilot.nfz.NfzUnlockActivity.1 nfzUnlockActivity$10, boolean z, int v, Throwable throwable0) {
                    }
                });
                return;
            }
            Disposable disposable0 = this.fZF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FlyZoneInformation)object1), ((boolean)v1)).subscribe(new -..Lambda.NfzUnlockActivity.o99fQX3MLY5eZE8xpbVX7kLZPHU(this, ((boolean)v1)), new -..Lambda.NfzUnlockActivity.OSZZZazNr412Zs9haxDqUaSl720(this, ((boolean)v1), v));
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            return;
        }
        if((object1 instanceof CustomUnlockZone)) {
            if(v1 != 0) {
                NfzUnlockConfirmDialog nfzUnlockConfirmDialog1 = new NfzUnlockConfirmDialog(this);
                nfzUnlockConfirmDialog1.show();
                nfzUnlockConfirmDialog1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnClickListener(((ToggleButton)view0), ((CustomUnlockZone)object1), ((boolean)v1), v) {
                    final boolean dRl;
                    final CustomUnlockZone dzS;
                    final ToggleButton fZU;
                    final NfzUnlockActivity fZV;
                    final int val$position;

                    {
                        NfzUnlockActivity.this = nfzUnlockActivity0;
                        this.fZU = toggleButton0;
                        this.dzS = customUnlockZone0;
                        this.dRl = z;
                        this.val$position = v;
                        super();
                    }

                    private void Kkkkkkkkkkkkkkkkkkkkkk(boolean z, Boolean boolean0) throws Exception {
                    }

                    @Override  // com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog$OnClickListener
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
                    }

                    @Override  // com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog$OnClickListener
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
                        this.fZU.setChecked(false);
                    }

                    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ToggleButton toggleButton0, boolean z, int v, Throwable throwable0) throws Exception {
                    }

                    private void br(List list0) throws Exception {
                    }

                    public static void lambda$MuBTu2ALWOzI4fxkFnsfAahlYdA(com.dji.industry.pilot.nfz.NfzUnlockActivity.2 nfzUnlockActivity$20, boolean z, Boolean boolean0) {
                    }

                    public static void lambda$OEYsHAc9UUIWIgfK31VgOpiwwlA(com.dji.industry.pilot.nfz.NfzUnlockActivity.2 nfzUnlockActivity$20, List list0) {
                        nfzUnlockActivity$20.br(list0);
                    }

                    public static void lambda$qN9Jbv9_6dOVof8xNvHpAjxtF-A(com.dji.industry.pilot.nfz.NfzUnlockActivity.2 nfzUnlockActivity$20, ToggleButton toggleButton0, boolean z, int v, Throwable throwable0) {
                    }
                });
                return;
            }
            Disposable disposable1 = this.fZF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((CustomUnlockZone)object1), ((boolean)0)).subscribe(new -..Lambda.NfzUnlockActivity.CBMtmR8CeBXn08jWkHCVa-Kdluk(((boolean)0)), new -..Lambda.NfzUnlockActivity.4QSnyJqt5o6sWQPo6W58nvh_cgQ(this, ((ToggleButton)view0), ((boolean)0), v));
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable1);
        }
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }

    @Override  // androidx.swiperefreshlayout.widget.SwipeRefreshLayout$OnRefreshListener
    public void onRefresh() {
        if(ServiceConfig.isLDMEnabled()) {
            this.mSwipeRefreshLayout.setRefreshing(false);
            return;
        }
        if(!NfzUtils.afG()) {
            return;
        }
        Disposable disposable0 = this.fZF.afx().onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.NfzUnlockActivity._p8QlQz-uPgDoo1ll8ctqtSKcso(this), new -..Lambda.NfzUnlockActivity.lSNl48C86cjZvDx3actVtv-iZAc(this));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onResume() {
    }

    private FilterSortBy uD(int v) {
    }

    private FilterSortOrder uE(int v) {
    }
}

