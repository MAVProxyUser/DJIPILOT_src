package com.dji.industry.pilot.speaker;

import com.dji.industry.pandora.uikit.mvp.BaseView;
import java.util.List;
import java.util.Map;

public interface VoiceImportContract {
    public interface Presenter extends com.dji.industry.pilot.filepicker.FilePickerContract.Presenter {
        void Pg();

        void bDa();
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long arg1, long arg2, int arg3, int arg4);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, List arg2, Map arg3);

        void bCW();

        void bCX();

        void onCanceled();

        void onError(int arg1);
    }

}

