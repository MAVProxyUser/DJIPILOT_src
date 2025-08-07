package dji.midware.media.muxer;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaFormat;
import dji.midware.media.MediaLogger;
import dji.midware.media.datacontainer.DynamicByteBuffer;
import java.io.IOException;
import java.nio.ByteBuffer;

public class FFMpegMuxer implements DJIMuxerInterface {
    static class AudioTrackFormat {
        int bitRate;
        int channels;
        long durationUs;
        int kWZ;
        byte[] kXa;
        int kXb;
        int sampleRate;

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class Status extends Enum {
        public static final enum Status kXc;
        public static final enum Status kXd;
        public static final enum Status kXe;
        public static final enum Status kXf;
        public static final enum Status kXg;
        private static final Status[] kXh;

        static {
            Status.kXc = new Status("StandBy", 0);
            Status.kXd = new Status("Initialized", 1);
            Status.kXe = new Status("TrackAdded", 2);
            Status.kXf = new Status("Muxing", 3);
            Status.kXg = new Status("Stopped", 4);
            Status.kXh = new Status[]{Status.kXc, Status.kXd, Status.kXe, Status.kXf, Status.kXg};
        }

        private Status(String s, int v) {
        }

        public static Status valueOf(String s) {
        }

        public static Status[] values() {
            return (Status[])Status.kXh.clone();
        }
    }

    static class VideoTrackFormat {
        long durationUs;
        int height;
        int kWZ;
        byte[] kXi;
        int kXj;
        int width;

    }

    private static boolean DEBUG;
    private static String TAG;
    private String filePath;
    private DynamicByteBuffer kWU;
    private Status kWV;
    private int kWW;
    AudioTrackFormat kWX;
    VideoTrackFormat kWY;

    static {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, long v1) {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public int addTrack(MediaFormat mediaFormat0) {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public int dCB() {
        return this.kWW;
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void release() {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void start() {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void stop() {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void wp(String s) throws IOException {
        synchronized(this) {
            if(this.kWV != Status.kXc) {
                MediaLogger.e(FFMpegMuxer.TAG, "Current status=" + this.kWV + ", op=Init()");
                return;
            }
            goto label_5;
        }
        return;
        try {
        label_5:
            MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FFMpegMuxer.DEBUG, FFMpegMuxer.TAG, "init");
            this.filePath = s;
            this.kWW = 0;
            this.kWV = Status.kXd;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }
}

