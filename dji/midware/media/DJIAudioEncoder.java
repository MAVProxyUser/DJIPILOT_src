package dji.midware.media;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

public class DJIAudioEncoder implements DJIAudioRecordListenter {
    public interface DJIAudioEncoderListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFormat arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFormat arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer arg1, MediaCodec.BufferInfo arg2, long arg3);
    }

    private static final String MIME_TYPE;
    private static final String TAG;
    private MediaCodec.BufferInfo cbI;
    public static final int kML;
    public static final int kMM;
    protected static final int kMN;
    private static DJIAudioEncoder kMO;
    private MediaCodec kMP;
    private boolean kMQ;
    private long kMR;
    private Object kMS;
    private DJIAudioEncoderListener kMT;
    private AtomicBoolean kMU;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, int v2, int v3) {
        arr_b[0] = -1;
        arr_b[1] = -7;
        arr_b[2] = (byte)((v1 - 1 << 6) + (v2 << 2) + (v3 >> 2));
        arr_b[3] = (byte)(((v3 & 3) << 6) + (v >> 11));
        arr_b[4] = (byte)((v & 0x7FF) >> 3);
        arr_b[5] = (byte)(((v & 7) << 5) + 0x1F);
        arr_b[6] = -4;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFormat mediaFormat0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFormat mediaFormat0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAudioEncoderListener dJIAudioEncoder$DJIAudioEncoderListener0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, int v, long v1) {
        Object object0 = this.kMS;
        synchronized(object0) {
            if(this.kMP == null) {
                return false;
            }
            if(this.kMU.get()) {
                return false;
            }
            ByteBuffer[] arr_byteBuffer = this.kMP.getInputBuffers();
            int v2 = this.kMP.dequeueInputBuffer(10000L);
            if(v2 >= 0) {
                ByteBuffer byteBuffer1 = arr_byteBuffer[v2];
                byteBuffer1.clear();
                if(byteBuffer0 != null) {
                    if(byteBuffer0.remaining() > byteBuffer1.remaining()) {
                        byteBuffer0.limit(byteBuffer0.position() + byteBuffer1.remaining());
                    }
                    byteBuffer1.put(byteBuffer0);
                }
                if(v <= 0) {
                    this.kMP.queueInputBuffer(v2, 0, 0, v1, 4);
                }
                else {
                    this.kMP.queueInputBuffer(v2, 0, v, v1, 0);
                }
            }
            if(this.kMT == null) {
                return false;
            }
            ByteBuffer[] arr_byteBuffer1 = this.kMP.getOutputBuffers();
            do {
                int v3 = this.kMP.dequeueOutputBuffer(this.cbI, 0L);
                switch(v3) {
                    case -3: {
                        arr_byteBuffer1 = this.kMP.getOutputBuffers();
                        break;
                    }
                    case -2: {
                        MediaFormat mediaFormat0 = this.kMP.getOutputFormat();
                        this.kMT.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFormat0);
                        break;
                    }
                    case -1: {
                        break;
                    }
                    default: {
                        if(v3 >= 0) {
                            if(!this.kMQ) {
                                this.kMQ = true;
                                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kMP.getOutputFormat());
                            }
                            ByteBuffer byteBuffer2 = arr_byteBuffer1[v3];
                            if((this.cbI.flags & 2) != 0) {
                                this.cbI.size = 0;
                            }
                            if(this.cbI.size != 0 && this.kMT != null) {
                                MediaCodec.BufferInfo mediaCodec$BufferInfo0 = this.cbI;
                                mediaCodec$BufferInfo0.presentationTimeUs = this.dzN();
                                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byteBuffer2, this.cbI, this.dzN());
                                this.kMR = this.cbI.presentationTimeUs;
                            }
                            this.kMP.releaseOutputBuffer(v3, false);
                        }
                    }
                }
            }
            while(v3 >= 0);
            return true;
        }
    }

    public void destroy() {
    }

    public void dzM() throws IOException {
    }

    private long dzN() {
    }

    public static DJIAudioEncoder getInstance() {
    }

    @Override  // dji.midware.media.DJIAudioRecordWrapper$DJIAudioRecordListenter
    public void onAudioDataRead(ByteBuffer byteBuffer0, int v) {
    }

    @Override  // dji.midware.media.DJIAudioRecordWrapper$DJIAudioRecordListenter
    public void onVolumeRefresh(double f) {
    }

    public void release() {
    }

    private static final MediaCodecInfo yJ(String s) {
        int v = MediaCodecList.getCodecCount();
        int v1 = 0;
        while(v1 < v) {
            MediaCodecInfo mediaCodecInfo0 = MediaCodecList.getCodecInfoAt(v1);
            if(mediaCodecInfo0.isEncoder()) {
                String[] arr_s = mediaCodecInfo0.getSupportedTypes();
                int v2 = 0;
                while(v2 < arr_s.length) {
                    if(!arr_s[v2].equalsIgnoreCase(s)) {
                        ++v2;
                        continue;
                    }
                    return mediaCodecInfo0;
                }
            }
            ++v1;
        }
        return null;
    }
}

