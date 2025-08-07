package com.dji.industry.pilot.playback;

import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.media.Media;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import io.reactivex.Observable;

public interface RemoteVideoPlayerContract {
    public interface Presenter extends com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract.Presenter {
        Observable Wwwwwwwwwwwwwwwwwwwwwwwwww(Media arg1);

        VideoStreamSource Z(CameraIndex arg1);

        boolean byF();

        Observable byW();

        Observable byX();

        Observable byY();

        Observable byZ();

        Observable uN(int arg1);
    }

    public interface View extends com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract.View {
    }

}

