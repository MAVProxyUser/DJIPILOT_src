package dji.midware.media.muxer;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaFormat;
import dji.midware.natives.FPVController;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

public class FFMpegNewMuxer implements DJIMuxerInterface {
    private static final String TAG;
    private static final int kXk;
    private static final int kXl;
    private static final int kXm;
    private static final int kXn;
    private long kXo;
    private int kXp;
    private String[] kXq;
    private ByteBuffer kXr;
    private Object kXs;
    private Object kXt;
    private int mState;

    public FFMpegNewMuxer() {
        this.kXp = -1;
        this.mState = -1;
        this.kXq = new String[]{"width", "height", "csd-0", "csd-1", "bitrate", "sample-rate", "channel-count", "mime"};
        this.kXs = new Object();
        this.kXt = new Object();
    }

    private ByteBuffer Illlllllllllll(int v, int v1, int v2) {
        if(this.kXr == null || this.kXr.capacity() < v2) {
            this.kXr = ByteBuffer.allocateDirect(v2);
        }
        this.kXr.position(v);
        this.kXr.limit(v1);
        return this.kXr;
    }

    private Map Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFormat mediaFormat0) {
        Map map0 = new HashMap();
        for(int v = 0; true; ++v) {
            String[] arr_s = this.kXq;
            if(v >= arr_s.length) {
                return map0;
            }
            if(!arr_s[v].equalsIgnoreCase("width")) {
                if(!this.kXq[v].equalsIgnoreCase("height")) {
                    if(!this.kXq[v].equalsIgnoreCase("csd-0")) {
                        if(!this.kXq[v].equalsIgnoreCase("csd-1")) {
                            if(!this.kXq[v].equalsIgnoreCase("bitrate")) {
                                if(!this.kXq[v].equalsIgnoreCase("sample-rate")) {
                                    if(!this.kXq[v].equalsIgnoreCase("channel-count")) {
                                        if((this.kXq[v].equalsIgnoreCase("mime")) && (mediaFormat0.containsKey("mime"))) {
                                            map0.put("mime", mediaFormat0.getString("mime"));
                                        }
                                    }
                                    else if(mediaFormat0.containsKey("channel-count")) {
                                        map0.put("channel-count", Integer.valueOf(mediaFormat0.getInteger("channel-count")));
                                    }
                                }
                                else if(mediaFormat0.containsKey("sample-rate")) {
                                    map0.put("sample-rate", Integer.valueOf(mediaFormat0.getInteger("sample-rate")));
                                }
                            }
                            else if(mediaFormat0.containsKey("bitrate")) {
                                map0.put("bitrate", Integer.valueOf(mediaFormat0.getInteger("bitrate")));
                            }
                        }
                        else if(mediaFormat0.containsKey("csd-1")) {
                            ByteBuffer byteBuffer2 = mediaFormat0.getByteBuffer("csd-1");
                            ByteBuffer byteBuffer3 = ByteBuffer.allocateDirect(byteBuffer2.remaining());
                            byteBuffer3.put(byteBuffer2);
                            map0.put("csd-1", byteBuffer3);
                        }
                    }
                    else if(mediaFormat0.containsKey("csd-0")) {
                        ByteBuffer byteBuffer0 = mediaFormat0.getByteBuffer("csd-0");
                        ByteBuffer byteBuffer1 = ByteBuffer.allocateDirect(byteBuffer0.remaining());
                        byteBuffer1.put(byteBuffer0);
                        map0.put("csd-0", byteBuffer1);
                    }
                }
                else if(mediaFormat0.containsKey("height")) {
                    map0.put("height", Integer.valueOf(mediaFormat0.getInteger("height")));
                }
            }
            else if(mediaFormat0.containsKey("width")) {
                map0.put("width", Integer.valueOf(mediaFormat0.getInteger("width")));
            }
        }
        return map0;
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, long v1) {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public int addTrack(MediaFormat mediaFormat0) {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public int dCB() {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void release() {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void start() {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void stop() {
        if(this.mState == 1) {
            FPVController.native_newMuxerStop(this.kXo);
            this.mState = 2;
            return;
        }
        throw new IllegalStateException("Can\'t stop due to wrong state.");
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void wp(String s) throws IOException {
    }
}

