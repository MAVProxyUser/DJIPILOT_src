package com.dji.industry.pilot.flightbase.setting.accessory.speaker;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import dji.sdk.accessory.speaker.AudioFileInfo;
import io.reactivex.Observable;
import java.io.File;
import java.util.List;

public class SpeakerSettingContract {
    public interface Presenter extends BasePresenter {
        void Pg();

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioFileInfo arg1, File arg2);

        List aAM();

        boolean fr(String arg1);

        int getTotalSpace();

        String hf(String arg1);
    }

    public interface View extends BaseView {
    }

}

