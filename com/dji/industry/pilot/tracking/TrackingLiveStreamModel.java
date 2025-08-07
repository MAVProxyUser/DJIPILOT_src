package com.dji.industry.pilot.tracking;

import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.LensIndex;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoDisplay;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoStream;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;

public class TrackingLiveStreamModel {
    public interface CameraListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LensIndex arg1);

        void tooSimple(CameraIndex arg1);
    }

    private LensIndex dDh;
    private CameraIndex duJ;
    private CameraListener goA;
    private LiveVideoDisplay goB;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraListener trackingLiveStreamModel$CameraListener0) {
    }

    private void aa(CameraIndex cameraIndex0) {
    }

    public CameraIndex getCameraIndex() {
    }

    public static void lambda$P1iuZ3qNWx8lefKbMXFE5I3tfts(TrackingLiveStreamModel trackingLiveStreamModel0, LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    @Subscribe(tags = {@Tag("tag_update_live_video_panel")}, thread = EventThread.MAIN_THREAD)
    public void onEventUpdateCameraSettingPanel(SimpleEvent simpleEvent0) {
        this.dDh = LensIndex.find(simpleEvent0.getCameraIndex());
        CameraListener trackingLiveStreamModel$CameraListener0 = this.goA;
        if(trackingLiveStreamModel$CameraListener0 != null) {
            trackingLiveStreamModel$CameraListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dDh);
        }
    }

    public void onStop() {
    }
}

