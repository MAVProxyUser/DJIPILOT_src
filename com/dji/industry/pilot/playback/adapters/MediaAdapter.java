package com.dji.industry.pilot.playback.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.playback.PlayBackContract.Presenter;
import com.mikepenz.iconics.view.IconicsImageView;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;

public class MediaAdapter extends Adapter {
    static class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        ImageView gdR;
        ImageView gdS;
        ImageView gdT;
        View gdU;
        TextView gdV;
        IconicsImageView gdW;
        Disposable gdX;
        Media gdY;
        View layout;

        ViewHolder(View view0) {
        }
    }

    private Drawable byP;
    private Presenter gda;
    private View.OnLongClickListener gdz;
    private ArrayList medias;
    private View.OnClickListener rt;

    public MediaAdapter(ArrayList arrayList0, Context context0) {
    }

    public void Wwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    public ViewHolder Wwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0, Media media0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaAdapter mediaAdapter0, ImageView imageView0, Media media0, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter playBackContract$Presenter0) {
        this.gda = playBackContract$Presenter0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder mediaAdapter$ViewHolder0, int v) {

        class com.dji.industry.pilot.playback.adapters.MediaAdapter.1 implements Consumer {
            final Media gdO;
            final ViewHolder gdP;
            final MediaAdapter gdQ;

            com.dji.industry.pilot.playback.adapters.MediaAdapter.1(MediaAdapter mediaAdapter0, Media media0, ViewHolder mediaAdapter$ViewHolder0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwww(Media media0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    public void Xxxxxxxxxxx(Context context0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder recyclerView$ViewHolder0, int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ViewHolder)recyclerView$ViewHolder0), v);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    public void setOnClickListener(View.OnClickListener view$OnClickListener0) {
    }

    public void setOnLongClickListener(View.OnLongClickListener view$OnLongClickListener0) {
    }

    private int uP(int v) {
        if(v != ShootPhotoMode.HDR.value() && v != ShootPhotoMode.EHDR.value()) {
            if(v == ShootPhotoMode.HYPER_LIGHT.value()) {
                return 0x7F080729;  // drawable:playback_photo_hyper_light
            }
            return v == ShootPhotoMode.INTERVAL.value() ? 0x7F08072A : -1;  // drawable:playback_photo_interval
        }
        return 0x7F080728;  // drawable:playback_photo_hdr
    }
}

