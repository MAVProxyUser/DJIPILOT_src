package dji.midware.media;

import android.content.Context;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

public class DJIAudioDecoder implements AudioManager.OnAudioFocusChangeListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PacketFormat extends Enum {
        public static final enum PacketFormat ADTS;
        public static final enum PacketFormat RAW;
        private static final PacketFormat[] kMK;

        static {
        }

        private PacketFormat(String s, int v) {
        }

        public static PacketFormat valueOf(String s) {
        }

        public static PacketFormat[] values() {
        }
    }

    private static final boolean DEBUG;
    private static final String TAG;
    private File dataFile;
    private boolean initialized;
    private static final int kMA;
    private static final int kMB;
    private static final int kMC;
    private static final int[] kMD;
    private MediaCodec kME;
    private AudioTrack kMF;
    private short[] kMG;
    private PacketFormat kMH;
    private boolean kMI;
    AudioManager kMJ;
    private static final boolean kMy;
    private static final int kMz;
    private MediaCodec.BufferInfo outputBufferInfo;
    private FileOutputStream outputStream;

    static {
    }

    public DJIAudioDecoder(PacketFormat dJIAudioDecoder$PacketFormat0) {
        this.dataFile = new File("/sdcard/mydjiaudio.aac");
        this.outputStream = null;
        this.kME = null;
        this.kMF = null;
        this.outputBufferInfo = new MediaCodec.BufferInfo();
        this.kMG = new short[0x1000];
        this.initialized = false;
        this.kMI = true;
        this.kMJ = null;
        this.kMH = dJIAudioDecoder$PacketFormat0;
    }

    public DJIAudioDecoder(PacketFormat dJIAudioDecoder$PacketFormat0, Context context0) {
    }

    public void IIllllllll(double f, double f1) {
    }

    public void Illlllllllllllllll(int v, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFormat mediaFormat0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, int v, int v1, long v2) {
    }

    public boolean dzL() {
    }

    public void init() {
    }

    @Override  // android.media.AudioManager$OnAudioFocusChangeListener
    public void onAudioFocusChange(int v) {
        switch(v) {
            case -3: {
                MediaLogger.e("AudioDecoder", "audio focus: loss transient can duck");
                return;
            }
            case -2: {
                MediaLogger.e("AudioDecoder", "audio focus: loss transient");
                return;
            }
            case -1: {
                MediaLogger.e("AudioDecoder", "audio focus: loss");
                return;
            }
            case 1: {
                MediaLogger.e("AudioDecoder", "audio focus: gain");
                this.kMI = true;
                return;
            }
            default: {
                return;
            }
        }
    }

    public void pause() {
    }

    public void play() {
    }

    public void release() {
    }

    public boolean requestFocus() {
        AudioManager audioManager0 = this.kMJ;
        boolean z = false;
        if(audioManager0 == null) {
            return false;
        }
        if(1 == audioManager0.requestAudioFocus(this, 3, 1)) {
            z = true;
        }
        this.uE(z);
        return z;
    }

    public void stop() {
    }

    public void uE(boolean z) {
    }
}

