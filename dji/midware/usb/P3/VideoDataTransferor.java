package dji.midware.usb.P3;

import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.DJIVideoDataRecver;
import dji.midware.parser.plugins.DJIPluginLBChanneParser;
import dji.midware.util.save.StreamDataObserver;
import java.io.File;
import java.io.FileOutputStream;

public class VideoDataTransferor {
    private VideoRawBufferReceiver loB;
    private VideoRawBufferReceiver loC;
    private int loS;
    private long loT;
    private long loU;
    private long loV;
    private ServiceManager loW;
    private boolean loX;
    private DJIPluginLBChanneParser loY;
    private static final boolean loZ;
    private DJIVideoDataRecver lod;
    private File lpa;
    private FileOutputStream lpb;
    private static final boolean lpc;
    private StreamDataObserver lpd;
    private StreamDataObserver lpe;

    public VideoDataTransferor(VideoRawBufferReceiver videoRawBufferReceiver0, VideoRawBufferReceiver videoRawBufferReceiver1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    private boolean dIL() {
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        return productType0 == ProductType.KumquatX || productType0 == ProductType.KumquatS || productType0 == ProductType.PomatoSDR || productType0 == ProductType.Mammoth || productType0 == ProductType.WM230 || productType0 == ProductType.WM240 || productType0 == ProductType.WM245 || productType0 == ProductType.PM430PRO_RTK;
    }

    public void handleNewMethod(byte[] arr_b, int v, int v1) {
    }

    public void setDataMode(boolean z) {
    }
}

