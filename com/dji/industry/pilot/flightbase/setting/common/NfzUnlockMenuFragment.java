package com.dji.industry.pilot.flightbase.setting.common;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import io.reactivex.disposables.CompositeDisposable;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class NfzUnlockMenuFragment extends MenuFragment implements OnRefreshListener {
    class NfzUnlockListAdapter extends BaseQuickAdapter {
        final NfzUnlockMenuFragment dRi;
        private Context mContext;

        public NfzUnlockListAdapter(Context context0, int v) {
            super(v);
            this.mContext = context0;
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Throwable throwable0) throws Exception {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, CustomUnlockZone customUnlockZone0, SwitcherCell switcherCell1, boolean z) {

            class com.dji.industry.pilot.flightbase.setting.common.NfzUnlockMenuFragment.NfzUnlockListAdapter.2 implements OnClickListener {
                final SwitcherCell dRj;
                final boolean dRl;
                final NfzUnlockListAdapter dRm;
                final CustomUnlockZone dzS;

                com.dji.industry.pilot.flightbase.setting.common.NfzUnlockMenuFragment.NfzUnlockListAdapter.2(NfzUnlockListAdapter nfzUnlockMenuFragment$NfzUnlockListAdapter0, SwitcherCell switcherCell0, CustomUnlockZone customUnlockZone0, boolean z) {
                }

                private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
                }

                @Override  // com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog$OnClickListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
                }

                private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Throwable throwable0) throws Exception {
                }

                @Override  // com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog$OnClickListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
                }

                public static void lambda$5orzVXJBs4cWtLyTOQJWsz3NCJQ(boolean z, Boolean boolean0) {
                }

                public static void lambda$JzGRE-0ll0b2n0wreKjl895HQ9Y(boolean z, Throwable throwable0) {
                }
            }

        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, FlyZoneInformation flyZoneInformation0, SwitcherCell switcherCell1, boolean z) {

            class com.dji.industry.pilot.flightbase.setting.common.NfzUnlockMenuFragment.NfzUnlockListAdapter.1 implements OnClickListener {
                final SwitcherCell dRj;
                final FlyZoneInformation dRk;
                final boolean dRl;
                final NfzUnlockListAdapter dRm;

                com.dji.industry.pilot.flightbase.setting.common.NfzUnlockMenuFragment.NfzUnlockListAdapter.1(NfzUnlockListAdapter nfzUnlockMenuFragment$NfzUnlockListAdapter0, SwitcherCell switcherCell0, FlyZoneInformation flyZoneInformation0, boolean z) {
                }

                private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
                }

                @Override  // com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog$OnClickListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
                }

                private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Throwable throwable0) throws Exception {
                }

                @Override  // com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog$OnClickListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
                }

                public static void lambda$PvFaq4PTqs1TCGcxUMn4AW-zQIE(boolean z, Throwable throwable0) {
                }

                public static void lambda$ucJvRx6-e9_sjnJGmbPpveDtUSo(boolean z, Boolean boolean0) {
                }
            }

        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, FlyZoneInformation flyZoneInformation0, Boolean boolean0) throws Exception {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Throwable throwable0) throws Exception {
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(BaseViewHolder baseViewHolder0, Object object0) {
            SwitcherCell switcherCell0 = (SwitcherCell)baseViewHolder0.getView(0x7F0A0EEA);  // id:switch_cell
            TextView textView0 = (TextView)baseViewHolder0.getView(0x7F0A0454);  // id:flyfrb_license_invalid
            switcherCell0.setOnCheckedChangedListener(null);
            if((object0 instanceof FlyZoneInformation)) {
                switcherCell0.dm(((FlyZoneInformation)object0).getName());
                String s = ((FlyZoneInformation)object0).getUnlockEndTime();
                if(NfzUnlockMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockMenuFragment.this, s)) {
                    textView0.setVisibility(0);
                }
                else {
                    textView0.setVisibility(8);
                }
                NfzUnlockMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockMenuFragment.this).Wwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockMenuFragment.this).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FlyZoneInformation)object0)).subscribe(new -..Lambda.NfzUnlockMenuFragment.NfzUnlockListAdapter.nz7F20KpXtGgD8AfRVmzz5UhOp0(this, switcherCell0, ((FlyZoneInformation)object0))));
                return;
            }
            if((object0 instanceof CustomUnlockZone)) {
                switcherCell0.dm(((CustomUnlockZone)object0).getName() + NfzUnlockMenuFragment.this.getString(0x7F1118E4));  // string:setting_menu_flyfrb_unlock_license_white_list_mark "(Individual Unlocking)"
                switcherCell0.setChecked(((CustomUnlockZone)object0).isEnabled());
                if(((CustomUnlockZone)object0).isExpired()) {
                    textView0.setVisibility(0);
                }
                else {
                    textView0.setVisibility(8);
                }
                switcherCell0.setOnCheckedChangedListener(new -..Lambda.NfzUnlockMenuFragment.NfzUnlockListAdapter.dq5Ce85O4Vb1mhpFk0j9jFmCXc0(this, switcherCell0, ((CustomUnlockZone)object0)));
            }
        }

        public static void lambda$54IU44jpPOmMvE7K9FBeD3SQ_oQ(boolean z, Boolean boolean0) {
        }

        public static void lambda$J6y5LQCqxfD5q9Zo0A2D2uSZEPc(boolean z, Throwable throwable0) {
        }

        public static void lambda$TUVTJczGpIZOMM5wp-rqCodCjto(NfzUnlockListAdapter nfzUnlockMenuFragment$NfzUnlockListAdapter0, SwitcherCell switcherCell0, FlyZoneInformation flyZoneInformation0, SwitcherCell switcherCell1, boolean z) {
        }

        public static void lambda$a1n4Owhv3hKauyH2x3qN2dDrGAs(boolean z, Boolean boolean0) {
        }

        public static void lambda$dtKmydM9YGYLRcEYFvArHBeteOg(boolean z, Throwable throwable0) {
        }

        public static void lambda$nz7F20KpXtGgD8AfRVmzz5UhOp0(NfzUnlockListAdapter nfzUnlockMenuFragment$NfzUnlockListAdapter0, SwitcherCell switcherCell0, FlyZoneInformation flyZoneInformation0, Boolean boolean0) {
            nfzUnlockMenuFragment$NfzUnlockListAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(switcherCell0, flyZoneInformation0, boolean0);
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter
        public void setNewData(List list0) {
        }
    }

    private Presenter dQd;
    private NfzUnlockListAdapter dRg;
    private SimpleDateFormat dRh;
    RecyclerView mRecyclerView;
    SwipeRefreshLayout mSwipeRefreshLayout;

    private static void Kkkkkk(Throwable throwable0) throws Exception {
    }

    private void O0000(Boolean boolean0) throws Exception {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockMenuFragment nfzUnlockMenuFragment0) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) throws Exception {
        List list2 = new ArrayList();
        if(list0 != null) {
            LogUtil.d(("fly zone size: " + list0.size()), new Object[0]);
            list2.addAll(list0);
        }
        if(list1 != null) {
            LogUtil.d(("custom lock zone size: " + list1.size()), new Object[0]);
            list2.addAll(list1);
        }
        return list2;
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockMenuFragment nfzUnlockMenuFragment0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockMenuFragment nfzUnlockMenuFragment0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockMenuFragment nfzUnlockMenuFragment0) {
        return nfzUnlockMenuFragment0.mCompositeDisposable;
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockMenuFragment nfzUnlockMenuFragment0) {
    }

    static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockMenuFragment nfzUnlockMenuFragment0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockMenuFragment nfzUnlockMenuFragment0, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter commonMenuContract$Presenter0) {
    }

    private void Xxxxxxxxxx(List list0) throws Exception {
    }

    public void aBR() {
    }

    public Presenter aBn() {
    }

    private void amQ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
        return "Unlocking List";
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D0294;  // layout:setting_menu_nfz_unlock
    }

    private boolean hr(String s) {
        Date date1;
        Date date0;
        try {
            date0 = this.dRh.parse(s, new ParsePosition(0));
            date1 = new Date();
        }
        catch(Exception unused_ex) {
            return true;
        }
        if(date0 == null) {
            try {
                return new Date(s).before(date1);
            }
            catch(Exception unused_ex) {
            }
            return true;
        }
        try {
            return date0.before(date1);
        }
        catch(Exception unused_ex) {
        }
        return true;
    }

    public static List lambda$-IhxLQT4VA8Ps7vH_aiqO9hNoeU(List list0, List list1) {
        return NfzUnlockMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, list1);
    }

    public static void lambda$LdtWR6RI-pk2PK42m7Su5Ko2jbw(Throwable throwable0) {
    }

    public static void lambda$_DfhimBpkSE7zVYhFu0mnuPmy4Y(NfzUnlockMenuFragment nfzUnlockMenuFragment0, List list0) {
    }

    public static void lambda$pT9X9EIdkcbs7kxJdxnMQZ1MN5E(NfzUnlockMenuFragment nfzUnlockMenuFragment0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        if(this.dQd != null) {
            this.amQ();
        }
        return this.ceR;
    }

    @Override  // androidx.swiperefreshlayout.widget.SwipeRefreshLayout$OnRefreshListener
    public void onRefresh() {
    }

    public void onRefreshClick() {
    }
}

