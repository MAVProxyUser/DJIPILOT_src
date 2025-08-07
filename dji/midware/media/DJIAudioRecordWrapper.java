package dji.midware.media;

import android.media.AudioRecord;
import dji.midware.data.manager.Dpad.DpadBoardManager;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

public class DJIAudioRecordWrapper {
    public interface DJIAudioRecordListenter {
        void onAudioDataRead(ByteBuffer arg1, int arg2);

        void onVolumeRefresh(double arg1);
    }

    private static final String TAG;
    private Thread dBO;
    private Thread dBP;
    private volatile boolean dBQ;
    private volatile double dBS;
    private static final String dBT;
    private static final String dBU;
    static final int dBX;
    private int dataSize;
    FileOutputStream fos;
    private int frequency;
    private List jOt;
    public static final int kMV;
    static final int kMW;
    private static DJIAudioRecordWrapper kMX;
    private DpadBoardManager kMY;
    private AudioRecord kMZ;
    private ByteBuffer kNa;
    private int kNb;
    private Object lock;

    private void QQOOO(double f) {
    }

    private boolean QR(int v) {
    }

    private void Ssssss(String s, String s1) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAudioRecordWrapper dJIAudioRecordWrapper0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAudioRecordListenter dJIAudioRecordWrapper$DJIAudioRecordListenter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAudioRecordWrapper dJIAudioRecordWrapper0, double f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileOutputStream fileOutputStream0, long v, long v1, long v2, int v3, long v4) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAudioRecordWrapper dJIAudioRecordWrapper0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAudioRecordListenter dJIAudioRecordWrapper$DJIAudioRecordListenter0) {
    }

    public byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v) {
    }

    public void auR() {
    }

    public void clearListeners() {
        List list0 = this.jOt;
        synchronized(list0) {
            this.jOt.clear();
        }
        if(this.isRunning()) {
            this.stop();
        }
    }

    public boolean dzO() {
    }

    public boolean dzP() {
    }

    public boolean dzQ() {
        if(this.isRunning()) {
            return true;
        }
        boolean z = this.QR(44100);
        this.kMZ.release();
        return z;
    }

    public static DJIAudioRecordWrapper getInstance() {
    }

    public boolean isRunning() {
    }

    private boolean start() {

        class dji.midware.media.DJIAudioRecordWrapper.1 implements Runnable {
            final DJIAudioRecordWrapper kNc;

            dji.midware.media.DJIAudioRecordWrapper.1(DJIAudioRecordWrapper dJIAudioRecordWrapper0) {
            }

            @Override
            public void run() {
            }
        }


        class dji.midware.media.DJIAudioRecordWrapper.2 implements Runnable {
            final DJIAudioRecordWrapper kNc;

            dji.midware.media.DJIAudioRecordWrapper.2(DJIAudioRecordWrapper dJIAudioRecordWrapper0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void stop() {
    }
}

