package com.dji.industry.pilot.flightbase.livevideo;

import android.graphics.Bitmap;
import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.LensIndex;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;

public interface BaseLiveVideoContract {
    public interface Presenter extends BasePresenter {
        public interface OnGetLiveVideoScreenShotListener {
            void OnGetLiveVideoScreenShot(Bitmap arg1);
        }

        void Cccccccccc(int arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwww(Object arg1, int arg2, int arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, int arg2, int arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LensIndex arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex arg1, VideoStreamSource arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnGetLiveVideoScreenShotListener arg1);

        void ar(Object arg1);

        boolean avM();

        LensIndex avN();

        boolean avO();

        int avP();

        boolean avQ();

        boolean avR();

        void avS();

        void du(boolean arg1);

        CameraIndex getCameraIndex();

        String getCameraName();

        VideoStreamSource getStreamSource();

        int getVideoHeight();

        int getVideoWidth();

        void onDestroy();

        void onPause();

        void onResume();
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex arg1, VideoStreamSource arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex arg1, VideoStreamSource arg2);

        boolean avT();

        boolean avU();

        void dv(boolean arg1);

        void dw(boolean arg1);

        CameraIndex getCameraIndex();

        VideoStreamSource getVideoStreamSource();

        void onDestroy();

        void onPause();

        void onResume();

        void onVideoSizeChanged(int arg1, int arg2, int arg3, int arg4);

        void setLiveVideoStream(LiveVideoStream arg1);

        void setVisible(boolean arg1);
    }

}

