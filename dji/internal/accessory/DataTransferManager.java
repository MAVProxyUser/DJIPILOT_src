package dji.internal.accessory;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.dji.frame.util.MD5;
import com.dji.frame.util.V_FileUtil;
import dji.common.error.DJIAccessoryAggregationError;
import dji.common.error.DJIError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonTransferFileRealTimeData;
import dji.midware.data.model.P3.DataCommonTransferFileRequest;
import dji.midware.data.model.P3.DataCommonTransferFileVerify;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.natives.GroudStation;
import dji.midware.transfer.base.ITransferFileObject.CommonTransferFileType;
import dji.midware.transfer.base.ITransferFileObject.CommonTransferVerifyType;
import dji.midware.util.BytesUtil;
import dji.sdk.accessory.speaker.AudioFileInfo;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.io.RandomAccessFile;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class DataTransferManager {
    public interface InternalTransferListener {
        void lg(int arg1);

        void onFailure(DJIError arg1);

        void onProgress(int arg1);

        void onStart();
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class InternalTransmissionState extends Enum {
        public static final enum InternalTransmissionState IDLE;
        public static final enum InternalTransmissionState READY_TO_TRANSMIT;
        public static final enum InternalTransmissionState TRANSMITTING;
        public static final enum InternalTransmissionState TRANSMIT_ENDING;
        public static final enum InternalTransmissionState UNKNOWN;
        private static final InternalTransmissionState[] jmb;

        static {
        }

        private InternalTransmissionState(String s, int v) {
        }

        public static InternalTransmissionState valueOf(String s) {
        }

        public static InternalTransmissionState[] values() {
        }
    }

    class TransferHandler extends Handler {
        final DataTransferManager jlY;

        private TransferHandler(DataTransferManager dataTransferManager0, Looper looper0) {
        }

        TransferHandler(DataTransferManager dataTransferManager0, Looper looper0, dji.internal.accessory.DataTransferManager.1 dataTransferManager$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    class WriteFileDataHandler extends Handler {
        final DataTransferManager jlY;

        WriteFileDataHandler(DataTransferManager dataTransferManager0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final int MAX_INPUT_SIZE;
    private static final String TAG;
    private static final int cSB;
    private String cacheFilePath;
    private RandomAccessFile iUf;
    private static final String jfH;
    private static final boolean jkU;
    private static final int jkV;
    private static final int jkW;
    private static final int jkX;
    private static final int jkY;
    private static final int jkZ;
    private CommonTransferVerifyType jlA;
    private ConcurrentHashMap jlB;
    private final Object jlC;
    private InternalTransmissionState jlD;
    private AACEncoder jlE;
    private int jlF;
    private int jlG;
    private long jlH;
    private int jlI;
    private AtomicInteger jlJ;
    private volatile int jlK;
    private volatile int jlL;
    private int jlM;
    private int[] jlN;
    private int jlO;
    private int jlP;
    private int jlQ;
    private long jlR;
    private long jlS;
    private boolean jlT;
    private long jlU;
    private long jlV;
    private boolean jlW;
    private static final int jla;
    private static final int jlb;
    private static final int jlc;
    private static final int jld;
    private static final int jle;
    private static final int jlf;
    private static final int jlg;
    private static final int jlh;
    private static final int jli;
    private static final int jlj;
    private static final int jlk;
    private static final int jll;
    private static final int jlm;
    private static final int jln;
    private static final String jlo;
    private DeviceType jlp;
    private String jlq;
    private int jlr;
    private CommonTransferFileType jls;
    private byte[] jlt;
    private InternalTransferListener jlu;
    private HandlerThread jlv;
    private TransferHandler jlw;
    private HandlerThread jlx;
    private WriteFileDataHandler jly;
    private DataCommonTransferFileRealTimeData jlz;
    private int receiverId;

    static {
    }

    public void Gb(int v) {
    }

    private boolean Gc(int v) {
    }

    private int Gd(int v) {
    }

    private float Ge(int v) {
    }

    private void IIl(byte[] arr_b) {
    }

    public boolean IIll(byte[] arr_b) {
    }

    private void LOGD(String s) {
    }

    private void LOGE(String s) {
    }

    static InternalTransferListener Wwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0) {
    }

    static TransferHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0) {
        dataTransferManager0.cWf();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0, String s) {
    }

    private static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioFileInfo audioFileInfo0) {
        byte[] arr_b = new byte[2];
        byte b = 0;
        arr_b[0] = audioFileInfo0.getStorageLocation() == null ? BytesUtil.getByte(2) : ((byte)(BytesUtil.getByte(2) | BytesUtil.getByte(audioFileInfo0.getStorageLocation().value()) << 6));
        if(audioFileInfo0.dMN() != null) {
            b = BytesUtil.getByte(audioFileInfo0.dMN().value() & 0x1F);
        }
        if(audioFileInfo0.dMM() != null) {
            b = (byte)(BytesUtil.getByte(audioFileInfo0.dMM().value()) << 5 | b);
        }
        arr_b[1] = b;
        return arr_b;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0, int v) {
    }

    static CommonTransferVerifyType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0, CommonTransferVerifyType iTransferFileObject$CommonTransferVerifyType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b, boolean z) {
        if(this.cVW() == InternalTransmissionState.TRANSMIT_ENDING && (this.jlO == arr_b.length + this.jlQ || this.jlO == this.jlQ)) {
            this.jlT = true;
        }
        if(v % 10 == 1 || (z)) {
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("Sending pack now! Current sending sequence=");
            stringBuilder0.append(v);
            stringBuilder0.append(" isResend:");
            stringBuilder0.append(z);
        }
        this.jlz.LG(v);
        this.jlz.QQOOOOOO(arr_b);
        this.jlz.ej(Boolean.valueOf(this.jlT));
        this.jlz.LH(arr_b.length);
        this.jlz.start();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0, int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0, int v, byte[] arr_b) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataTransferManager dataTransferManager0, byte[] arr_b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonTransferFileType iTransferFileObject$CommonTransferFileType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioFileInfo audioFileInfo0, InternalTransferListener dataTransferManager$InternalTransferListener0) {
    }

    public InternalTransmissionState cVW() {
    }

    public DJIError cVX() {
    }

    private void cVY() {

        class dji.internal.accessory.DataTransferManager.1 implements DJIDataCallBack {
            final DataCommonTransferFileRequest jlX;
            final DataTransferManager jlY;

            dji.internal.accessory.DataTransferManager.1(DataTransferManager dataTransferManager0, DataCommonTransferFileRequest dataCommonTransferFileRequest0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void cVZ() {
    }

    private void cWa() {
    }

    private void cWb() {
    }

    private void cWc() {
    }

    private void cWd() {
    }

    private void cWe() {
    }

    private void cWf() {
        byte[] arr_b1;
        byte[] arr_b = this.cWk();
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("Verify the file infothe length of file Data：");
        stringBuilder0.append((arr_b == null ? null : ((int)arr_b.length)));
        if(arr_b == null) {
            TransferHandler dataTransferManager$TransferHandler0 = this.jlw;
            if(dataTransferManager$TransferHandler0 != null) {
                dataTransferManager$TransferHandler0.sendMessage(dataTransferManager$TransferHandler0.obtainMessage(7));
            }
            InternalTransferListener dataTransferManager$InternalTransferListener0 = this.jlu;
            if(dataTransferManager$InternalTransferListener0 != null) {
                dataTransferManager$InternalTransferListener0.onFailure(DJIAccessoryAggregationError.CANCELED_BY_USER);
            }
            return;
        }
        switch(dji.internal.accessory.DataTransferManager.4.jma[this.jlA.ordinal()]) {
            case 1: {
                arr_b1 = BytesUtil.os(MD5.getMD5(arr_b));
                goto label_21;
            }
            case 2: {
                arr_b1 = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GroudStation.native_calcCrc16(arr_b));
            label_21:
                DataCommonTransferFileVerify dataCommonTransferFileVerify0 = DataCommonTransferFileVerify.newInstance(this.jlp, this.receiverId);
                dataCommonTransferFileVerify0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jlA).QQOOOO(arr_b1).start(new DJIDataCallBack(dataCommonTransferFileVerify0) {
                    final DataTransferManager jlY;
                    final DataCommonTransferFileVerify jlZ;

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                        if(DataTransferManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jlY) != null) {
                            DataTransferManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jlY).sendMessage(DataTransferManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jlY).obtainMessage(7));
                        }
                        this.jlY.jlD = InternalTransmissionState.IDLE;
                        if(DataTransferManager.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.jlY) != null) {
                            DJIError dJIError0 = DJIAccessoryAggregationError.getDJIError(ccode0);
                            DataTransferManager.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.jlY).onFailure(dJIError0);
                        }
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                });
                return;
            }
            default: {
                InternalTransferListener dataTransferManager$InternalTransferListener1 = this.jlu;
                if(dataTransferManager$InternalTransferListener1 != null) {
                    dataTransferManager$InternalTransferListener1.onFailure(DJIAccessoryAggregationError.getDJIError(Ccode.FM_CRC_WRONG));
                }
                return;
            }
        }
    }

    private void cWg() {

        class dji.internal.accessory.DataTransferManager.3 implements DJIGetCallback {
            final DataTransferManager jlY;

            dji.internal.accessory.DataTransferManager.3(DataTransferManager dataTransferManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    private void cWh() {
    }

    private boolean cWi() {
        return this.jlD == InternalTransmissionState.TRANSMIT_ENDING && this.jlQ == this.jlO && this.jlB.size() == 0;
    }

    private boolean cWj() {
    }

    private byte[] cWk() {
    }

    private void cWl() {
    }

    private void cWm() {
        AACEncoder aACEncoder0 = this.jlE;
        if(aACEncoder0 != null) {
            aACEncoder0.close();
            this.jlE = null;
        }
    }

    private int cWn() {
    }

    private byte[] cc(int v, int v1) {
    }

    private void cd(int v, int v1) {
        if(this.ce(v, v1)) {
            ++this.jlR;
            return;
        }
        this.jlS = (long)v;
        while(this.jlL < v1) {
            this.jlJ.incrementAndGet();
            byte[] arr_b = (byte[])this.jlB.remove(Integer.valueOf(this.jlL));
            if(arr_b != null) {
                this.jlM += arr_b.length;
            }
            ++this.jlL;
        }
        if(this.jlS % 10L == 1L || this.jlJ.get() == 0) {
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("Current ACK Seq: AckSeq=");
            stringBuilder0.append(v);
            stringBuilder0.append(" nextConsequentSeq=");
            stringBuilder0.append(v1);
            stringBuilder0.append(" free=");
            stringBuilder0.append(this.jlJ);
        }
        if(this.jlu != null) {
            this.jlu.onProgress(this.Gd(this.jlM));
        }
        if(v + 1 > v1) {
            this.jlV = System.currentTimeMillis();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, ((byte[])this.jlB.get(Integer.valueOf(v1))));
        }
        else if(System.currentTimeMillis() - this.jlV >= ((long)(this.jlK * 6))) {
            this.jlV = System.currentTimeMillis();
            this.jlK = Math.max(this.jlK - 2, 25);
        }
        if(this.Gc(v)) {
            this.cWe();
        }
    }

    private boolean ce(int v, int v1) {
    }

    private void clearCacheData() {
        this.jlU = -1L;
        this.jlV = 0L;
        this.jlH = 0L;
        this.jlG = -1;
        this.jlB.clear();
        this.cWl();
        this.cWm();
        this.jlP = 0;
        this.jlO = 0;
        this.jlQ = 0;
        this.jlF = 0;
        this.jlL = 0;
        this.jlM = 0;
        this.jlR = 0L;
        this.jlS = 0L;
        this.jlW = false;
        V_FileUtil.deleteFile((this.cacheFilePath + this.jlq));
        this.jlD = InternalTransmissionState.IDLE;
        this.jlu = null;
        this.jlJ.set(this.jlI);
    }

    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCommonTransferFileRealTimeData dataCommonTransferFileRealTimeData0) {
    }

    public void pI(boolean z) {
    }

    private void vK(String s) {
    }

    class dji.internal.accessory.DataTransferManager.4 {
        static final int[] jma;

        static {
        }
    }

}

