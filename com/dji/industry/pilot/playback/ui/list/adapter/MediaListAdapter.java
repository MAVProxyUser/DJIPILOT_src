package com.dji.industry.pilot.playback.ui.list.adapter;

import android.graphics.Bitmap;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pilot.playback.R.drawable;
import com.dji.industry.pilot.playback.R.id;
import com.dji.industry.pilot.playback.data.functions.RetryWhenUtils;
import com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.utils.FormatUtils;
import com.dji.industry.pilot.playback.utils.PlaybackUtils;
import com.dji.industry.pilot.playback.utils.ResourceUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class MediaListAdapter extends Adapter implements HeaderAdapter {
    static class BlankLineObject {
        private BlankLineObject() {
        }

        BlankLineObject(com.dji.industry.pilot.playback.ui.list.adapter.MediaListAdapter.1 mediaListAdapter$10) {
        }
    }

    static class BottomLoadMoreHolder extends ViewHolder {
        private ProgressBar giW;

        public BottomLoadMoreHolder(View view0) {
        }

        public void kp(boolean z) {
        }
    }

    static class BottomViewHolder extends ViewHolder {
        public BottomViewHolder(View view0) {
        }
    }

    static class HeaderViewHolder extends ViewHolder {
        private TextView giX;

        public HeaderViewHolder(View view0) {
        }

        public void update(String s) {
        }
    }

    static class ImageViewHolder extends ViewHolder {
        public interface OnClickListener {
            void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageViewHolder arg1);

            void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageViewHolder arg1);
        }

        private Disposable disposable;
        private ImageView gdR;
        private Media ghU;
        private ImageView giY;
        private ImageView giZ;
        private ImageView gja;
        private TextView gjb;
        private View gjc;
        private Disposable gjd;

        public ImageViewHolder(View view0) {
            super(view0);
            this.gdR = (ImageView)view0.findViewById(id.image_view);
            this.giY = (ImageView)view0.findViewById(id.left_top_icon);
            this.giZ = (ImageView)view0.findViewById(id.left_bottom_icon);
            this.gjb = (TextView)view0.findViewById(id.left_bottom_text);
            this.gja = (ImageView)view0.findViewById(id.right_top_icon);
            this.gjc = view0.findViewById(id.shadow_view);
        }

        private void Kkkkkkkkkkkkkkk(Bitmap bitmap0) throws Exception {
            this.gdR.setImageBitmap(bitmap0);
            this.gdR.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }

        public void Wwwwwwww(boolean z, boolean z1) {
        }

        static Media Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageViewHolder mediaListAdapter$ImageViewHolder0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnClickListener mediaListAdapter$ImageViewHolder$OnClickListener0, View view0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, OnClickListener mediaListAdapter$ImageViewHolder$OnClickListener0) {
            this.giY.setVisibility(8);
            this.giZ.setVisibility(8);
            this.gjb.setVisibility(8);
            this.gjc.setVisibility(8);
            if(media0.isVideo()) {
                this.giZ.setVisibility(8);
                this.gjb.setVisibility(0);
                this.gjb.setText(FormatUtils.vG(((int)media0.getDurationInSeconds())));
                this.gjc.setVisibility(0);
            }
            else if(ResourceUtils.Wwwwww(media0) != 0) {
                this.giZ.setVisibility(0);
                this.giZ.setImageResource(ResourceUtils.Wwwwww(media0));
                this.gjc.setVisibility(0);
            }
            Disposable disposable0 = this.gjd;
            if(disposable0 != null) {
                disposable0.dispose();
            }
            if((media0 instanceof HyperAnalyticGroupMedia)) {
                this.gjd = ((HyperAnalyticGroupMedia)media0).isSubImagesExist().observeOn(AndroidSchedulers.eiu()).filter(-..Lambda.MediaListAdapter.ImageViewHolder.bejWZR-mnTAlQmZGkZW_adr5qV4.INSTANCE).subscribe(new -..Lambda.MediaListAdapter.ImageViewHolder.mQmWyGe5D7NdMsR7Y0ADckcBcNg(this));
            }
            else if(media0.isOriginExist()) {
                this.giY.setVisibility(0);
            }
            this.itemView.setClickable(true);
            this.itemView.setOnClickListener(new -..Lambda.MediaListAdapter.ImageViewHolder.dTdSfOeOaq7MfE2Ijyhr4aUnAXc(this, mediaListAdapter$ImageViewHolder$OnClickListener0));
            this.itemView.setOnLongClickListener(new View.OnLongClickListener(mediaListAdapter$ImageViewHolder$OnClickListener0) {
                final OnClickListener gje;
                final ImageViewHolder gjf;

                @Override  // android.view.View$OnLongClickListener
                public boolean onLongClick(View view0) {
                }
            });
            this.ghU = media0;
            Disposable disposable1 = this.disposable;
            if(disposable1 != null) {
                disposable1.dispose();
            }
            if(!media0.isThumbnailExist()) {
                this.gdR.setScaleType(ImageView.ScaleType.CENTER);
                this.gdR.setImageResource((media0.isVideo() ? drawable.playback_video_placeholder : drawable.playback_img_placeholder));
            }
            this.disposable = media0.getThumbnail().retryWhen(RetryWhenUtils.uU(5)).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.MediaListAdapter.ImageViewHolder.AZW4_WqUga6t_QguPc3jSutLybU(this), -..Lambda.MediaListAdapter.ImageViewHolder.VMqTpsDbC7MLNVM7pUKfNsUk5oY.INSTANCE);
        }

        private static boolean cA(Boolean boolean0) throws Exception {
        }

        private void cz(Boolean boolean0) throws Exception {
        }

        private static void j(Throwable throwable0) throws Exception {
            PlaybackUtils.LOGE(throwable0.toString());
        }

        public static void lambda$AZW4_WqUga6t_QguPc3jSutLybU(ImageViewHolder mediaListAdapter$ImageViewHolder0, Bitmap bitmap0) {
        }

        public static void lambda$VMqTpsDbC7MLNVM7pUKfNsUk5oY(Throwable throwable0) {
        }

        public static boolean lambda$bejWZR-mnTAlQmZGkZW_adr5qV4(Boolean boolean0) {
        }

        public static void lambda$dTdSfOeOaq7MfE2Ijyhr4aUnAXc(ImageViewHolder mediaListAdapter$ImageViewHolder0, OnClickListener mediaListAdapter$ImageViewHolder$OnClickListener0, View view0) {
        }

        public static void lambda$mQmWyGe5D7NdMsR7Y0ADckcBcNg(ImageViewHolder mediaListAdapter$ImageViewHolder0, Boolean boolean0) {
        }
    }

    static class LoadingObject {
        private LoadingObject() {
        }

        LoadingObject(com.dji.industry.pilot.playback.ui.list.adapter.MediaListAdapter.1 mediaListAdapter$10) {
        }
    }

    public interface OnItemClickListener {
        void onClick(MediaListAdapter arg1, Media arg2);
    }

    public interface OnItemLongClickListener {
        void onLongClick(MediaListAdapter arg1, Media arg2);
    }

    public interface OnItemSelectListener {
        void onSelectedChanged(MediaListAdapter arg1, Media arg2, boolean arg3);
    }

    public interface OnLoadMoreListener {
        void onLoadMore(boolean arg1);
    }

    private static final int VIEW_TYPE_HEADER;
    private List cgA;
    private Album ghd;
    private static final int giJ;
    private static final int giK;
    private static final int giL;
    private List giM;
    private List giN;
    private boolean giO;
    private OnItemClickListener giP;
    private OnItemSelectListener giQ;
    private OnItemLongClickListener giR;
    private OnLoadMoreListener giS;

    public MediaListAdapter(Album album0) {
    }

    public HeaderViewHolder Www(ViewGroup viewGroup0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.adapter.HeaderAdapter
    public ViewHolder Wwww(ViewGroup viewGroup0) {
        return this.Www(viewGroup0);
    }

    public void Wwwwwwwwwwwwwwwww(Media media0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.adapter.HeaderAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    static OnItemLongClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListAdapter mediaListAdapter0) {
    }

    static OnItemSelectListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListAdapter mediaListAdapter0) {
    }

    static OnItemClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListAdapter mediaListAdapter0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListAdapter mediaListAdapter0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListAdapter mediaListAdapter0) {
        return mediaListAdapter0.giO;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HeaderViewHolder mediaListAdapter$HeaderViewHolder0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnItemClickListener mediaListAdapter$OnItemClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnItemLongClickListener mediaListAdapter$OnItemLongClickListener0) {
        this.giR = mediaListAdapter$OnItemLongClickListener0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnItemSelectListener mediaListAdapter$OnItemSelectListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLoadMoreListener mediaListAdapter$OnLoadMoreListener0) {
    }

    public boolean bBK() {
        return this.giO;
    }

    public void bBL() {
        if(!this.giO) {
            return;
        }
        this.giN.clear();
        this.notifyDataSetChanged();
    }

    public Album bBO() {
        return this.ghd;
    }

    public void bBP() {
    }

    private void bBQ() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
        return this.cgA.size();
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public long getItemId(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemViewType(int v) {
    }

    public List getSelectedItems() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView0) {

        class com.dji.industry.pilot.playback.ui.list.adapter.MediaListAdapter.2 extends SpanSizeLookup {
            final MediaListAdapter giU;
            final GridLayoutManager giV;

            com.dji.industry.pilot.playback.ui.list.adapter.MediaListAdapter.2(MediaListAdapter mediaListAdapter0, GridLayoutManager gridLayoutManager0) {
            }

            @Override  // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
            public int getSpanSize(int v) {
            }
        }

    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
        if((recyclerView$ViewHolder0 instanceof HeaderViewHolder)) {
            ((HeaderViewHolder)recyclerView$ViewHolder0).update(((String)this.cgA.get(v)));
            return;
        }
        if((recyclerView$ViewHolder0 instanceof ImageViewHolder)) {
            Media media0 = (Media)this.cgA.get(v);
            ((ImageViewHolder)recyclerView$ViewHolder0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(media0, new OnClickListener(media0) {
                final Media giT;
                final MediaListAdapter giU;

                @Override  // com.dji.industry.pilot.playback.ui.list.adapter.MediaListAdapter$ImageViewHolder$OnClickListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageViewHolder mediaListAdapter$ImageViewHolder0) {
                }

                @Override  // com.dji.industry.pilot.playback.ui.list.adapter.MediaListAdapter$ImageViewHolder$OnClickListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageViewHolder mediaListAdapter$ImageViewHolder0) {
                }
            });
            ((ImageViewHolder)recyclerView$ViewHolder0).Wwwwwwww(this.giO, this.giN.contains(media0));
            return;
        }
        if((recyclerView$ViewHolder0 instanceof BottomLoadMoreHolder)) {
            int v1 = 0;
            Album album0 = this.ghd;
            if(album0 != null) {
                List list0 = album0.bAf();
                if(v - 1 <= this.cgA.size() && list0.size() > 0) {
                    Object object0 = list0.get(list0.size() - 1);
                    if((object0 instanceof Media)) {
                        v1 = ((Media)object0).isLastFile();
                    }
                }
                if(list0.size() == 0) {
                    v1 = 1;
                }
            }
            ((BottomLoadMoreHolder)recyclerView$ViewHolder0).kp(((boolean)v1));
            this.giS.onLoadMore(((boolean)(v1 ^ 1)));
        }
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    public void selectAll() {
        if(this.giO) {
            Album album0 = this.ghd;
            if(album0 != null) {
                for(Object object0: album0.bAf()) {
                    Media media0 = (Media)object0;
                    if(this.giN.contains(media0)) {
                        continue;
                    }
                    this.giN.add(media0);
                }
                this.notifyDataSetChanged();
            }
        }
    }

    public void setAlbum(Album album0) {
    }

    public void setSelectionMode(boolean z) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.adapter.HeaderAdapter
    public boolean vw(int v) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.list.adapter.HeaderAdapter
    public int vx(int v) {
    }
}

