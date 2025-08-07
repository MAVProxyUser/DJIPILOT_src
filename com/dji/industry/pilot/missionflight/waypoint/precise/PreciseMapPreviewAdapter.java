package com.dji.industry.pilot.missionflight.waypoint.precise;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import com.bumptech.glide.Glide;
import java.util.ArrayList;
import java.util.List;

public class PreciseMapPreviewAdapter extends PagerAdapter {
    public interface ItemClickListener {
        void onItemClick(int arg1);
    }

    private ItemClickListener fSx;
    private List mData;

    public PreciseMapPreviewAdapter(ItemClickListener preciseMapPreviewAdapter$ItemClickListener0) {
        this.mData = new ArrayList();
        this.fSx = preciseMapPreviewAdapter$ItemClickListener0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(int v, View view0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        Object object0 = (ImageView)LayoutInflater.from(viewGroup0.getContext()).inflate(0x7F0D034D, viewGroup0, false);  // layout:view_item_precise_image_preview
        viewGroup0.addView(((View)object0));
        ((ImageView)object0).setOnClickListener(new -..Lambda.PreciseMapPreviewAdapter.m4OrT4jekqh-AJq3sKD9hTCBQSQ(this, v));
        PreciseImagePreviewModel preciseImagePreviewModel0 = (PreciseImagePreviewModel)this.mData.get(v);
        Glide.Illlllllllllllllllllllll(viewGroup0.getContext()).Ccccccccccc(preciseImagePreviewModel0.getUrl()).Ab().Wwwwwwwwwwwwwwwwwwwwwwwwwww(((ImageView)object0));
        return object0;
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object object0) {
        return -2;
    }

    public static void lambda$m4OrT4jekqh-AJq3sKD9hTCBQSQ(PreciseMapPreviewAdapter preciseMapPreviewAdapter0, int v, View view0) {
    }

    public void setData(List list0) {
    }
}

