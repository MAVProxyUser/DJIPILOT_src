package com.dji.industry.pilot.playback.adapters;

import android.util.SparseArray;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.dji.industry.pilot.playback.PlayBackContract.Presenter;
import com.dji.industry.pilot.playback.fragments.SpherePanoramaFragment.SpherePanoramaCallback;
import java.util.ArrayList;

public class MediaPagerAdapter extends FragmentStatePagerAdapter {
    private ArrayList gdZ;
    private Presenter gda;
    private View.OnClickListener gea;
    private SparseArray geb;
    private SpherePanoramaCallback gec;

    public MediaPagerAdapter(FragmentManager fragmentManager0, ArrayList arrayList0) {
    }

    public void Wwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View.OnClickListener view$OnClickListener0) {
    }

    @Override  // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v) {
    }

    @Override  // androidx.fragment.app.FragmentStatePagerAdapter
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    @Override  // androidx.fragment.app.FragmentStatePagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter playBackContract$Presenter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaCallback spherePanoramaFragment$SpherePanoramaCallback0) {
        this.gec = spherePanoramaFragment$SpherePanoramaCallback0;
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object object0) {
    }

    public Fragment uQ(int v) {
    }
}

