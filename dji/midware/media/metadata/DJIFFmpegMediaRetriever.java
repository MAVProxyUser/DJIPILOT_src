package dji.midware.media.metadata;

import dji.midware.media.MediaLogger;
import dji.midware.natives.FPVController;
import java.util.HashMap;

public class DJIFFmpegMediaRetriever {
    private static final String KEY_DURATION;
    private static final String KEY_HEIGHT;
    private static final String KEY_ROTATION;
    private static final String KEY_WIDTH;
    private static final String TAG;
    private static final String kUj;
    private HashMap kUk;
    private String path;

    public void dBI() {
        if(this.kUk == null) {
            this.kUk = FPVController.jni_demuxer_getMetadata(this.path);
            MediaLogger.i("DJIFFmpegMediaRetriver", "metaData=" + this.kUk);
        }
    }

    public int dBJ() {
    }

    public float getFrameRate() {
    }

    public float getRotation() {
    }

    public int getVideoHeight() {
    }

    public int getVideoWidth() {
    }

    public void setDataSource(String s) {
    }
}

