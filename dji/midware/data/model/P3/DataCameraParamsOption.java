package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;

public class DataCameraParamsOption extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ParamsCMD extends Enum {
        public static final enum ParamsCMD SCREEN_NAIL_HD_SWITCH;
        public static final enum ParamsCMD UNKNOWN;
        private static final ParamsCMD[] kjA;
        private final int value;

        static {
        }

        private ParamsCMD(String s, int v, int v1) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamsCMD dataCameraParamsOption$ParamsCMD0) {
        }

        private boolean _equals(int v) {
        }

        public static ParamsCMD find(int v) {
        }

        public int value() {
            return this.value;
        }

        public static ParamsCMD valueOf(String s) {
        }

        public static ParamsCMD[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PreviewPhotoSize extends Enum {
        public static final enum PreviewPhotoSize DEFAULT;
        public static final enum PreviewPhotoSize LARGE;
        public static final enum PreviewPhotoSize MEDIUM;
        public static final enum PreviewPhotoSize SMALL;
        public static final enum PreviewPhotoSize UNKNOWN;
        public static final enum PreviewPhotoSize X_LARGE;
        public static final enum PreviewPhotoSize X_SMALL;
        private static final PreviewPhotoSize[] kjB;
        private final int value;

        static {
        }

        private PreviewPhotoSize(String s, int v, int v1) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreviewPhotoSize dataCameraParamsOption$PreviewPhotoSize0) {
        }

        private boolean _equals(int v) {
        }

        public static PreviewPhotoSize find(int v) {
        }

        public int value() {
        }

        public static PreviewPhotoSize valueOf(String s) {
        }

        public static PreviewPhotoSize[] values() {
        }
    }

    private byte data;
    private ParamsCMD kjs;
    private boolean kjt;
    private boolean kju;
    private static final int kjv;
    private static final int kjw;
    private static final int kjx;
    private static final int kjy;
    private static final int kjz;

    public DataCameraParamsOption() {
        this.kjt = false;
        this.kju = false;
    }

    public DataCameraParamsOption Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamsCMD dataCameraParamsOption$ParamsCMD0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreviewPhotoSize dataCameraParamsOption$PreviewPhotoSize0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean dqD() {
        return ParamsCMD.find(((Integer)this.get(3, 2, Integer.class)).intValue()) == ParamsCMD.SCREEN_NAIL_HD_SWITCH && ((int)(((Integer)this.get(5, 1, Integer.class)))) == 1;
    }

    public DataCameraParamsOption qW(boolean z) {
    }

    public DataCameraParamsOption qX(boolean z) {
    }

    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

