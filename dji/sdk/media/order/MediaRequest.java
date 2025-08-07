package dji.sdk.media.order;

import dji.common.camera.SettingsDefinitions.StorageLocation;

public class MediaRequest {
    public static final class Builder {
        private int count;
        private MediaOrderType lIB;
        private MediaSizeOrder lIC;
        private MediaTimeOrder lID;
        private MediaFilter lIE;
        private int lIF;
        private StorageLocation lIG;

        public Builder SV(int v) {
        }

        public Builder SW(int v) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageLocation settingsDefinitions$StorageLocation0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFilter mediaFilter0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaOrderType mediaOrderType0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaSizeOrder mediaSizeOrder0) {
            this.lIC = mediaSizeOrder0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaTimeOrder mediaTimeOrder0) {
        }

        public static Builder dPm() {
        }

        public MediaRequest dPn() {
        }
    }

    private int count;
    private MediaOrderType lIB;
    private MediaSizeOrder lIC;
    private MediaTimeOrder lID;
    private MediaFilter lIE;
    private int lIF;
    private StorageLocation lIG;

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest mediaRequest0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest mediaRequest0, int v) {
    }

    static StorageLocation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest mediaRequest0, StorageLocation settingsDefinitions$StorageLocation0) {
    }

    static MediaFilter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest mediaRequest0, MediaFilter mediaFilter0) {
        mediaRequest0.lIE = mediaFilter0;
        return mediaFilter0;
    }

    static MediaOrderType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest mediaRequest0, MediaOrderType mediaOrderType0) {
    }

    static MediaSizeOrder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest mediaRequest0, MediaSizeOrder mediaSizeOrder0) {
    }

    static MediaTimeOrder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest mediaRequest0, MediaTimeOrder mediaTimeOrder0) {
    }

    public MediaOrderType dPh() {
    }

    public MediaSizeOrder dPi() {
    }

    public MediaTimeOrder dPj() {
        return this.lID;
    }

    public MediaFilter dPk() {
    }

    public StorageLocation dPl() {
    }

    public int getBeginIndex() {
        return this.lIF;
    }

    public int getCount() {
    }

    @Override
    public String toString() {
        return "beginIndex:" + this.lIF + ",timeOrder:" + this.lID + ",filter:" + this.lIE + ",sizeOrder:" + this.lIC + ",orderType:" + this.lIB + ",location:" + this.lIG + ",count:" + this.count;
    }
}

