package com.dji.industry.pilot.playback.ui.list;

import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.data.model.album.FilterSortBy;
import com.dji.industry.pilot.playback.data.model.album.FilterSortOrder;
import com.dji.industry.pilot.playback.data.model.album.FilterType;
import com.dji.industry.pilot.playback.ui.BaseMediaContract.MediaControlPresenter;
import com.dji.industry.pilot.playback.ui.BaseMediaContract.MediaControlView;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import java.util.List;

public interface MediaListContract {
    public interface Presenter extends MediaControlPresenter {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Album arg1);

        Album Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, StorageLocation arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortBy arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterType arg1);

        void bAn();

        void bBA();

        void bBz();

        StorageLocation getStorageLocation(int arg1);

        boolean kB(int arg1);

        boolean kC(int arg1);

        boolean vb(int arg1);
    }

    public interface View extends MediaControlView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album arg1);

        void ce(List arg1);

        void kM(String arg1);
    }

}

