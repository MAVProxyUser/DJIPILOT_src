package com.dji.industry.pilot.homepage.setting.clearcache;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.industry.pandora.uikit.BaseFragment;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonLoadingDialog;
import com.dji.industry.reporter.Reporter;
import java.util.HashMap;
import java.util.List;

public class ClearCacheFragment extends BaseFragment implements OnItemClickListener, View {
    private List eKg;
    Presenter eLp;
    private ClearCacheAdapter eLq;
    private ClearCachePercentWidget eLr;
    private CommonLoadingDialog mLoadingDialog;
    RecyclerView mRecyclerView;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheTypeMode clearCacheTypeMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheTypeMode clearCacheTypeMode0) {
        HashMap hashMap0 = new HashMap();
        switch(com.dji.industry.pilot.homepage.setting.clearcache.ClearCacheFragment.2.eLu[clearCacheTypeMode0.aUr().ordinal()]) {
            case 1: {
                hashMap0.put("type", "4");
                hashMap0.put("size", String.valueOf(clearCacheTypeMode0.aUq() / 1000000L));
                Reporter.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("DPilot_clear_cache", hashMap0);
                return;
            }
            case 2: {
                hashMap0.put("type", "1");
                hashMap0.put("size", String.valueOf(clearCacheTypeMode0.aUq() / 1000000L));
                Reporter.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("DPilot_clear_cache", hashMap0);
                return;
            }
            case 3: {
                hashMap0.put("type", "3");
                hashMap0.put("size", String.valueOf(clearCacheTypeMode0.aUq() / 1000000L));
                Reporter.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("DPilot_clear_cache", hashMap0);
                return;
            }
            case 4: {
                hashMap0.put("type", "2");
                hashMap0.put("size", String.valueOf(clearCacheTypeMode0.aUq() / 1000000L));
                Reporter.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("DPilot_clear_cache", hashMap0);
                return;
            }
            default: {
                hashMap0.put("type", "unknown");
                hashMap0.put("size", String.valueOf(clearCacheTypeMode0.aUq() / 1000000L));
                Reporter.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("DPilot_clear_cache", hashMap0);
                return;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheTypeMode clearCacheTypeMode0) {

        class com.dji.industry.pilot.homepage.setting.clearcache.ClearCacheFragment.1 implements OnClickListener {
            final ClearCacheTypeMode eLs;
            final ClearCacheFragment eLt;

            com.dji.industry.pilot.homepage.setting.clearcache.ClearCacheFragment.1(ClearCacheTypeMode clearCacheTypeMode0) {
                ClearCacheFragment.this = clearCacheFragment0;
                this.eLs = clearCacheTypeMode0;
                super();
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheFragment clearCacheFragment0, ClearCacheTypeMode clearCacheTypeMode0) {
    }

    @Override  // com.dji.industry.pilot.homepage.setting.clearcache.ClearCacheContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheTypeMode clearCacheTypeMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheFragment clearCacheFragment0, ClearCacheTypeMode clearCacheTypeMode0) {
    }

    @Override  // com.dji.industry.pilot.homepage.setting.clearcache.ClearCacheContract$View
    public void f(List list0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void initView() {
    }

    private void initializeInjector() {
        DaggerClearCacheComponent.aUt().Kkkkkk(((AppActivity)this.getActivity()).getAppComponent()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ClearCacheModule(this)).aUu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public void onDestroyView() {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
    }

    class com.dji.industry.pilot.homepage.setting.clearcache.ClearCacheFragment.2 {
        static final int[] eLu;

        static {
        }
    }

}

