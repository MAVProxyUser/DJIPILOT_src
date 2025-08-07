package dji.sdk.media;

import dji.common.error.DJIError;

public class FetchMediaTask {
    public interface Callback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile arg1, FetchMediaTaskContent arg2, DJIError arg3);
    }

    protected FetchMediaTaskContent lHg;
    protected Callback lHh;
    protected MediaFile mediaFile;

    public FetchMediaTask(MediaFile mediaFile0, FetchMediaTaskContent fetchMediaTaskContent0) {
    }

    public FetchMediaTask(MediaFile mediaFile0, FetchMediaTaskContent fetchMediaTaskContent0, Callback fetchMediaTask$Callback0) {
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
    }

    protected FetchMediaTask dOt() {
        return new FetchMediaTask(this.mediaFile, this.lHg, this.lHh);
    }
}

