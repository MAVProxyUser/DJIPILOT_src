package com.dji.industry.pilot.flightbase.setting.hd.items;

import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;

public class VideoStreamSourceHolder {
    private VideoStreamSource dDi;
    private static final VideoStreamSourceHolder eaE;

    static {
        VideoStreamSourceHolder.eaE = new VideoStreamSourceHolder();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoStreamSource usbAccessoryService$VideoStreamSource0) {
        this.dDi = usbAccessoryService$VideoStreamSource0;
    }

    public static VideoStreamSourceHolder getInstance() {
        return VideoStreamSourceHolder.eaE;
    }

    public VideoStreamSource getStreamSource() {
        return this.dDi;
    }
}

