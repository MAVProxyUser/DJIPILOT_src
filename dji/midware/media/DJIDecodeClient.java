package dji.midware.media;

import android.os.HandlerThread;
import dji.midware.liveview.CodecFormat;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;

public class DJIDecodeClient {
    private static final boolean DEBUG;
    private static final String TAG;
    private DJIVideoDecoder decoder;
    private HandlerThread kNh;
    DJIDecodeServer kNi;
    private static final int kNj;
    private int kNk;
    private static final int kNl;
    private static final int kNm;
    private long kNn;
    private int kNo;
    private int kNp;
    private int kNq;
    private long kNr;
    int kNs;
    long kNt;
    private SaveLogHelper logHelper;

    public DJIDecodeClient(DJIVideoDecoder dJIVideoDecoder0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame dJIDecodeServer$InputFrame0, boolean z, int v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame dJIDecodeServer$InputFrame0, boolean z, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame dJIDecodeServer$InputFrame0, int v, int v1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame dJIDecodeServer$InputFrame0, int v, CodecFormat codecFormat0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, boolean z, long v2, long v3, int v4, int v5, int v6, int v7, int v8, int v9) {
    }

    public void dzR() {
    }

    public void dzS() {
    }

    private VideoStreamSource dzT() {
        VideoStreamSource usbAccessoryService$VideoStreamSource0 = this.decoder == null ? null : this.decoder.getStreamSource();
        return usbAccessoryService$VideoStreamSource0 == null ? VideoStreamSource.Unknown : usbAccessoryService$VideoStreamSource0;
    }

    public void resetKeyFrame() {
    }

    private void yK(String s) {
    }
}

