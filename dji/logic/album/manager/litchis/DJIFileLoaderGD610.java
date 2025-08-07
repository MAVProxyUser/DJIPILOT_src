package dji.logic.album.manager.litchis;

import android.graphics.Bitmap;
import android.util.Pair;
import com.dji.frame.util.V_FileUtil;
import dji.log.DJILog;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.logic.album.model.DJIAlbumPullErrorType;
import dji.media.exif.utils.DJIExifTools;
import dji.midware.data.config.litchis.DataConfig.SubType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraSetPhoto.TYPE;
import dji.midware.data.model.litchis.DataCameraFileSystemFileData;
import dji.midware.data.model.litchis.DataCameraFileSystemPush;
import dji.midware.data.packages.litchis.FileRecvPack;
import dji.midware.util.BytesUtil;
import dji.midware.util.DJIThumbNailUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class DJIFileLoaderGD610 extends DJILoader {
    static class BufferElement {
        byte[] buffer;
        int id;
        private static final List jQt;
        private static AtomicInteger jQu;
        boolean jQv;
        int offset;

        static {
        }

        public boolean HJ(int v) {
        }

        public void Wwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferElement dJIFileLoaderGD610$BufferElement0) {
        }

        static BufferElement dim() {
        }

        public byte[] getBuffer() {
        }

        public int getOffset() {
        }

        public int getSize() {
        }

        static void xZ() {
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
            byte[] arr_b = fileRecvPack0.buffer;
            boolean z = false;
            if(arr_b != null && arr_b.length >= 10) {
                int v1 = arr_b[0] & 0x3F;
                this.jQy = arr_b.length - v1;
                int v2 = this.jQy;
                if(v2 > this.data.length) {
                    this.data = new byte[v2];
                }
                int v3 = this.jQy;
                if(v3 > 0) {
                    System.arraycopy(arr_b, v1, this.data, 0, v3);
                }
            }
            this.jQw = v;
            this.jQx = this.jQy - v;
            this.seq = fileRecvPack0.seq;
            if(fileRecvPack0.kIw == 1) {
                z = true;
            }
            this.jQA = z;
            this.jQz = true;
        }

        private void checkState() {
            if(!this.jQz) {
                DJILog.logWriteE("playback", "use a invalid wrapper!" + this);
            }
        }

        public int dih() {
        }

        public int dii() {
        }

        public boolean dij() {
            return this.jQz;
        }

        public boolean dik() {
        }

        public byte[] getData() {
            this.checkState();
            return this.data;
        }

        public int getDataLen() {
            this.checkState();
            return this.jQy;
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

    protected final String TAG;
    protected byte[] buffer;
    private static final int jPL;
    private static final int jPM;
    private static final int jPN;
    private static final int jPO;
    private static final int jPP;
    protected DJIAlbumFile jPQ;
    private LinkedBlockingQueue jPR;
    private long jPT;
    private int jPU;
    private int jPV;
    private int jPW;
    private volatile int jPY;
    private long jPZ;
    private BufferElement jQD;
    private byte[] jQE;
    private boolean jQF;
    private ReceiveState jQG;
    private List jQc;
    private final Object jQd;
    protected SubType jQe;
    int jQh;
    private static int jQj;
    private static int jQk;
    private static int jQl;
    private static int jQm;
    private static int jQn;
    long jQo;
    boolean jQp;
    int jQq;
    protected DJIAlbumFileInfo jsl;
    protected String nameKey;

    static {
    }

    public DJIFileLoaderGD610() {
        this.TAG = "DJIFileLoaderGD610";
        this.buffer = new byte[0x200000];
        this.jPT = 0L;
        this.jPU = 0x2800000;
        this.jPV = 0;
        this.jPW = 1;
        this.jQd = new Object();
        this.jQE = new byte[0];
        this.jQF = false;
        this.jQo = 0L;
        this.jQp = false;
        this.jPQ = new DJIAlbumFile();
        this.jPR = new LinkedBlockingQueue();
        this.jRd = 5;
        this.jQV = 1500;
        this.jQc = new ArrayList(10000);
    }

    private void Wwwwwwwwwwwww(byte[] arr_b, int v) {
        Bitmap bitmap0;
        if(v == 0) {
            this.handler.sendMessage(this.handler.obtainMessage(1, DJIAlbumPullErrorType.DATA_NOMATCH));
            DJILog.logWriteE("DJIFileLoaderGD610", "file length = 0, error = DATA_NOMATCH", "playback");
            return;
        }
        if(((short)arr_b[v - 1]) != 0xD9 && this.jsl.fileType != DJIFileType.TIF && this.jQe != SubType.JSON) {
            arr_b = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, new byte[2]);
            arr_b[v] = -1;
            arr_b[v + 1] = -39;
            v += 2;
        }
        switch(dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQH[this.jsl.fileType.ordinal()]) {
            case 1: 
            case 2: {
                bitmap0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushStateInfo.getInstance().getCameraType(this.jsx)) ? DJIThumbNailUtils.Uuu(arr_b) : DJIThumbNailUtils.Kkkkkkkkkk(arr_b, 0, v);
                break;
            }
            case 3: 
            case 4: 
            case 5: {
                V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jRe.xh(this.nameKey.replace(".jpg", ".tif")), arr_b, 0, v);
                bitmap0 = DJIThumbNailUtils.Kkkkkkkk(arr_b, 0, v);
                break;
            }
            case 6: 
            case 7: {
                bitmap0 = DJIThumbNailUtils.Kkkkkkkkkk(arr_b, 0, v);
                this.jRe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nameKey, arr_b, 0, v);
                break;
            }
            default: {
                if(this.jsl.captureType == TYPE.SUPER_RESOLUTION && this.jQe == SubType.ORG) {
                    this.jRe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nameKey, arr_b, 0, v);
                    this.handler.sendMessage(this.handler.obtainMessage(0, this.jPQ));
                    return;
                }
                bitmap0 = DJIThumbNailUtils.Kkkkkkkkkk(arr_b, 0, v);
            }
        }
        this.jPQ.bitmap = bitmap0;
        if(bitmap0 == null) {
            if(this.jQe != SubType.EXIF && this.jQe != SubType.EXIF_NEW && this.jQe != SubType.JSON) {
                this.handler.sendMessage(this.handler.obtainMessage(1, DJIAlbumPullErrorType.CLIENT_ABORT));
                return;
            }
            this.jRe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nameKey, arr_b, 0, v);
        }
        else {
            if(this.jsl.fileType != DJIFileType.BOKEH && this.jsl.fileType != DJIFileType.PANO) {
                this.jRe.Wwwwwwwwwwwwwwwwwwwwwww(this.nameKey, bitmap0);
            }
            if(this.jsl.fileType == DJIFileType.TIF && this.jQe == SubType.SCR) {
                DJIExifTools.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new File(this.jRe.xh(this.nameKey.replace(".jpg", ".tif"))), new File(this.jRe.xh(this.nameKey)), null);
            }
            this.jRe.Wwwwwwwwwwwwwwwwwwwwwwww(this.nameKey, bitmap0);
        }
        this.handler.sendMessage(this.handler.obtainMessage(0, this.jPQ));
    }

    public void Wwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DJIAlbumPullListener dJIAlbumInterface$DJIAlbumPullListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, SubType dataConfig$SubType0, long v2, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileRecvPack fileRecvPack0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, SubType dataConfig$SubType0, long v2, boolean z) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PackageWrapper dJIFileLoaderGD610$PackageWrapper0) {
        PackageWrapper dJIFileLoaderGD610$PackageWrapper1;
        if(!this.iVi) {
            return;
        }
        if(dJIFileLoaderGD610$PackageWrapper0.getSeq() == this.jRa) {
            while(dJIFileLoaderGD610$PackageWrapper0.dij()) {
                try {
                    if(this.jQD.HJ(dJIFileLoaderGD610$PackageWrapper0.dii())) {
                        this.jPR.put(this.jQD);
                        this.jQD = BufferElement.dim();
                    }
                    this.jQD.Wwwwwwwwwwwwwww(dJIFileLoaderGD610$PackageWrapper0.getData(), dJIFileLoaderGD610$PackageWrapper0.dih(), dJIFileLoaderGD610$PackageWrapper0.dii());
                    this.jPT += (long)dJIFileLoaderGD610$PackageWrapper0.dii();
                    if(dJIFileLoaderGD610$PackageWrapper0.dik()) {
                        DJILog.logWriteE("playback", "handle last package, curSeq=" + this.jRa + ", total receive bytes=" + this.jPT + ", fileLength=" + this.jPQ.length + ", flushBuffer id=" + this.jQD.id, "playback");
                        if(this.jPT == this.jPQ.length) {
                            this.jQD.jQv = true;
                            this.jPR.put(this.jQD);
                        }
                        else if(this.jPT > this.jPQ.length) {
                            this.jQD.jQv = true;
                            this.jPR.put(this.jQD);
                        }
                        dJIFileLoaderGD610$PackageWrapper0.release();
                        return;
                    }
                    dJIFileLoaderGD610$PackageWrapper0.release();
                    ++this.jRa;
                    dJIFileLoaderGD610$PackageWrapper1 = (PackageWrapper)this.jQc.get(this.jRa % 10000);
                }
                catch(InterruptedException interruptedException0) {
                    DJILog.logWriteE("playback", "handleReceivedData interrupted: " + Thread.currentThread(), "playback");
                    interruptedException0.printStackTrace();
                    continue;
                }
                dJIFileLoaderGD610$PackageWrapper0 = dJIFileLoaderGD610$PackageWrapper1;
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType dataConfig$SubType0) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void destroy() {
        this.diu();
        BufferElement.xZ();
        this.jQc.clear();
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
    }

    protected void dhX() {
    }

    private void dhY() {
    }

    private long dhZ() {
    }

    private boolean dia() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void dib() {
    }

    private void dic() {
    }

    private List did() {
        int v = this.jRa;
        int v1 = this.jPY - v;
        List list0 = new ArrayList();
        Object object0 = this.jQd;
        __monitor_enter(object0);
        int v2 = 0;
        int v3 = v;
        int v4 = v % 10000;
        int v5 = 0;
        int v6 = 0;
        while(true) {
        label_10:
            if(v4 >= v % 10000 + v1) {
                goto label_25;
            }
            try {
                if(((PackageWrapper)this.jQc.get(v4 % 10000)).dij()) {
                    ++v5;
                    if(v6 != 0) {
                        list0.add(new Pair(v3, v6));
                        v3 += v6;
                        if(list0.size() == 10) {
                            __monitor_exit(object0);
                            goto label_31;
                        }
                        v6 = 0;
                    }
                }
                else {
                    if(v5 != 0) {
                        v3 += v5;
                        v5 = 0;
                    }
                    ++v6;
                }
                ++v4;
                goto label_10;
            label_25:
                v2 = v6;
                __monitor_exit(object0);
                goto label_31;
            label_29:
                __monitor_exit(object0);
                throw throwable0;
            }
            catch(Throwable throwable0) {
                goto label_29;
            }
        }
        throw throwable0;
    label_31:
        if(v2 != 0 && list0.size() < 10) {
            list0.add(new Pair(v3, v2));
        }
        return list0;
    }

    private void die() {
    }

    private void dif() {
    }

    private void dil() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    protected void flushBuffer() {
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemFileData dataCameraFileSystemFileData0) {
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemPush dataCameraFileSystemPush0) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void qn(boolean z) {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void start() {
    }

    @Override  // dji.logic.album.manager.litchis.DJILoader
    public void stop() {
    }

    class dji.logic.album.manager.litchis.DJIFileLoaderGD610.1 {
        static final int[] jQH;
        static final int[] jQs;

        static {
            dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQs = new int[SubType.values().length];
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQs[SubType.THM.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQs[SubType.SCR.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQs[SubType.SUPER_RES.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQs[SubType.SUPER_RES_THM.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQs[SubType.SUPER_RES_SCR.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQs[SubType.JSON.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQs[SubType.EXIF.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQH = new int[DJIFileType.values().length];
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQH[DJIFileType.MOV.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQH[DJIFileType.MP4.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQH[DJIFileType.TIF.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQH[DJIFileType.TIFF_SEQ.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQH[DJIFileType.SEQ.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQH[DJIFileType.BOKEH.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.litchis.DJIFileLoaderGD610.1.jQH[DJIFileType.PANO.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

