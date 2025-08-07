package com.dji.industry.pilot.flightbase.livevideo;

public class SingleCamLvProxyManager implements LiveVideoProxyManager {
    private final LiveVideoStream dDq;
    private VideoCameraManager dEO;

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraManager videoCameraManager0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraParam videoCameraParam0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void awH() {
        VideoCameraManager videoCameraManager0 = this.dEO;
        if(videoCameraManager0 != null) {
            videoCameraManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LiveVideoStream[]{this.dDq});
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void onCreate() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void onPause() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoProxyManager
    public void onResume() {
    }
}

