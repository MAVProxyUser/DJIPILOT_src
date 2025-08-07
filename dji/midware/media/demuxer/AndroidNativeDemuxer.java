package dji.midware.media.demuxer;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.io.IOException;
import java.nio.ByteBuffer;

public class AndroidNativeDemuxer extends DemuxerBase implements DemuxerInterface {
    private static String TAG;
    MediaExtractor kTn;

    static {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public boolean advance() {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public int getSampleFlags() {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public long getSampleTime() {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public int getSampleTrackIndex() {
    }

    @Override  // dji.midware.media.demuxer.DemuxerBase, dji.midware.media.demuxer.DemuxerInterface
    public int getTrackCount() {
        return this.kTn.getTrackCount();
    }

    @Override  // dji.midware.media.demuxer.DemuxerBase, dji.midware.media.demuxer.DemuxerInterface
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

