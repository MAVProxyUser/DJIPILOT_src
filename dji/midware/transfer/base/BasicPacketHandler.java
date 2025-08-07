package dji.midware.transfer.base;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import dji.midware.data.model.P3.DataCommonTransferFileData;
import java.util.List;

public class BasicPacketHandler implements IPacketHandler {
    class TransferTimeoutHandler extends Handler {
        FileTransferTask lkB;
        final BasicPacketHandler lkC;

        TransferTimeoutHandler(BasicPacketHandler basicPacketHandler0, Looper looper0, FileTransferTask fileTransferTask0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private boolean bzX;
    private boolean lkA;
    private static final int lkr;
    private static final int lks;
    private static final int lkt;
    private DataCommonTransferFileData lku;
    private TransferTimeoutHandler lkv;
    private HandlerThread lkw;
    private long lkx;
    private final Object lky;
    private int lkz;

    public BasicPacketHandler(FileTransferTask fileTransferTask0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BasicPacketHandler basicPacketHandler0) {
        return basicPacketHandler0.lkz;
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BasicPacketHandler basicPacketHandler0) {
    }

    @Override  // dji.midware.transfer.base.IPacketHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, int v, int v1, List list0) {
    }

    @Override  // dji.midware.transfer.base.IPacketHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, int v, byte[] arr_b, boolean z) {
    }

    @Override  // dji.midware.transfer.base.IPacketHandler
    public void dHl() {
    }

    @Override  // dji.midware.transfer.base.IPacketHandler
    public void destroy() {
        if(this.bzX) {
            return;
        }
        this.bzX = true;
        TransferTimeoutHandler basicPacketHandler$TransferTimeoutHandler0 = this.lkv;
        if(basicPacketHandler$TransferTimeoutHandler0 != null) {
            basicPacketHandler$TransferTimeoutHandler0.removeCallbacksAndMessages(null);
            this.lkv = null;
        }
        this.lkw.quit();
    }
}

