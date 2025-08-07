package com.dji.industry.pilot.diagnostic.hms.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout.DrawerListener;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.industry.pandora.uikit.layout.DJIDrawerLayout.DJISimpleDrawerListener;
import com.dji.industry.pandora.uikit.layout.DJIDrawerLayout;
import com.dji.industry.pilot.diagnostic.hms.adapter.ExceptionRecordAdapter.OnItemClickListener;
import com.dji.industry.pilot.diagnostic.hms.adapter.ExceptionRecordAdapter;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract.Presenter;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract.View;
import com.dji.industry.pilot.diagnostic.hms.model.ExceptionRecord;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModuleFilter;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsRealTimeExceptionFilterView.OnFilterChangedListener;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsRealTimeExceptionFilterView;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.utils.Navigator;
import io.reactivex.disposables.Disposable;
import java.util.Calendar;
import java.util.List;

public class HmsExceptionRecordActivity extends ThemedActivity implements OnItemClickListener, View, OnFilterChangedListener {
    public static final String dcK;
    public static final String dcL;
    Presenter dcM;
    private HmsRealTimeExceptionFilterView dcN;
    private ExceptionRecordAdapter dcO;
    private DrawerListener dcP;
    private Disposable dcQ;
    DJIDrawerLayout mDrawerLayout;
    TextView mEmptyView;
    ViewStub mFilterViewStub;
    ImageView mIvLoading;
    RecyclerView mRecyclerView;
    Toolbar mToolbar;
    TextView mToolbarTitle;

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$View
    public void OO0000000(List list0) {
        HmsRealTimeExceptionFilterView hmsRealTimeExceptionFilterView0 = this.dcN;
        if(hmsRealTimeExceptionFilterView0 != null) {
            hmsRealTimeExceptionFilterView0.setSourceData(list0);
        }
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.HmsRealTimeExceptionFilterView$OnFilterChangedListener
    public void OO00000000(List list0) {
    }

    private void S(android.view.View view0) {
        this.onBackPressed();
    }

    private void Uk() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FAQModel fAQModel0) throws Exception {
        if(TextUtils.isEmpty(fAQModel0.faqId)) {
            return;
        }
        Navigator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, fAQModel0);
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0) {
        ExceptionRecordAdapter exceptionRecordAdapter0 = this.dcO;
        if(exceptionRecordAdapter0 != null) {
            exceptionRecordAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pagedList0);
            this.stopLoading();
        }
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.HmsRealTimeExceptionFilterView$OnFilterChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Calendar calendar0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewStub viewStub0, android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.adapter.ExceptionRecordAdapter$OnItemClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecord exceptionRecord0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.HmsRealTimeExceptionFilterView$OnFilterChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsModuleFilter hmsModuleFilter0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$View
    public void Zzzzzzzz(int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$View
    public void akU() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$View
    public void akV() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    public static void lambda$DSyBReNTomzTbSAerZunQxJ54VA(HmsExceptionRecordActivity hmsExceptionRecordActivity0, ViewStub viewStub0, android.view.View view0) {
        hmsExceptionRecordActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewStub0, view0);
    }

    public static void lambda$IgJOnmxH10_Qk-h-JA7jiaIVlV8(HmsExceptionRecordActivity hmsExceptionRecordActivity0, android.view.View view0) {
        hmsExceptionRecordActivity0.S(view0);
    }

    public static void lambda$KSWPrhytU1xLXZ284GUyk2XRk9w(HmsExceptionRecordActivity hmsExceptionRecordActivity0, FAQModel fAQModel0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$View
    public void ln(int v) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {

        class com.dji.industry.pilot.diagnostic.hms.activity.HmsExceptionRecordActivity.1 extends DJISimpleDrawerListener {
            final HmsExceptionRecordActivity dcR;

            com.dji.industry.pilot.diagnostic.hms.activity.HmsExceptionRecordActivity.1() {
                HmsExceptionRecordActivity.this = hmsExceptionRecordActivity0;
                super();
            }

            @Override  // com.dji.industry.pandora.uikit.layout.DJIDrawerLayout$DJISimpleDrawerListener
            public void Rx() {
            }

            @Override  // androidx.drawerlayout.widget.DrawerLayout$SimpleDrawerListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0) {
            }

            @Override  // androidx.drawerlayout.widget.DrawerLayout$SimpleDrawerListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0) {
            }
        }

    }

    @Override  // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
        if(menuItem0.getItemId() == 0x7F0A005E) {  // id:action_filter
            if(this.mDrawerLayout.B(0x800005)) {
                this.mDrawerLayout.A(0x800005);
                return super.onOptionsItemSelected(menuItem0);
            }
            if(this.dcN == null) {
                this.mFilterViewStub.setOnInflateListener(new -..Lambda.HmsExceptionRecordActivity.DSyBReNTomzTbSAerZunQxJ54VA(this));
                if(this.dcM.alj() == 2) {
                    this.mFilterViewStub.setLayoutResource(0x7F0D018B);  // layout:layout_hms_exception_record_filter
                }
                this.dcN = (HmsRealTimeExceptionFilterView)this.mFilterViewStub.inflate();
                this.dcN.setOnFilterChangedListener(this);
                this.dcN.setFilters(this.dcM.alg());
                this.dcN.setLevelsFilter(this.dcM.alh());
                this.dcN.setSourceData(this.dcM.alf());
                this.dcN.setEnableDataCount(this.dcM.alj() == 1);
                this.dcN.setSelectedFilter(this.dcM.ali());
                return super.onOptionsItemSelected(menuItem0);
            }
            this.mDrawerLayout.z(0x800005);
            this.mDrawerLayout.Illllllllllllllllllll(2, 0x800005);
        }
        return super.onOptionsItemSelected(menuItem0);
    }

    private void startLoading() {
    }

    private void stopLoading() {
    }
}

