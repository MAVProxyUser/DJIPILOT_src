package com.dji.industry.pilot.playback.adapters;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.playback.PlayBackContract.Presenter;
import com.dji.industry.pilot.playback.util.MediaSignature;
import com.dji.industry.pilot.playback.util.ThemeHelper;
import java.util.ArrayList;

public class AlbumsAdapter extends Adapter {
    static class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        ImageView gdC;
        View gdD;
        TextView gdE;
        TextView gdF;
        View layout;

        ViewHolder(View view0) {
        }
    }

    private ThemeHelper gdA;
    private BitmapDrawable gdB;
    private Presenter gda;
    private ArrayList gdy;
    private View.OnLongClickListener gdz;
    private View.OnClickListener rt;

    public AlbumsAdapter(ArrayList arrayList0, Context context0) {
    }

    public void Wwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    public ViewHolder Wwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder albumsAdapter$ViewHolder0, Media media0) {
        Glide.Illlllllllllllllllllllll(albumsAdapter$ViewHolder0.gdC.getContext()).Ccccccccccc(media0.getThumbnail()).Ad().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskCacheStrategy.RESULT).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Priority.HIGH).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MediaSignature(media0)).zL().dt(0x7F080419).Wwww(this.gdB).dq(0x7F010031).Wwwwwwwwwwwwwwwwwwwwwwwwwww(albumsAdapter$ViewHolder0.gdC);  // drawable:ic_error
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter playBackContract$Presenter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder albumsAdapter$ViewHolder0, int v) {
    }

    public void bzg() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    public void setOnClickListener(View.OnClickListener view$OnClickListener0) {
    }

    public void setOnLongClickListener(View.OnLongClickListener view$OnLongClickListener0) {
    }
}

