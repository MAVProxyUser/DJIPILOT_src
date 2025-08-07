package com.dji.industry.pilot.playback.ui.list;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.ui.list.adapter.MediaListAdapter;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class MediaListView extends ConstraintLayout {
    public interface OnLoadMoreListener {
        void onLoadMore();
    }

    public interface OnMediaClickListener {
        void onClick(Media arg1);
    }

    public interface OnMediaLongClickListener {
        void onLongClick(Media arg1);
    }

    public interface OnMediaSelectLitener {
        void onSelectChanged(Media arg1, boolean arg2);
    }

    private CompositeDisposable csJ;
    private static final int dfB;
    private OnMediaSelectLitener giA;
    private OnMediaLongClickListener giB;
    private OnLoadMoreListener giC;
    private boolean giD;
    private Presenter gif;
    private StickyHeaderLayout gix;
    private MediaListAdapter giy;
    private OnMediaClickListener giz;
    private RecyclerView mRecyclerView;

    public MediaListView(Context context0) {
    }

    public MediaListView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public MediaListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwww(Media media0) {
        this.giy.Wwwwwwwwwwwwwwwww(media0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListAdapter mediaListAdapter0, Media media0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListAdapter mediaListAdapter0, Media media0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaListAdapter mediaListAdapter0, Media media0, boolean z) {
    }

    private void bBJ() {
    }

    public boolean bBK() {
    }

    public void bBL() {
        this.giy.bBL();
    }

    public OnMediaClickListener getMediaClickListener() {
    }

    public OnMediaSelectLitener getMediaSelectListener() {
        return this.giA;
    }

    public Presenter getPresenter() {
    }

    public List getSelectedItems() {
        return this.giy.getSelectedItems();
    }

    private void ko(boolean z) {
    }

    public static void lambda$0qrY6LMFC7p8b2EmI31NkISv2T4(MediaListView mediaListView0, MediaListAdapter mediaListAdapter0, Media media0, boolean z) {
        mediaListView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaListAdapter0, media0, z);
    }

    public static void lambda$Hcs4CmABkZ_q2IJIMVOaCHZyIN0(MediaListView mediaListView0, MediaListAdapter mediaListAdapter0, Media media0) {
    }

    public static void lambda$WJKZBNq-GtYI4mzUjA2nfz4n_dA(MediaListView mediaListView0, boolean z) {
    }

    public static void lambda$tP7tGWP63tzeSo2XZYVTOlRNBFo(MediaListView mediaListView0, MediaListAdapter mediaListAdapter0, Media media0) {
    }

    public void notifyDataSetChanged() {
        this.giy.bBP();
        this.giy.notifyDataSetChanged();
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        CompositeDisposable compositeDisposable0 = this.csJ;
        if(compositeDisposable0 != null) {
            compositeDisposable0.dispose();
        }
        Presenter mediaListContract$Presenter0 = this.gif;
        if(mediaListContract$Presenter0 != null) {
            mediaListContract$Presenter0.bBA();
        }
        super.onDetachedFromWindow();
    }

    public void selectAll() {
    }

    public void setAlbum(Album album0) {
    }

    public void setIsDataLoading(boolean z) {
    }

    public void setMediaClickListener(OnMediaClickListener mediaListView$OnMediaClickListener0) {
    }

    public void setMediaLongClickListener(OnMediaLongClickListener mediaListView$OnMediaLongClickListener0) {
    }

    public void setMediaSelectListener(OnMediaSelectLitener mediaListView$OnMediaSelectLitener0) {
    }

    public void setOnLoadMoreListener(OnLoadMoreListener mediaListView$OnLoadMoreListener0) {
    }

    public void setPresenter(Presenter mediaListContract$Presenter0) {
    }

    public void setSelectionMode(boolean z) {
    }
}

