package dji.midware.media.demuxer;

import android.media.MediaFormat;
import dji.midware.media.DJIAudioUtil;
import dji.midware.media.DJIVideoUtil;
import dji.midware.media.MediaLogger;
import dji.midware.natives.FPVController;
import dji.midware.util.BytesUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Set;
import java.util.Vector;

public class FFMpegDemuxer extends DemuxerBase implements DemuxerInterface {
    private static final boolean DEBUG;
    public static final String TAG;
    private int kTA;
    private int kTB;
    private boolean kTC;
    private int kTD;
    private boolean kTE;
    int kTF;
    int kTG;
    private long kTq;
    private ByteBuffer kTr;
    private ByteBuffer kTs;
    private Vector kTt;
    private Set kTu;
    private int kTv;
    private long kTw;
    private int kTx;
    private int kTy;
    private int kTz;
    private int sampleSize;
    private int trackCount;

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public boolean advance() {
    }

    private void checkError() {
    }

    public boolean dBt() {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public int getSampleFlags() {
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public long getSampleTime() {
        this.checkError();
        if(!this.kTE) {
            this.kTE = true;
            this.advance();
        }
        return this.kTw;
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public int getSampleTrackIndex() {
    }

    @Override  // dji.midware.media.demuxer.DemuxerBase, dji.midware.media.demuxer.DemuxerInterface
    public int getTrackCount() {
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
        MediaLogger.i("FFMpegDemuxer", "setDataSource");
        long v = FPVController.jni_demuxer_init(s);
        if(v != 0L) {
            this.kTq = v;
            for(int v1 = 0; v1 < this.getTrackCount(); ++v1) {
                FPVController.jni_demuxer_getTrackFormat(this.kTq, v1, this.kTr);
                this.kTr.clear();
                this.kTr.order(ByteOrder.LITTLE_ENDIAN);
                MediaFormat mediaFormat0 = new MediaFormat();
                int v2 = this.kTr.getInt();
                byte[] arr_b = new byte[0x60];
                this.kTr.get(arr_b);
                String s1 = new String(arr_b, 0, v2, "UTF-8");
                if(s1.equalsIgnoreCase("video/h264")) {
                    s1 = DJIVideoUtil.kPS[0];
                }
                else if(s1.equalsIgnoreCase("video/mpeg4")) {
                    s1 = DJIVideoUtil.kPS[1];
                }
                if(s1.equalsIgnoreCase("audio/aac")) {
                    s1 = DJIVideoUtil.kPT[0];
                }
                if(s1.equalsIgnoreCase("audio/ffmpeg")) {
                    s1 = DJIVideoUtil.kPT[0];
                }
                mediaFormat0.setString("mime", s1);
                int v3 = this.kTr.getInt();
                mediaFormat0.setInteger("mediaType", v3);
                if(v3 == 1) {
                    int v4 = this.kTr.getInt();
                    int v5 = this.kTr.getInt();
                    if(v4 > this.kTF) {
                        this.kTF = v4;
                    }
                    if(v5 > this.kTG) {
                        this.kTG = v5;
                    }
                    long v6 = this.kTr.getLong();
                    int v7 = this.kTr.getInt();
                    mediaFormat0.setInteger("width", v4);
                    mediaFormat0.setInteger("height", v5);
                    mediaFormat0.setLong("durationUs", v6);
                    mediaFormat0.setInteger("rotation", v7);
                    MediaLogger.i("FFMpegDemuxer", "width=" + v4);
                    MediaLogger.i("FFMpegDemuxer", "height=" + v5);
                    MediaLogger.i("FFMpegDemuxer", "duration=" + v6);
                    MediaLogger.i("FFMpegDemuxer", "rotation=" + v7);
                    this.kTr.getInt();
                    this.kTr.getInt();
                    this.kTr.getInt();
                    this.kTr.getInt();
                    int v8 = this.kTr.getInt();
                    if(v8 == 0) {
                        this.kTr.position(this.kTr.position() + 200);
                    }
                    else {
                        byte[] arr_b1 = new byte[v8];
                        this.kTr.get(arr_b1);
                        this.kTr.position(this.kTr.position() + (200 - v8));
                        ByteBuffer byteBuffer0 = ByteBuffer.wrap(arr_b1, 0, v8);
                        mediaFormat0.setByteBuffer("csd-0", byteBuffer0);
                        MediaLogger.i("FFMpegDemuxer", "csd-0=" + BytesUtil.Kkkkkkkkkkkkkkkkkkkk(arr_b1));
                        MediaLogger.i("FFMpegDemuxer", "FFMpegDemuxer gets csd-0: " + byteBuffer0);
                    }
                    int v9 = this.kTr.getInt();
                    if(v9 == 0) {
                        this.kTr.position(this.kTr.position() + 100);
                    }
                    else {
                        byte[] arr_b2 = new byte[v9];
                        this.kTr.get(arr_b2);
                        this.kTr.position(this.kTr.position() + (100 - v9));
                        ByteBuffer byteBuffer1 = ByteBuffer.wrap(arr_b2, 0, v9);
                        mediaFormat0.setByteBuffer("csd-1", byteBuffer1);
                        MediaLogger.i("FFMpegDemuxer", "csd-1=" + BytesUtil.Kkkkkkkkkkkkkkkkkkkk(arr_b2));
                        MediaLogger.i("FFMpegDemuxer", "FFMpegDemuxer gets csd-1: " + byteBuffer1);
                    }
                }
                else if(v3 == 2) {
                    this.kTr.getInt();
                    this.kTr.getInt();
                    mediaFormat0.setLong("durationUs", this.kTr.getLong());
                    this.kTr.getInt();
                    int v10 = this.kTr.getInt();
                    int v11 = this.kTr.getInt();
                    int v12 = this.kTr.getInt();
                    int v13 = this.kTr.getInt();
                    mediaFormat0.setInteger("channel-count", v10);
                    mediaFormat0.setInteger("sample-rate", v11);
                    mediaFormat0.setInteger("aac-profile", v12);
                    mediaFormat0.setInteger("sample_format", v13);
                    mediaFormat0.setByteBuffer("csd-0", DJIAudioUtil.Illllllllllllllll(v12, v11, v10));
                }
                this.kTt.add(mediaFormat0);
            }
            for(int v14 = 0; v14 < this.kTt.size(); ++v14) {
                MediaLogger.i("FFMpegDemuxer", "format No. " + v14 + " : " + this.kTt.get(v14));
            }
            this.kTE = false;
            return;
        }
        MediaLogger.e("FFMpegDemuxer", "file " + s + " is not opened successfully");
        throw new IOException("file " + s + " is not opened successfully");
    }

    @Override  // dji.midware.media.demuxer.DemuxerInterface
    public void unselectTrack(int v) {
    }
}

