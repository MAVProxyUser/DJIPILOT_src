package com.dji.industry.pilot.nfz;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.nfz.adapter.NfzImportUnlockLicenseListAdapter;
import dji.common.flightcontroller.flyzone.UnlockedZoneGroup;
import java.util.ArrayList;
import java.util.List;

public class NfzImportLicenseActivity extends AppActivity implements View {
    Presenter fZF;
    private NfzImportUnlockLicenseListAdapter fZG;
    private String fZH;
    Button mImportBtn;
    RecyclerView mRecyclerView;
    Toolbar mToolbar;

    private void Llllllll(Boolean boolean0) throws Exception {
    }

    private static void O0000000000(Throwable throwable0) throws Exception {
    }

    public static Intent QQOOOO(Context context0) {
    }

    private void Vm() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s) throws Exception {
        List list1 = new ArrayList();
        for(Object object0: list0) {
            UnlockedZoneGroup unlockedZoneGroup0 = (UnlockedZoneGroup)object0;
            if(unlockedZoneGroup0.getSn() == null || !unlockedZoneGroup0.getSn().equals(s)) {
                continue;
            }
            if(unlockedZoneGroup0.getCustomUnlockZones() != null) {
                list1.addAll(AndUtil.Kkk(unlockedZoneGroup0.getCustomUnlockZones()));
            }
            if(unlockedZoneGroup0.getSelfUnlockedFlyZones() != null) {
                list1.addAll(AndUtil.Kk(unlockedZoneGroup0.getSelfUnlockedFlyZones()));
            }
            this.fZH = unlockedZoneGroup0.getSn();
        }
        return list1;
    }

    private void bl(List list0) throws Exception {
    }

    private void bq(android.view.View view0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
        return 0x7F0D0063;  // layout:activity_nfz_import_license
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    public static void lambda$7-NG06aTYsJ0fJZkM1H7pJu1hU0(NfzImportLicenseActivity nfzImportLicenseActivity0, android.view.View view0) {
    }

    public static List lambda$8UeEualwG-7qd5h0anGGktL4MSI(NfzImportLicenseActivity nfzImportLicenseActivity0, List list0, String s) {
    }

    public static void lambda$ccHDYpk68WiR8BxV-asZLkoVvU8(Throwable throwable0) {
    }

    public static void lambda$r7lqNJ4jHbwN8XKN5ZLkHet-0Yg(NfzImportLicenseActivity nfzImportLicenseActivity0, BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
        nfzImportLicenseActivity0.Wwwwwwwwwwwwwwwwwwwwwwww(baseQuickAdapter0, view0, v);
    }

    public static void lambda$uNGUirL3kd_hNJdVH-Pap50t8xY(NfzImportLicenseActivity nfzImportLicenseActivity0, List list0) {
    }

    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
        if(menuItem0.getItemId() != 0x102002C) {
            return super.onOptionsItemSelected(menuItem0);
        }
        this.onBackPressed();
        return true;
    }
}

