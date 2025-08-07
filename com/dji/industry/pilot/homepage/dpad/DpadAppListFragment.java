package com.dji.industry.pilot.homepage.dpad;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pandora.uikit.BaseFragment;
import com.dji.industry.pilot.homepage.dpad.contract.DpadAppListContract.View;
import com.dji.industry.pilot.homepage.dpad.models.AppInfo;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class DpadAppListFragment extends BaseFragment implements View {
    class AppListAdapter extends BaseQuickAdapter {
        final DpadAppListFragment eGp;

        public AppListAdapter(DpadAppListFragment dpadAppListFragment0, int v, List list0) {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, AppInfo appInfo0) {
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(BaseViewHolder baseViewHolder0, Object object0) {
        }
    }

    DpadAppListPresenter eGn;
    private AppListAdapter eGo;
    private CompositeDisposable mCompositeDisposable;
    RecyclerView mRecyclerView;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
    }

    private void atQ() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$Vlpq7DfzrWmwLwSI_DkD19o2Ysg(DpadAppListFragment dpadAppListFragment0, List list0) {
    }

    public static void lambda$hz8wEZ5zTYfLhtQjLGDJWTlDxoQ(DpadAppListFragment dpadAppListFragment0, BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
        dpadAppListFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(baseQuickAdapter0, view0, v);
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

    private void sometimesNaive(List list0) throws Exception {
    }
}

