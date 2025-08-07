package com.dji.industry.pilot.nfz;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.nfz.adapter.NfzUnlockListAdapter;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class NfzOtherLicenseActivity extends AppActivity implements View {
    Presenter fZF;
    private NfzUnlockListAdapter fZO;
    RecyclerView mRecyclerView;
    Toolbar mToolbar;

    public static Intent QQOOOO(Context context0) {
        return new Intent(context0, NfzOtherLicenseActivity.class);
    }

    private void Vm() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
    }

    private void aD(android.view.View view0) {
        this.onBackPressed();
    }

    private void bm(List list0) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    public static void lambda$FpXwwt9pCAp3XzJ_SiUwfuB6ODI(NfzOtherLicenseActivity nfzOtherLicenseActivity0, List list0) {
    }

    public static void lambda$MjJ3_Gek4mnYo1aK29wzrFEo0kU(NfzOtherLicenseActivity nfzOtherLicenseActivity0, BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
        nfzOtherLicenseActivity0.Wwwwwwwwwwwwwwwwwwwwwwww(baseQuickAdapter0, view0, v);
    }

    public static void lambda$dawUf_7zIG8aI1KytfrEY-M5y6A(NfzOtherLicenseActivity nfzOtherLicenseActivity0, android.view.View view0) {
        nfzOtherLicenseActivity0.aD(view0);
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.Vm();
        this.fZO = new NfzUnlockListAdapter(this, this.fZF, 0x7F0D020A);  // layout:nfz_unlock_list_show_item
        this.fZO.setOnItemChildClickListener(new -..Lambda.NfzOtherLicenseActivity.MjJ3_Gek4mnYo1aK29wzrFEo0kU(this));
        this.fZO.ke(false);
        this.mRecyclerView.setAdapter(this.fZO);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.mRecyclerView.setItemAnimator(new DefaultItemAnimator());
        Disposable disposable0 = this.fZF.bxc().subscribe(new -..Lambda.NfzOtherLicenseActivity.FpXwwt9pCAp3XzJ_SiUwfuB6ODI(this));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }
}

