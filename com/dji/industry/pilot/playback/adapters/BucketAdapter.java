package com.dji.industry.pilot.playback.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.playback.PlayBackContract.Presenter;
import com.dji.industry.pilot.playback.view.SquareImageView;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.List;

public class BucketAdapter extends Adapter {
    class BucketViewHolder extends ViewHolder implements View.OnClickListener {
        private ViewGroup adU;
        final BucketAdapter gdK;
        TextView gdL;
        SquareImageView gdM;
        AppCompatRadioButton gdN;

        public BucketViewHolder(BucketAdapter bucketAdapter0, Context context0, ViewGroup viewGroup0, View view0) {
        }

        private void Wwwww(ViewGroup viewGroup0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }

    public interface OnRecyclerViewItemClickListener {
        void onItemClick(View arg1, int arg2);
    }

    private LayoutInflater QQOOOOOOOOO;
    private int coF;
    private List gdG;
    private Drawable gdH;
    private OnRecyclerViewItemClickListener gdI;
    private Presenter gda;
    private CompositeDisposable mCompositeDisposable;
    private Context mContext;

    public BucketAdapter(Context context0, List list0) {
        this.mContext = context0;
        this.gdG = list0;
        this.gdH = ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, 0x7F0806F3);  // drawable:pic_album_place_holder
        this.QQOOOOOOOOO = LayoutInflater.from(context0);
        this.mCompositeDisposable = new CompositeDisposable();
    }

    public BucketViewHolder Wwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0, String s) {
        Glide.Illlllllllllllllllllllll(imageView0.getContext()).Ccccccccccc(s).Ad().zL().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskCacheStrategy.NONE).IIlllllll(0.5f).Wwww(this.gdH).dq(0x7F010031).Wwwwwwwwwwwwwwwwwwwwwwwwwww(imageView0);  // anim:fade_in
    }

    static OnRecyclerViewItemClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BucketAdapter bucketAdapter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter playBackContract$Presenter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BucketViewHolder bucketAdapter$BucketViewHolder0, int v) {

        class com.dji.industry.pilot.playback.adapters.BucketAdapter.1 implements Consumer {
            final BucketViewHolder gdJ;
            final BucketAdapter gdK;

            com.dji.industry.pilot.playback.adapters.BucketAdapter.1(BucketAdapter bucketAdapter0, BucketViewHolder bucketAdapter$BucketViewHolder0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwww(Media media0) throws Exception {
                SquareImageView squareImageView0 = this.gdJ.gdM;
                String s = media0.getThumbnail();
                this.gdK.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(squareImageView0, s);
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRecyclerViewItemClickListener bucketAdapter$OnRecyclerViewItemClickListener0) {
    }

    public void destroy() {
        CompositeDisposable compositeDisposable0 = this.mCompositeDisposable;
        if(compositeDisposable0 != null) {
            compositeDisposable0.dispose();
        }
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((BucketViewHolder)recyclerView$ViewHolder0), v);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    public void uO(int v) {
    }
}

