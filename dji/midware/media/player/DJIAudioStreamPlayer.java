package dji.midware.media.player;

import android.content.Context;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec;
import android.media.MediaFormat;
import dji.midware.media.DJIVideoUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

public class DJIAudioStreamPlayer implements AudioManager.OnAudioFocusChangeListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PacketFormat extends Enum {
        public static final enum PacketFormat AAC;
        public static final enum PacketFormat ADTS;
        public static final enum PacketFormat PCM;
        private static final PacketFormat[] lbg;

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
    private boolean kMI;
    AudioManager kMJ;
    private static final boolean kMy;
    private static final int kMz;
    private PacketFormat lbf;
    private MediaCodec.BufferInfo outputBufferInfo;
    private FileOutputStream outputStream;

    static {
    }

    public DJIAudioStreamPlayer(PacketFormat dJIAudioStreamPlayer$PacketFormat0) {
    }

    public DJIAudioStreamPlayer(PacketFormat dJIAudioStreamPlayer$PacketFormat0, Context context0) {
    }

    public void IIllllllll(double f, double f1) {
    }

    public void Illlllllllllllllll(int v, int v1, int v2) {
        MediaFormat mediaFormat0 = MediaFormat.createAudioFormat(DJIVideoUtil.kPT[0], v, v1);
        int v3 = 0;
        while(true) {
            int[] arr_v = DJIAudioStreamPlayer.kMD;
            if(v3 >= arr_v.length) {
                break;
            }
            if(v == arr_v[v3]) {
                goto label_8;
            }
            ++v3;
        }
        v3 = -1;
    label_8:
        if(v3 != -1) {
            mediaFormat0.setByteBuffer("csd-0", ByteBuffer.wrap(new byte[]{((byte)(v2 + 1 << 3 | v3 >> 1)), ((byte)((v1 & 15) << 3 | v3 << 7 & 0x80))}));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFormat0);
            return;
        }
        throw new RuntimeException("unsupported sample rate");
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
    }

    public void release() {
    }

    public boolean requestFocus() {
    }

    public void uE(boolean z) {
    }
}

