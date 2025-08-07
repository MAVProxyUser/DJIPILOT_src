package com.dji.industry.pilot.utils;

import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;

public class GimbalSourceItemState {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GimbalSourceUsed extends Enum {
        public static final enum GimbalSourceUsed RC_A;
        public static final enum GimbalSourceUsed RC_A_B;
        public static final enum GimbalSourceUsed RC_B;
        public static final enum GimbalSourceUsed RC_None;
        private static final GimbalSourceUsed[] gDC;

        static {
        }

        private GimbalSourceUsed(String s, int v) {
            super(s, v);
        }

        public static GimbalSourceUsed valueOf(String s) {
        }

        public static GimbalSourceUsed[] values() {
        }
    }

    private CameraIndex duJ;
    private GimbalSourceUsed gDA;

    public void Wwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    public void Wwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalSourceUsed gimbalSourceItemState$GimbalSourceUsed0) {
        this.gDA = gimbalSourceItemState$GimbalSourceUsed0;
    }

    public GimbalSourceUsed bNp() {
    }

    public CameraIndex getCameraIndex() {
    }

    public void setCameraIndex(CameraIndex cameraIndex0) {
    }

    @Override
    public String toString() {
    }

    class com.dji.industry.pilot.utils.GimbalSourceItemState.1 {
        static final int[] gDB;

        static {
        }
    }

}

