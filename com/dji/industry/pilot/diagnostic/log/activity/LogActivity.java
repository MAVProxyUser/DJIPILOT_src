package com.dji.industry.pilot.diagnostic.log.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.dji.industry.pilot.diagnostic.log.adapter.LogFragmentPagerAdapter;
import com.dji.industry.pilot.diagnostic.log.callback.StateChangeListener;
import com.dji.industry.pilot.diagnostic.log.contract.LogContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogContract.View;
import com.dji.industry.pilot.diagnostic.log.fragment.LogLocalRecordFragment;
import com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment;
import com.dji.industry.pilot.diagnostic.log.fragment.LogUploadedRecordFragment;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.google.android.material.tabs.TabLayout;
import dji.midware.data.manager.Dpad.DpadProductManager;
import java.util.ArrayList;

public class LogActivity extends ThemedActivity implements StateChangeListener, View {
    Presenter dgj;
    private LogFragmentPagerAdapter dgk;
    private boolean dgl;
    TextView mAction;
    TextView mLogMngrNotSupportTipTv;

    public static Intent QQOOOO(Context context0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogContract$View
    public void Wwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
        if(!DpadProductManager.getInstance().isPM430()) {
            this.mLogMngrNotSupportTipTv.setVisibility(0);
            return;
        }
        ViewPager viewPager0 = (ViewPager)this.findViewById(0x7F0A0752);  // id:log_view_pager
        TabLayout tabLayout0 = (TabLayout)this.findViewById(0x7F0A0751);  // id:log_toolbar_tab_layout
        tabLayout0.setTabMode(1);
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        if((z) && !MultiRcManager.getInstance().bOv()) {
            LogManagementFragment logManagementFragment0 = LogManagementFragment.getInstance(2);
            logManagementFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            arrayList1.add(logManagementFragment0);
            arrayList0.add("Aircraft logs");
        }
        if(z1) {
            LogManagementFragment logManagementFragment1 = LogManagementFragment.getInstance(1);
            logManagementFragment1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            arrayList1.add(logManagementFragment1);
            arrayList0.add("Remote Controller logs");
        }
        if(!z && !z1) {
            this.mAction.setVisibility(0);
            this.mAction.setText("Select");
        }
        LogLocalRecordFragment logLocalRecordFragment0 = LogLocalRecordFragment.amS();
        logLocalRecordFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        arrayList1.add(logLocalRecordFragment0);
        arrayList0.add("Local Logs");
        LogUploadedRecordFragment logUploadedRecordFragment0 = LogUploadedRecordFragment.amW();
        logUploadedRecordFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        arrayList1.add(logUploadedRecordFragment0);
        arrayList0.add("Uploaded");
        this.dgk = new LogFragmentPagerAdapter(this.getSupportFragmentManager(), arrayList1, arrayList0);
        viewPager0.setAdapter(this.dgk);
        viewPager0.setOffscreenPageLimit(3);
        tabLayout0.setupWithViewPager(viewPager0);
    }

    private void amn() {

        class com.dji.industry.pilot.diagnostic.log.activity.LogActivity.1 implements OnClickListener {
            final LogActivity dgm;

            com.dji.industry.pilot.diagnostic.log.activity.LogActivity.1(LogActivity logActivity0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }

            private void amp() {
            }

            public static void lambda$aUA67eFVlB_P7fCqau4w7q1Si4I(com.dji.industry.pilot.diagnostic.log.activity.LogActivity.1 logActivity$10) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.diagnostic.log.callback.StateChangeListener
    public boolean amo() {
        return this.dgl;
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.callback.StateChangeListener
    public void bV(boolean z) {
    }

    public void bW(boolean z) {
    }

    public void bX(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
        Presenter logContract$Presenter0 = this.dgj;
        if(logContract$Presenter0 != null) {
            logContract$Presenter0.onStop();
        }
        super.onDestroy();
    }
}

