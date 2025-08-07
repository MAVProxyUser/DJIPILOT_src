package com.dji.industry.pilot.domain.model.media;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;

public class Album implements Serializable {
    protected int count;
    protected int currentMediaIndex;
    protected ArrayList currentMedias;
    protected long id;
    protected FilterMode mLastFilterMode;
    protected ArrayList medias;
    protected String name;
    protected String path;
    protected boolean selected;
    protected ArrayList selectedMedias;
    protected AlbumSettings settings;

    public Album(String s, long v, String s1, int v1) {
    }

    public Album(ArrayList arrayList0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    public boolean addMedia(Media media0) {
        if(media0 == null) {
            return false;
        }
        this.medias.add(media0);
        switch(com.dji.industry.pilot.domain.model.media.Album.1.dpz[this.getFilterMode().ordinal()]) {
            case 1: {
                this.currentMedias.add(media0);
                return true;
            }
            case 2: {
                if(media0.isGif()) {
                    this.currentMedias.add(media0);
                    return true;
                }
                return true;
            }
            case 3: {
                if(media0.isImage()) {
                    this.currentMedias.add(media0);
                    return true;
                }
                return true;
            }
            case 4: {
                if(media0.isVideo()) {
                    this.currentMedias.add(media0);
                    return true;
                }
                return true;
            }
            default: {
                return true;
            }
        }
    }

    public boolean areMediaSelected() {
        return this.getSelectedCount() != 0;
    }

    public void clearSelectedPhotos() {
    }

    public boolean deleteCurrentMedia() {
    }

    public boolean deleteSelectedMedia() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public void filterMedias(FilterMode filterMode0) {
        this.settings.setFilterMode(filterMode0);
        this.getMedias();
    }

    public int getCount() {
    }

    public Media getCoverAlbum() {
    }

    public Media getCurrentMedia() {
    }

    public int getCurrentMediaIndex() {
        return this.currentMediaIndex;
    }

    public static Album getEmptyAlbum() {
    }

    public FilterMode getFilterMode() {
    }

    public long getId() {
    }

    public int getIndex(Media media0) {
    }

    public Media getMedia(int v) {
    }

    public ArrayList getMedias() {
    }

    public String getName() {
        return this.name;
    }

    public String getPath() {
    }

    public int getSelectedCount() {
    }

    public Media getSelectedMedia(int v) {
    }

    public ArrayList getSelectedMedia() {
    }

    public AlbumSettings getSettings() {
    }

    public boolean hasCustomCover() {
    }

    public boolean isHidden() {
    }

    public boolean isPinned() {
    }

    public boolean isSelected() {
    }

    private int mG(int v) {
    }

    public boolean renameCurrentMedia(String s) {
    }

    public void selectAllPhotos() {
    }

    public void selectAllPhotosUpTo(int v) {
    }

    public void setCurrentPhotoIndex(int v) {
        this.currentMediaIndex = v;
    }

    public void setCurrentPhotoIndex(Media media0) {
    }

    public void setDefaultSortingAscending(SortingOrder sortingOrder0) {
    }

    public void setDefaultSortingMode(SortingMode sortingMode0) {
        this.settings.setSortingMode(sortingMode0);
    }

    public void setId(long v) {
        this.id = v;
    }

    public void setName(String s) {
    }

    public void setPath(String s) {
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public ArrayList sortPhotos(ArrayList arrayList0) {
    }

    public void sortPhotos() {
        SortingOrder sortingOrder0 = this.settings.getSortingOrder();
        Collections.sort(this.currentMedias, MediaComparators.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.settings.getSortingMode(), sortingOrder0));
    }

    public int toggleSelectPhoto(Media media0) {
    }

    class com.dji.industry.pilot.domain.model.media.Album.1 {
        static final int[] dpz;

        static {
        }
    }

}

