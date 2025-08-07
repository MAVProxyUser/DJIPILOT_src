package dji.ui.internal.advance;

import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.ui.R.drawable;

public class CameraResource {
    public static int[] mzA;
    public static int[] mzB;
    public static int[][] mzC;
    public static int[] mzx;
    public static byte[][] mzy;
    public static int[] mzz;

    static {
    }

    public static int[] dYV() {
    }

    public static int[] dYW() {
    }

    public static int[] dYX() {
        return new int[]{drawable.ic_photo_mode_nor, drawable.ic_photo_mode_hdr, drawable.ic_photo_mode_continuous, drawable.ic_photo_mode_aeb, drawable.ic_photo_mode_autotimer, drawable.ic_photo_mode_autotimer, drawable.ic_photo_mode_360, drawable.ic_photo_mode_continuous, drawable.ic_photo_mode_nor, drawable.ic_photo_mode_hdr, drawable.ic_photo_mode_hyper_light};
    }

    public static int[] dYY() {
    }

    public static int[] dYZ() {
    }

    public static int[] dZa() {
    }

    public static int[][] dZb() {
    }

    public static int[][] dZc() {
    }

    public static int dt(int v, int v1) {
        if(ShootPhotoMode.HDR.value() == v) {
            return drawable.ic_photo_mode_hdr;
        }
        if(ShootPhotoMode.BURST.value() == v) {
            switch(v1) {
                case 2: {
                    return drawable.ic_photo_mode_continuous_2;
                }
                case 5: {
                    return drawable.ic_photo_mode_continuous_5;
                }
                case 7: {
                    return drawable.ic_photo_mode_continuous_7;
                }
                case 10: {
                    return drawable.ic_photo_mode_continuous_10;
                }
                case 14: {
                    break;
                }
                default: {
                    return drawable.ic_photo_mode_continuous_3;
                }
            }
            return drawable.ic_photo_mode_continuous_14;
        }
        if(ShootPhotoMode.AEB.value() == v) {
            if(v1 == 7) {
                return drawable.ic_photo_mode_aeb_continuous_7;
            }
            return v1 == 5 ? drawable.ic_photo_mode_aeb_continuous_5 : drawable.ic_photo_mode_aeb_continuous_3;
        }
        if(ShootPhotoMode.INTERVAL.value() == v) {
            switch(v1) {
                case 1: {
                    return drawable.ic_photo_mode_timepause_1s;
                }
                case 2: {
                    return drawable.ic_photo_mode_timepause_2s;
                }
                case 3: {
                    return drawable.ic_photo_mode_timepause_3s;
                }
                case 4: {
                    return drawable.ic_photo_mode_timepause_4s;
                }
                case 7: {
                    return drawable.ic_photo_mode_timepause_7s;
                }
                case 10: {
                    return drawable.ic_photo_mode_timepause_10s;
                }
                case 15: {
                    return drawable.ic_photo_mode_timepause_15s;
                }
                case 20: {
                    return drawable.ic_photo_mode_timepause_20s;
                }
                case 30: {
                    return drawable.ic_photo_mode_timepause_30s;
                }
                case 60: {
                    break;
                }
                default: {
                    return drawable.ic_photo_mode_timepause_5s;
                }
            }
            return drawable.ic_photo_mode_timepause_60s;
        }
        if(ShootPhotoMode.EHDR.value() == v) {
            return drawable.ic_photo_mode_hdr;
        }
        if(ShootPhotoMode.HYPER_LIGHT.value() == v) {
            return drawable.ic_photo_mode_hyper_light;
        }
        if(ShootPhotoMode.PANORAMA.value() == v) {
            if(v1 == PhotoPanoramaMode.PANORAMA_MODE_SPHERE.value()) {
                return drawable.ic_photo_mode_pano_sphere;
            }
            if(v1 == PhotoPanoramaMode.PANORAMA_MODE_180.value()) {
                return drawable.ic_photo_mode_pano_180;
            }
            return v1 == PhotoPanoramaMode.PANORAMA_MODE_3X3.value() ? drawable.ic_photo_mode_pano_horizontal : drawable.ic_photo_mode_pano_vertical;
        }
        return drawable.ic_photo_mode_nor;
    }

    public static int du(int v, int v1) {
    }
}

