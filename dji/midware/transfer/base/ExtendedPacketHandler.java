package dji.midware.transfer.base;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import dji.midware.data.model.P3.DataCommonTransferFileDataExtended;
import java.util.List;

public class ExtendedPacketHandler implements IPacketHandler {
    class ExtendHandler extends Handler {
        FileTransferTask lkB;
        final ExtendedPacketHandler lkT;

        ExtendHandler(ExtendedPacketHandler extendedPacketHandler0, Looper looper0, FileTransferTask fileTransferTask0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private boolean bzX;
    private boolean lkA;
    private DataCommonTransferFileDataExtended lkD;
    private static final int lkE;
    private static final int lkF;
    private static final int lkG;
    private static final int lkH;
    private static final int lkI;
    private static final int lkJ;
    private static final int lkK;
    private static final int lkL;
    private ExtendHandler lkM;
    private HandlerThread lkN;
    private boolean lkO;
    private long lkP;
    private boolean[] lkQ;
    private SparseArray lkR;
    private long lkS;
    private static final int lkt;
    private int lkz;

    public ExtendedPacketHandler(FileTransferTask fileTransferTask0) {
    }

    private void RV(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExtendedPacketHandler extendedPacketHandler0, FileTransferTask fileTransferTask0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExtendedPacketHandler extendedPacketHandler0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExtendedPacketHandler extendedPacketHandler0, FileTransferTask fileTransferTask0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExtendedPacketHandler extendedPacketHandler0, FileTransferTask fileTransferTask0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, List list0) {
    }

    @Override  // dji.midware.transfer.base.IPacketHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, int v, int v1, List list0) {
    }

    @Override  // dji.midware.transfer.base.IPacketHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, int v, byte[] arr_b, boolean z) {
    }

    @Override  // dji.midware.transfer.base.IPacketHandler
    public void dHl() {
        ExtendHandler extendedPacketHandler$ExtendHandler0 = this.lkM;
        if(extendedPacketHandler$ExtendHandler0 != null) {
            extendedPacketHandler$ExtendHandler0.removeMessages(1);
            this.lkM.sendEmptyMessageDelayed(1, 400L);
        }
    }

    @Override  // dji.midware.transfer.base.IPacketHandler
    public void destroy() {
    }
}

