package com.dji.industry.pandora.audio.converter;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import com.dji.industry.pandora.logger.LogUtil;
import com.laszlosystems.libresample4j.Resampler;
import dji.log.DJILog;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

public class PCMAudioConverter implements AudioConverter {
    public class DecodeThread extends Thread {
        private MediaCodec cbF;
        private MediaExtractor ccw;
        private BufferedOutputStream ccx;
        final PCMAudioConverter ccy;
        private OutputStream mOutputStream;

        public DecodeThread(PCMAudioConverter pCMAudioConverter0, MediaCodec mediaCodec0, MediaExtractor mediaExtractor0, OutputStream outputStream0) {
        }

        @Override
        public void run() {
        }
    }

    public class ResampleThread extends Thread {
        private int ccA;
        private int ccB;
        private float ccC;
        Resampler ccD;
        final PCMAudioConverter ccy;
        private InputStream ccz;
        private OutputStream mOutputStream;

        public ResampleThread(PCMAudioConverter pCMAudioConverter0, int v, int v1, InputStream inputStream0, OutputStream outputStream0) {
        }

        public byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, int v, int v1, byte[] arr_b, int v2) {
            while(v < v1 + v) {
                int v3 = (int)(((double)arr_f[v]) * 32767.0);
                int v4 = v2 + 1;
                arr_b[v2] = (byte)v3;
                v2 = v4 + 1;
                arr_b[v4] = (byte)(v3 >>> 8);
                ++v;
            }
            return arr_b;
        }

