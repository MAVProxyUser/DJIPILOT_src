package dji.midware.media.muxer;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaFormat;
import java.io.IOException;
import java.nio.ByteBuffer;

public interface DJIMuxerInterface {
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, ByteBuffer arg2, MediaCodec.BufferInfo arg3, long arg4);

    int addTrack(MediaFormat arg1);

    int dCB();

    void release();

    void start();

    void stop();

    void wp(String arg1) throws IOException;
}

