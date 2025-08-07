package com.dji.industry.pilot.playback.ui.photogroup.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import com.dji.industry.pilot.playback.R.layout;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.album.FilterSortBy;
import com.dji.industry.pilot.playback.data.model.album.FilterSortOrder;
import dji.log.DJILog;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class PhotoGroupPagerAdapter extends PagerAdapter {
    public interface Callback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media arg1, boolean arg2);

        void onClickItem(Media arg1);
    }

    class ViewHolder {
        Disposable disposable;
        Media ghU;
        ImageView gjF;
        ImageView gjG;
        ImageView gjH;
        TextView gjI;
        final PhotoGroupPagerAdapter gjJ;
        View itemView;

        public ViewHolder(PhotoGroupPagerAdapter photoGroupPagerAdapter0, View view0) {
        }

        private void Kkkkkkkkkkkkk(Bitmap bitmap0) throws Exception {
        }

        public void Wwwwwwwwwwwwwwwwwwwwww(Media media0) {
        }

        public static void lambda$63OUpFJ8CStvcffaaqeJxa0iOXs(Throwable throwable0) {
        }

        public static void lambda$RTmoxFSTeaegbGCXl4grfoyL4Cc(ViewHolder photoGroupPagerAdapter$ViewHolder0, Bitmap bitmap0) {
        }

        private static void o(Throwable throwable0) throws Exception {
            DJILog.e(throwable0.getMessage(), new Object[0]);
        }

        public void recycle() {
        }
    }

    private List gel;
    protected FilterSortBy gfp;
    protected FilterSortOrder gfq;
    private Callback gjD;
    private List gjE;
    protected List gjv;

    private ViewHolder Wwwwwwwwww(Media media0) {
    }

    public void Wwwwwwwwwww(Media media0) {
    }

    public boolean Wwwwwwwwwwwwwwww(Media media0) {
        return this.gjv.contains(media0);
    }

    public void Wwwwwwwwwwwwwwwwww(Media media0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, Media media1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, ViewHolder photoGroupPagerAdapter$ViewHolder0, View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, ViewHolder photoGroupPagerAdapter$ViewHolder0, View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder photoGroupPagerAdapter$ViewHolder0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        if(v >= this.gel.size()) {
            return null;
        }
        Media media0 = (Media)this.gel.get(v);
        Object object0 = this.Xxxx(viewGroup0.getContext());
        object0.itemView.setTag(media0);
        viewGroup0.addView(object0.itemView);
        ((ViewHolder)object0).Wwwwwwwwwwwwwwwwwwwwww(media0);
        object0.itemView.setClickable(true);
        object0.itemView.setOnClickListener(new -..Lambda.PhotoGroupPagerAdapter.m8OpzCjS0OZU7Rch9s_415EOqKM(this, media0, ((ViewHolder)object0)));
        object0.gjH.setClickable(true);
        object0.gjH.setOnClickListener(new -..Lambda.PhotoGroupPagerAdapter.kvufE5L-Mb_2ikT-FqV5MZ-5ctk(this, media0, ((ViewHolder)object0)));
        object0.gjG.setVisibility((media0.isOriginExist() ? 0 : 8));
        object0.gjH.setSelected(this.Wwwwwwwwwwwwwwww(media0));
        this.gjE.add(object0);
        return object0;
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
        if((object0 instanceof ViewHolder)) {
            viewGroup0.removeView(((ViewHolder)object0).itemView);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ViewHolder)object0));
            this.gjE.remove(((ViewHolder)object0));
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback photoGroupPagerAdapter$Callback0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
    }

    private ViewHolder Xxxx(Context context0) {
        return new ViewHolder(this, LayoutInflater.from(context0).inflate(layout.item_photo_group_big, null, false));
    }

    public List bAf() {
    }

    public List bBY() {
    }

    public Callback bBZ() {
    }

    public void bT(List list0) {
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.gel.size();
    }

    @Override  // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object object0) {
    }

    public static void lambda$kvufE5L-Mb_2ikT-FqV5MZ-5ctk(PhotoGroupPagerAdapter photoGroupPagerAdapter0, Media media0, ViewHolder photoGroupPagerAdapter$ViewHolder0, View view0) {
    }

    public static void lambda$m8OpzCjS0OZU7Rch9s_415EOqKM(PhotoGroupPagerAdapter photoGroupPagerAdapter0, Media media0, ViewHolder photoGroupPagerAdapter$ViewHolder0, View view0) {
    }

    public static int lambda$mXrJyT4edATTuwtfUwgZUmu5jxA(Media media0, Media media1) {
    }
}

