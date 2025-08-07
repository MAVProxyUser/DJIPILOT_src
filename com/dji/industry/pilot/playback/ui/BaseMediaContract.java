package com.dji.industry.pilot.playback.ui;

import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.album.Album;
import io.reactivex.Single;
import java.io.File;
import java.util.List;

public interface BaseMediaContract {
    public interface BasePresenter {
        void Wwwwwwwwwwwwwwwwwwwwwwwwww(Media arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Media arg1);

        void bU(List arg1);

        void onStart();

        void onStop();

        void uJ(int arg1);

        void vr(int arg1);
    }

    public interface BaseView {
        Single Wwww(String arg1, String arg2, String arg3);

        Single Wwwwwwwwwwwwwww(String arg1, String arg2, String arg3, String arg4);

        Single Wwwwwwwwwwwwwwww(String arg1, String arg2, String arg3, String arg4);

        void Wwwwwwwwwwwwwwwwwwwwwww(List arg1, String arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(File arg1, String arg2);

        void bAR();

        void bAS();
    }

    public interface MediaControlPresenter extends BasePresenter {
        void Ow();

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album arg1, Media arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album arg1, List arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album arg1, Media arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album arg1, List arg2);
    }

    public interface MediaControlView extends BaseView {
        void R(float arg1);

        void Uuuuuuuuuuu(long arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album arg1);

        void bAT();

        void bAU();

        void bzH();

        void kl(boolean arg1);

        void onDownloadFail(String arg1);
    }

}

