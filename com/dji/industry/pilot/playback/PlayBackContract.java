package com.dji.industry.pilot.playback;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.domain.model.Team;
import com.dji.industry.pilot.domain.model.media.Album;
import com.dji.industry.pilot.domain.model.media.Media;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.List;

public interface PlayBackContract {
    public interface Presenter extends BasePresenter {
        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Media arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media arg1, boolean arg2, Team arg3);

        Single aOw();

        boolean aZG();

        boolean apH();

        Observable by(List arg1);

        boolean byA();

        int byB();

        boolean byC();

        boolean byD();

        Observable byE();

        boolean byF();

        void byo();

        void byt();

        Observable byu();

        ArrayList byv();

        int byw();

        Album byx();

        void byy();

        boolean byz();

        void bz(List arg1);

        boolean isDownloadSupported();

        void kh(boolean arg1);

        void ki(boolean arg1);

        void uJ(int arg1);

        void uK(int arg1);
    }

    public interface View extends BaseView {
        void byG();

        void byc();
    }

}

