package dji.midware.media.demuxer;

import android.media.MediaFormat;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

public class AACDemuxer implements DemuxerInterface {
    private static boolean DEBUG;
    private static final String TAG;
    private byte[] buffer;
    private boolean eos;
    private int frameSize;
    private BufferedInputStream kTl;
    private int kTm;

    static {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public boolean advance() {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public int dBr() {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public int dBs() {
        return 0;
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public int getSampleFlags() {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public long getSampleTime() {
        return 0L;
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public int getSampleTrackIndex() {
        return 0;
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public int getTrackCount() {
        return 0;
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public MediaFormat getTrackFormat(int v) {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public int readSampleData(ByteBuffer byteBuffer0, int v) {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public void release() {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public void seekTo(long v, int v1) {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public void selectTrack(int v) {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public void setDataSource(String s) throws IOException {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public void unselectTrack(int v) {
    }
}

