package dji.midware.media.demuxer;

import android.media.MediaFormat;
import java.io.IOException;
import java.nio.ByteBuffer;

public interface DemuxerInterface {
    boolean advance();

    int dBr();

    int dBs();

    int getSampleFlags();

    long getSampleTime();

    int getSampleTrackIndex();

    int getTrackCount();

    MediaFormat getTrackFormat(int arg1);

    int readSampleData(ByteBuffer arg1, int arg2);

    void release();

    void seekTo(long arg1, int arg2);

    void selectTrack(int arg1);

    void setDataSource(String arg1) throws IOException;

    void unselectTrack(int arg1);
}

