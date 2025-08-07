package com.dji.industry.pilot.flightbase.liveshare.stream;

import android.os.Environment;
import com.hwangjr.rxbus.RxBus;
import java.io.FileOutputStream;
import java.io.IOException;

public class DJIAudioRecorder {
    public interface FrameCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arg1, int arg2);
    }

    static final class SingletonHolder {
        private static final DJIAudioRecorder dBW;

        static {
            SingletonHolder.dBW = new DJIAudioRecorder(null);
        }

        static DJIAudioRecorder auS() {
            return SingletonHolder.dBW;
        }
    }

    private static final String TAG;
    private Thread dBO;
    private Thread dBP;
    private volatile boolean dBQ;
    private FrameCallback dBR;
    private volatile double dBS;
    private static final String dBT;
    private static final String dBU;
    private int dataSize;
    FileOutputStream fos;
    private int frequency;

    private DJIAudioRecorder() {
    }

    DJIAudioRecorder(com.dji.industry.pilot.flightbase.liveshare.stream.DJIAudioRecorder.1 dJIAudioRecorder$10) {
    }

    private void Ssssss(String s, String s1) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAudioRecorder dJIAudioRecorder0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileOutputStream fileOutputStream0, long v, long v1, long v2, int v3, long v4) throws IOException {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAudioRecorder dJIAudioRecorder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrameCallback dJIAudioRecorder$FrameCallback0) {
    }

    public byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v) {
    }

    private String auQ() {
        String s = (Environment.isExternalStorageEmulated() ? Environment.getExternalStorageDirectory() : Environment.getDataDirectory()).getAbsolutePath();
        return s.endsWith("/") ? s : s + "/";
    }

    public void auR() {
    }

    public static DJIAudioRecorder getInstance() {
    }

    public void start(int v) {

        class com.dji.industry.pilot.flightbase.liveshare.stream.DJIAudioRecorder.1 implements Runnable {
            final DJIAudioRecorder dBV;

            com.dji.industry.pilot.flightbase.liveshare.stream.DJIAudioRecorder.1(DJIAudioRecorder dJIAudioRecorder0) {
            }

            @Override
            public void run() {
            }
        }


        class com.dji.industry.pilot.flightbase.liveshare.stream.DJIAudioRecorder.2 implements Runnable {
            final DJIAudioRecorder dBV;

            com.dji.industry.pilot.flightbase.liveshare.stream.DJIAudioRecorder.2() {
                DJIAudioRecorder.this = dJIAudioRecorder0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public void stop() {
        this.dBQ = true;
        Thread thread0 = this.dBO;
        if(thread0 != null) {
            try {
                thread0.join();
            }
            catch(InterruptedException unused_ex) {
            }
            this.dBO = null;
        }
        RxBus.aWN().unregister(this);
    }
}