        public float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, float[] arr_f, int v1, int v2) {
            while(v1 < v2 + v1) {
                arr_f[v1] = ((float)(((short)(arr_b[v] & 0xFF | arr_b[v + 1] << 8)))) * 0.000031f;
                ++v1;
                v += 2;
            }
            return arr_f;
        }

        @Override
        public void run() {
        }
    }

    private static final int BUFFER_SIZE;
    private static final int TIMEOUT;
    private MediaCodec cbF;
    private static final boolean cck;
    private int ccl;
    private MediaFormat ccn;
    private int cco;
    private int ccp;
    private DecodeThread ccq;
    private Thread ccr;
    private byte[] cct;
    private byte[] ccu;
    private int ccv;

    public PCMAudioConverter() {
        this.ccl = 0;
        this.cct = new byte[0x800];
        this.ccu = new byte[0x800];
        this.ccv = 0;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, MediaFormat mediaFormat0, byte[] arr_b1) {
    }

    static MediaFormat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PCMAudioConverter pCMAudioConverter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaCodec mediaCodec0, MediaExtractor mediaExtractor0, MediaFormat mediaFormat0, OutputStream outputStream0) throws Exception {
        int v;
        ByteBuffer[] arr_byteBuffer2;
        mediaCodec0.configure(this.ccn, null, null, 0);
        mediaCodec0.start();
        ByteBuffer[] arr_byteBuffer = mediaCodec0.getInputBuffers();
        ByteBuffer[] arr_byteBuffer1 = mediaCodec0.getOutputBuffers();
        MediaCodec.BufferInfo mediaCodec$BufferInfo0 = new MediaCodec.BufferInfo();
    alab1:
        while(true) {
            arr_byteBuffer2 = arr_byteBuffer1;
            v = 0;
            while(true) {
            label_7:
                if(v < arr_byteBuffer.length - 1) {
                    break alab1;
                }
                arr_byteBuffer1 = arr_byteBuffer2;
                break;
            }
        }
        int v1 = mediaCodec0.dequeueInputBuffer(-1L);
        if(v1 < 0) {
            mediaCodec0.stop();
            mediaCodec0.release();
            return;
        }
        ByteBuffer byteBuffer0 = arr_byteBuffer[v1];
        byteBuffer0.clear();
        int v2 = mediaExtractor0.readSampleData(byteBuffer0, 0);
        if(v2 <= 0) {
            mediaCodec0.stop();
            mediaCodec0.release();
            return;
        }
        mediaCodec0.queueInputBuffer(v1, 0, v2, 0L, 0);
        mediaExtractor0.advance();
        this.ccl += v2;
        int v3 = mediaCodec0.dequeueOutputBuffer(mediaCodec$BufferInfo0, 0L);
        if(v3 == -3) {
            DJILog.d("audio", "INFO_OUTPUT_BUFFERS_CHANGED", new Object[0]);
            arr_byteBuffer2 = mediaCodec0.getOutputBuffers();
        }
        else {
            int v4 = v3;
            while(v4 >= 0) {
                if(mediaCodec$BufferInfo0.size > this.cct.length) {
                    this.cct = new byte[mediaCodec$BufferInfo0.size];
                    this.ccu = new byte[mediaCodec$BufferInfo0.size];
                }
                byte[] arr_b = this.cct;
                ByteBuffer byteBuffer1 = arr_byteBuffer2[v4];
                byteBuffer1.get(arr_b, 0, mediaCodec$BufferInfo0.size);
                byteBuffer1.clear();
                int v5 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, 0, mediaCodec$BufferInfo0.size, mediaFormat0, this.ccu);
                outputStream0.write(this.ccu, 0, v5);
                mediaCodec0.releaseOutputBuffer(v4, false);
                v4 = mediaCodec0.dequeueOutputBuffer(mediaCodec$BufferInfo0, 0L);
                v = v;
                mediaCodec$BufferInfo0 = mediaCodec$BufferInfo0;
                arr_byteBuffer = arr_byteBuffer;
            }
        }
        ++v;
        mediaCodec$BufferInfo0 = mediaCodec$BufferInfo0;
        arr_byteBuffer = arr_byteBuffer;
        goto label_7;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PCMAudioConverter pCMAudioConverter0, MediaCodec mediaCodec0, MediaExtractor mediaExtractor0, MediaFormat mediaFormat0, OutputStream outputStream0) throws Exception {
        pCMAudioConverter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaCodec0, mediaExtractor0, mediaFormat0, outputStream0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessFile randomAccessFile0, long v, long v1, long v2, int v3, long v4) throws IOException {
    }

    @Override  // com.dji.industry.pandora.audio.converter.AudioConverter
    public InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, int v) throws Exception {
    }

    @Override  // com.dji.industry.pandora.audio.converter.AudioConverter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z, int v) throws Exception {
        InputStream inputStream0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, z, v);
        File file0 = new File(s1);
        if(file0.exists()) {
            file0.delete();
        }
        file0.createNewFile();
        RandomAccessFile randomAccessFile0 = new RandomAccessFile(s1, "rw");
        byte[] arr_b = new byte[0x200];
        randomAccessFile0.seek(0L);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(randomAccessFile0, 36L, 0L, ((long)this.ccp), 1, ((long)this.ccv));
        long v1;
        for(v1 = 0L; true; v1 += (long)v2) {
            int v2 = inputStream0.read(arr_b);
            if(v2 <= 0) {
                break;
            }
            randomAccessFile0.write(arr_b, 0, v2);
        }
        randomAccessFile0.seek(0L);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(randomAccessFile0, v1 + 36L, v1, ((long)this.ccp), 1, ((long)this.ccv));
        LogUtil.d("audio", "写入文件完成 size=" + v1 + " guessSize=" + ((long)(((float)this.ccn.getLong("durationUs")) * 1.0f / 1000000.0f * ((float)v) * 16.0f / 8.0f)));
    }

    @Override  // com.dji.industry.pandora.audio.converter.AudioConverter
    public MediaFormat cE(String s) throws IOException {
    }

    @Override  // com.dji.industry.pandora.audio.converter.AudioConverter
    public boolean cF(String s) {
        int v = MediaCodecList.getCodecCount();
        boolean z = false;
        for(int v1 = 0; v1 < v; ++v1) {
            MediaCodecInfo mediaCodecInfo0 = MediaCodecList.getCodecInfoAt(v1);
            String[] arr_s = mediaCodecInfo0.getSupportedTypes();
            if(!mediaCodecInfo0.isEncoder()) {
                boolean z1 = z;
                for(int v2 = 0; v2 < arr_s.length; ++v2) {
                    DJILog.d("audio", "codec info:" + mediaCodecInfo0.getName() + " supportedTypes:" + arr_s[v2], new Object[0]);
                    if(arr_s[v2].equalsIgnoreCase(s)) {
                        z1 = true;
                    }
                }
                z = z1;
            }
        }
        return z;
    }
}

