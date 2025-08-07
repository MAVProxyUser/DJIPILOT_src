package dji.logic.album.manager.litchis;

import dji.log.DJILog;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.midware.data.config.litchis.DataConfig.CmdId;
import dji.midware.data.config.litchis.DataConfig.SubType;
import dji.midware.data.manager.P3.DJIVideoPackManager;
import dji.midware.data.model.litchis.DataAppRequest;
import dji.midware.data.model.litchis.DataCameraFileSystemFileData;
import dji.midware.data.model.litchis.DataCameraFileSystemPush;
import dji.midware.data.model.litchis.DataRequestAbort;
import dji.midware.data.model.litchis.DataRequestAck;
import dji.midware.data.model.litchis.DataRequestFile;
import dji.midware.data.packages.litchis.FileRecvPack;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class DJIFileLoader extends DJILoader {
    static class BufferElement {
        byte[] buffer;
        int id;
        private static final List jQt;
        private static AtomicInteger jQu;
        boolean jQv;
        int offset;

        static {
        }

        BufferElement() {
            this.id = BufferElement.jQu.getAndIncrement();
            this.buffer = new byte[0x200000];
            this.offset = 0;
            this.jQv = false;
        }

        public boolean HJ(int v) {
        }

        public void Wwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferElement dJIFileLoader$BufferElement0) {
        }

        static BufferElement dig() {
        }

        public byte[] getBuffer() {
        }

        public int getOffset() {
            return this.offset;
        }

        public int getSize() {
        }

        static void xZ() {
            List list0 = BufferElement.jQt;
            synchronized(list0) {
                BufferElement.jQt.clear();
                BufferElement.jQu.set(0);
                return;
            }
        }
    }

    static class PackageWrapper {
        private byte[] data;
        private boolean jQA;
        private int jQw;
        private int jQx;
        private int jQy;
        private boolean jQz;
        private int seq;

        PackageWrapper() {
            this.seq = -1;
            this.jQw = 0;
            this.jQx = 0;
            this.jQy = 0;
            this.data = new byte[0x400];
            this.jQz = false;
            this.jQA = false;
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileRecvPack fileRecvPack0, int v) {
        }

        private void checkState() {
        }

        public int dih() {
        }

        public int dii() {
        }

        public boolean dij() {
        }

        public boolean dik() {
        }

        public byte[] getData() {
        }

        public int getDataLen() {
        }

        public int getSeq() {
        }

        public void release() {
        }

        @Override
        public String toString() {
        }
    }

    public static class ReceiveState {
        public int jQB;
        public long jQC;

    }

    private static final String LOG_TAG;
    protected byte[] buffer;
    private static final int jPL;
    private static final int jPM;
    private static final int jPN;
    private static final int jPO;
    private static final int jPP;
    protected DJIAlbumFile jPQ;
    private LinkedBlockingQueue jPR;
    private BufferElement jPS;
    private long jPT;
    private int jPU;
    private int jPV;
    private int jPW;
    private boolean jPX;
    private volatile int jPY;
    private long jPZ;
    private boolean jQa;
    private boolean jQb;
    private List jQc;
    private final Object jQd;
    protected SubType jQe;
    private boolean jQf;
    long jQg;
    int jQh;
    int jQi;
    private static int jQj;
    private static int jQk;
    private static int jQl;
    private static int jQm;
    private static int jQn;
    long jQo;
    boolean jQp;
    int jQq;
    private ReceiveState jQr;
    protected DJIAlbumFileInfo jsl;
    protected String nameKey;

    static {
    }

    public void Wwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileRecvPack fileRecvPack0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferElement dJIFileLoader$BufferElement0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileRecvPack fileRecvPack0, int v) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PackageWrapper dJIFileLoader$PackageWrapper0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType dataConfig$SubType0) {
    }

    private void cYD() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void destroy() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhS() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhT() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhU() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dhW() {
        ((DataAppRequest)DataRequestAck.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.File).Qv(this.jRa).Qw(0).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
        this.cYD();
        this.dit();
        this.handler.sendMessage(this.handler.obtainMessage(0, this.jPQ));
    }

    protected void dhX() {
    }

    private void dhY() {
    }

    private long dhZ() {
        int v = this.jPV;
        if(v == 0) {
            return -1L;
        }
        return this.jPW == v ? -1L : ((long)this.jPU);
    }

    private boolean dia() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dib() {
        super.dib();
        if(!this.iVi) {
            return;
        }
        DJIVideoPackManager.getInstance();
        if(this.jRa == 0) {
            DJILog.e(this.TAG, "First Package UnReceive, Restart Download Session", new Object[0]);
            ((DataAppRequest)DataRequestAbort.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.File).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
            ((DataAppRequest)DataRequestFile.getInstance().dyi().Qx(this.jsl.index).Qz(this.jsl.subIndex).Qy(1).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jQe).aa(this.dhZ()).Z(this.jPT).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
        }
        else if(this.jQa) {
            this.dic();
        }
        else {
            ((DataAppRequest)DataRequestAck.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId.File).Qv(this.jRa).Qw(1).setReceiverId(this.dir(), DataAppRequest.class)).start(null);
        }
        this.dif();
    }

    private void dic() {
    }

    private List did() {
    }

    private void die() {
    }

    private void dif() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void flushBuffer() {
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemPush dataCameraFileSystemPush0) {
    }

    public void onFileDataReceived(DataCameraFileSystemFileData dataCameraFileSystemFileData0) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void qn(boolean z) {
    }

    private void restart() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void start() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void stop() {
    }

    class dji.logic.album.manager.litchis.DJIFileLoader.1 {
        static final int[] jQs;

        static {
        }
    }

}

