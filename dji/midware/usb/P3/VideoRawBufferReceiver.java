package dji.midware.usb.P3;

import dji.midware.data.manager.P3.DJIServiceInterface;

public class VideoRawBufferReceiver {
    public static final String TAG;
    private String Un;
    private VideoStreamSource dEk;
    private volatile boolean isRunning;
    private DJIServiceInterface lnj;
    private VideoDataTransferor lob;
    private VideoBufferQueue lpf;
    private Thread lpg;
    private Runnable lph;

    public VideoRawBufferReceiver(VideoStreamSource usbAccessoryService$VideoStreamSource0, DJIServiceInterface dJIServiceInterface0, String s) {
        this.lpf = new VideoBufferQueue();
        this.lph = new Runnable() {
            final VideoRawBufferReceiver lpi;

            @Override
            public void run() {
            }
        };
        this.dEk = usbAccessoryService$VideoStreamSource0;
        this.lnj = dJIServiceInterface0;
        this.Un = s;
    }

    public void Www(byte[] arr_b, int v, int v1) {
    }

    static VideoDataTransferor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoRawBufferReceiver videoRawBufferReceiver0) {
    }

    static VideoBufferQueue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoRawBufferReceiver videoRawBufferReceiver0) {
        return videoRawBufferReceiver0.lpf;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoRawBufferReceiver videoRawBufferReceiver0) {
        return videoRawBufferReceiver0.isRunning;
    }

    static DJIServiceInterface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoRawBufferReceiver videoRawBufferReceiver0) {
        return videoRawBufferReceiver0.lnj;
    }

    static VideoStreamSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoRawBufferReceiver videoRawBufferReceiver0) {
    }

    static Thread Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoRawBufferReceiver videoRawBufferReceiver0, Thread thread0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoRawBufferReceiver videoRawBufferReceiver0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoDataTransferor videoDataTransferor0) {
    }

    public void dIM() {
    }

    public void start() {
    }
}

