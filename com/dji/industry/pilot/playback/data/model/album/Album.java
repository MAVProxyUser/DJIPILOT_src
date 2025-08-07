package com.dji.industry.pilot.playback.data.model.album;

import com.dji.industry.pilot.playback.data.model.DataSourceLocation;
import com.dji.industry.pilot.playback.data.model.GroupMedia;
import com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.repository.MediaRepository;
import com.dji.industry.pilot.playback.utils.PlaybackUtils;
import io.reactivex.Completable;
import io.reactivex.Observable;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public abstract class Album {
    protected MediaRepository gee;
    protected List gel;
    protected DataSourceLocation ger;
    protected List gfl;
    protected List gfm;
    protected Map gfn;
    protected FilterType gfo;
    protected FilterSortBy gfp;
    protected FilterSortOrder gfq;
    protected int gfr;
    protected int gfs;
    protected String mName;

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    public SubAlbum Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder filterSortOrder0, Media media0, Media media1) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder filterSortOrder0, Media media0, Media media1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSourceLocation dataSourceLocation0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder filterSortOrder0, Media media0, Media media1) {
    }

    protected Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortBy filterSortBy0, FilterSortOrder filterSortOrder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortBy filterSortBy0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder filterSortOrder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterType filterType0) {
    }

    public List bAf() {
    }

    public List bAg() {
    }

    public DataSourceLocation bAh() {
        return this.ger;
    }

    public int bAi() {
    }

    public int bAj() {
        return this.gfs;
    }

    public FilterType bAk() {
    }

    public FilterSortBy bAl() {
    }

    public FilterSortOrder bAm() {
    }

    public void bAn() {
        synchronized(this) {
            this.gel.clear();
            if(this.gfl == null) {
                PlaybackUtils.LOGE(("album= " + this.getName() + " mOriginMediaList is null"));
                return;
            }
            goto label_6;
        }
        return;
        try {
        label_6:
            this.gel.addAll(this.gfl);
            if(!this.gee.Wwwwwwwwwwwwwwwwwwwwww(this.ger)) {
                this.bAo();
                this.sort();
            }
            this.bAp();
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    protected void bAo() {
    }

    protected void bAp() {
    }

    public Completable bAq() {
    }

    public Completable bAr() {
    }

    public Observable bAs() {
        return Observable.just(AlbumConnectionState.bAv());
    }

    public void bN(List list0) {
    }

    protected void bO(List list0) {
    }

    public Completable bP(List list0) {
        return Completable.ehq();
    }

    public int getCount() {
    }

    public String getName() {
    }

    public boolean isLastFile() {
    }

    protected void km(boolean z) {
        if((this.gee.Wwwwwwwwwwwwwwwwwwwwww(this.ger)) && (z) && this.gfl.size() != 0) {
            Media media0 = (Media)this.gfl.get(this.gfl.size() - 1);
            if((media0 instanceof GroupMedia)) {
                ((GroupMedia)media0).setIsLastFile(true);
                return;
            }
            if((media0 instanceof HyperAnalyticGroupMedia)) {
                ((HyperAnalyticGroupMedia)media0).setIsLastFile(true);
                return;
            }
            media0.setIsLastFile(true);
        }
    }

    public static int lambda$0jbJ9wPU8KAv_Yu-1lvor9REtJo(FilterSortOrder filterSortOrder0, Media media0, Media media1) {
        return Album.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(filterSortOrder0, media0, media1);
    }

    public static int lambda$2UsGhxjCbn9g8wl-oPoQRs4fMDs(FilterSortOrder filterSortOrder0, Media media0, Media media1) {
        return Album.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(filterSortOrder0, media0, media1);
    }

    public static int lambda$IbmwvNZ0agvvtfRJ5mIbJL1xnlM(FilterSortOrder filterSortOrder0, Media media0, Media media1) {
    }

    public void setName(String s) {
    }

    protected void sort() {
    }

    public void uX(int v) {
    }

    public void uY(int v) {
        this.gfs = v;
    }

    class com.dji.industry.pilot.playback.data.model.album.Album.1 {
        static final int[] gft;

        static {
        }
    }

}

