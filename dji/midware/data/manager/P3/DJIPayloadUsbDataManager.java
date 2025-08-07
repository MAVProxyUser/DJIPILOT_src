package dji.midware.data.manager.P3;

import dji.log.DJILog;
import dji.midware.data.model.common.ByteObject;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class DJIPayloadUsbDataManager {
    public interface PayloadUsbDataListener {
        void isBlocking();

        void onDataInput(byte[] arg1, int arg2);
    }

    private static final String TAG;
    private Thread dBO;
    protected PayloadUsbDataListener kfw;
    protected final long kfx;
    protected long kfy;
    protected static volatile DJIPayloadUsbDataManager kfz;
    protected BlockingQueue queue;

    static {
    }

    protected DJIPayloadUsbDataManager() {
        this.kfx = 2000L;
        this.queue = new LinkedBlockingQueue(0x400);
        this.dBO = new Thread("DJIPayloadUsbDataManager") {
            final DJIPayloadUsbDataManager kfA;

            @Override
            public void run() {
            }
        };
        this.dBO.start();
    }

    protected void dpm() {
        try {
            ByteObject byteObject0 = (ByteObject)this.queue.take();
            if(this.kfw != null) {
                this.kfw.onDataInput(byteObject0.getBytes(), byteObject0.dxW());
            }
            byteObject0.recycle();
        }
        catch(Exception unused_ex) {
            DJILog.e("DJIPayloadUsbDataManager", "take error", new Object[0]);
        }
    }

    public void feedData(ByteObject byteObject0) {
    }

    public static DJIPayloadUsbDataManager getInstance() {
    }

    public void setDataListener(PayloadUsbDataListener dJIPayloadUsbDataManager$PayloadUsbDataListener0) {
        this.kfw = dJIPayloadUsbDataManager$PayloadUsbDataListener0;
    }
}

