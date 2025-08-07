package com.dji.industry.pilot.playback.data.model;

import dji.common.camera.SettingsDefinitions.FlatCameraMode;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ShootPhotoMode extends Enum {
    public static final enum ShootPhotoMode AEB;
    public static final enum ShootPhotoMode BURST;
    public static final enum ShootPhotoMode EHDR;
    public static final enum ShootPhotoMode HDR;
    public static final enum ShootPhotoMode HYPER_LAPSE;
    public static final enum ShootPhotoMode HYPER_LIGHT;
    public static final enum ShootPhotoMode INTERVAL;
    public static final enum ShootPhotoMode PANORAMA;
    public static final enum ShootPhotoMode RAW_BURST;
    public static final enum ShootPhotoMode SHALLOW_FOCUS;
    public static final enum ShootPhotoMode SINGLE;
    public static final enum ShootPhotoMode SUPER_RESOLUTION;
    public static final enum ShootPhotoMode TIME_LAPSE;
    public static final enum ShootPhotoMode UNKNOWN;
    private static final ShootPhotoMode[] gfi;
    private int mValue;

    static {
    }

    private ShootPhotoMode(String s, int v, int v1) {
    }

    public static ShootPhotoMode find(FlatCameraMode settingsDefinitions$FlatCameraMode0) {
    }

    public static ShootPhotoMode find(dji.common.camera.SettingsDefinitions.ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
        ShootPhotoMode shootPhotoMode0 = ShootPhotoMode.UNKNOWN;
        ShootPhotoMode[] arr_shootPhotoMode = ShootPhotoMode.values();
        for(int v = 0; v < arr_shootPhotoMode.length; ++v) {
            ShootPhotoMode shootPhotoMode1 = arr_shootPhotoMode[v];
            if(shootPhotoMode1.mValue == settingsDefinitions$ShootPhotoMode0.value()) {
                shootPhotoMode0 = shootPhotoMode1;
            }
        }
        return shootPhotoMode0;
    }

    public static ShootPhotoMode valueOf(String s) {
    }

    public static ShootPhotoMode[] values() {
    }
}

