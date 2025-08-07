package com.dji.industry.pilot.flightbase.livevideo;

import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;

public class LiveVideoStream {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type LTE;
        public static final enum Type SDR;
        private static final Type[] dEG;

        static {
        }

        private Type(String s, int v) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    private final Type dED;
    private VideoStreamSource dEE;
    private boolean dEF;
    private final CameraIndex duJ;

    public LiveVideoStream(CameraIndex cameraIndex0) {
        this(cameraIndex0, VideoStreamSource.Camera);
    }

    public LiveVideoStream(CameraIndex cameraIndex0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
        this(Type.SDR, cameraIndex0, usbAccessoryService$VideoStreamSource0);
    }

    public LiveVideoStream(Type liveVideoStream$Type0, CameraIndex cameraIndex0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
        this.dED = liveVideoStream$Type0;
        this.duJ = cameraIndex0;
        this.dEE = usbAccessoryService$VideoStreamSource0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    public Type awI() {
    }

    public VideoStreamSource awJ() {
    }

    public boolean awK() {
    }

    public void dy(boolean z) {
    }

    public CameraIndex getCameraIndex() {
    }

    @Override
    public String toString() {
    }
}

