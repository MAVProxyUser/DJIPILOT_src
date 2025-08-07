package com.dji.industry.pilot.missionflight.library.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.industry.pilot.missionflight.library.adapter.MissionGridAdapter;
import java.util.List;

public class CollectionPageFragment extends Fragment {
    public interface OnItemClickListener {
        void onClickItem(int arg1);
    }

    private OnItemClickListener fze;
    private MissionGridAdapter fzf;
    private List fzg;

    public void O(List list0) {
    }

    public void T(List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnItemClickListener collectionPageFragment$OnItemClickListener0) {
    }

    public static void lambda$HxGQXUf95V9VEeYN-YY5Qq-4Uo8(CollectionPageFragment collectionPageFragment0, BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        this.setRetainInstance(true);
        View view0 = (RecyclerView)layoutInflater0.inflate(0x7F0D01F2, viewGroup0, false);  // layout:mission_fragment_library_page
        ((RecyclerView)view0).setLayoutManager(new GridLayoutManager(this.getContext(), this.getResources().getInteger(0x7F0B0011)));  // integer:mission_grid_span
        this.fzf = new MissionGridAdapter(this.fzg);
        View view1 = layoutInflater0.inflate(0x7F0D01F4, ((ViewGroup)view0), false);  // layout:mission_list_collection_recycler_empty
        this.fzf.setEmptyView(view1);
        this.fzf.setOnItemClickListener(new -..Lambda.CollectionPageFragment.HxGQXUf95V9VEeYN-YY5Qq-4Uo8(this));
        ((RecyclerView)view0).setAdapter(this.fzf);
        return view0;
    }

    public void rQ(int v) {
    }
}

