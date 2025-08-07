package com.dji.industry.pilot.missionflight.library.adapter;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.dji.industry.pilot.missionflight.library.fragment.CollectionPageFragment;
import com.dji.industry.pilot.missionflight.library.fragment.LibraryPageFragment;
import java.util.List;

public class MissionListPagerAdapter extends FragmentPagerAdapter {
    public interface OnItemClickListener {
        void onClickItem(int arg1);
    }

    private OnItemClickListener fza;
    private static final int fzb;
    private LibraryPageFragment fzc;
    private CollectionPageFragment fzd;

    public MissionListPagerAdapter(Context context0, FragmentManager fragmentManager0) {
    }

    public void P(List list0) {
    }

    public void Q(List list0) {
    }

    public void R(List list0) {
        this.fzc.O(list0);
    }

    public void S(List list0) {
    }

    @Override  // androidx.fragment.app.FragmentPagerAdapter
    public Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnItemClickListener missionListPagerAdapter$OnItemClickListener0) {
    }

    public void bmm() {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
    }

    public void iD(boolean z) {
        this.fzc.iD(z);
    }

    public void rP(int v) {
    }
}

