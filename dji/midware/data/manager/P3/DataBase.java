package dji.midware.data.manager.P3;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataAppOperation.APP_OPERATION_STATE;
import dji.midware.data.model.P3.DataAppOperation;
import dji.midware.data.packages.P3.Pack;
import dji.midware.data.packages.P3.RecvPack;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.BackgroundLooper;
import dji.midware.util.BytesUtil;
import dji.midware.util.DJIEventBusUtil;
import dji.publics.DJIExecutor.Purpose;
import dji.publics.DJIExecutor;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DATA_TYPE extends Enum {
        public static final enum DATA_TYPE LOCAL;
        public static final enum DATA_TYPE PUSH;
        public static final enum DATA_TYPE REMOTE;
        private static final DATA_TYPE[] kgr;

        static {
        }

        private DATA_TYPE(String s, int v) {
        }

        public static DATA_TYPE valueOf(String s) {
        }

        public static DATA_TYPE[] values() {
        }
    }

    protected static final int DELAY_PUSH_LOSE;
    protected static final int OVERALL_MSG;
    private static final String TAG;
    public byte[] _recData;
    protected byte[] _sendData;
    private static ExecutorService cachedThreadPool;
    public Ccode ccode;
    private DATA_TYPE dataType;
    private DJIEncryManager encryManager;
    private Future future;
    protected static Handler handler;
    public boolean isNeedPushLosed;
    protected boolean isPushLosed;
    protected SparseArray isPushLosedList;
    protected boolean isRegist;
    public boolean isRemoteModel;
    private static HashMap mytestlist;
    protected Pack pack;
    private ProcessCallback processCallback;
    private static DataBaseProcessor processor;
    protected SparseArray recDatas;
    protected int receiverID;
    private int recordType;
    protected RecvPack recvPack;
    protected int senderID;
    private boolean testDump;

    static {
        DataBase.handler = new Handler(BackgroundLooper.getLooper(), new Handler.Callback() {
            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        });
        DataBase.cachedThreadPool = DJIExecutor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Purpose.URGENT);
        DataBase.processor = DataBaseProcessor.getInstance();
        DataBase.mytestlist = new HashMap();
    }

    public DataBase() {
    }

    public DataBase(boolean z) {
    }

    static void access$000(DataBase dataBase0, SendPack sendPack0, DJIDataCallBack dJIDataCallBack0, RecvPack recvPack0, boolean z) {
    }

    static void access$100(DataBase dataBase0, DJIDataCallBack dJIDataCallBack0, boolean z) {
    }

    static void access$200(DataBase dataBase0, DJIDataCallBack dJIDataCallBack0, Ccode ccode0, boolean z) {
    }

    private String byteArrayToStr(byte[] arr_b) {
        if(arr_b == null) {
            return null;
        }
        if(arr_b.length == 0) {
            return "Null";
        }
        StringBuffer stringBuffer0 = new StringBuffer();
        for(int v = 0; v < arr_b.length; ++v) {
            stringBuffer0.append(v);
            stringBuffer0.append(": ");
            stringBuffer0.append(Integer.toHexString(arr_b[v] & 0xFF));
            stringBuffer0.append("\n");
        }
        return stringBuffer0.toString();
    }

    private void callBackFailure(DJIDataCallBack dJIDataCallBack0, Ccode ccode0, boolean z) {

        class dji.midware.data.manager.P3.DataBase.6 implements Runnable {
            final DataBase kgl;
            final DJIDataCallBack kgo;

            dji.midware.data.manager.P3.DataBase.6(DataBase dataBase0, DJIDataCallBack dJIDataCallBack0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void callbackSuccess(DJIDataCallBack dJIDataCallBack0, boolean z) {

        class dji.midware.data.manager.P3.DataBase.5 implements Runnable {
            final DataBase kgl;
            final DJIDataCallBack kgo;

            dji.midware.data.manager.P3.DataBase.5(DataBase dataBase0, DJIDataCallBack dJIDataCallBack0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void cancel() {
    }

    private boolean cancelFuture() {
    }

    public void clear() {
    }

    private static void collectpackInfo(SendPack sendPack0) {
    }

    protected abstract void doPack();

    public static void dumpPackInfo() {
    }

    public Number get(int v, int v1, Class class0) {
    }

    public Number get(int v, int v1, Class class0, int v2) {
        byte[] arr_b = v2 < 0 || this.recDatas.size() <= 0 || this.recDatas.get(v2) == null ? this._recData : ((byte[])this.recDatas.get(v2));
        if(class0 == Short.class) {
            return BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v, v1);
        }
        if(class0 == Integer.class) {
            return BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v, v1);
        }
        if(class0 == Long.class) {
            return BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v, v1);
        }
        if(class0 == Float.class) {
            return BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v, v1);
        }
        if(class0 == Double.class) {
            return BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v, v1);
        }
        if(class0 == BigInteger.class) {
            return BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v, v1);
        }
        return class0 == Byte.class ? BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v, v1) : null;
    }

    protected String get(int v, int v1) {
    }

    protected String get(int v, int v1, int v2) {
    }

    public Number getByCopy(int v, int v1, Class class0, int v2) {
    }

    public int getDataNumber() {
    }

    protected DATA_TYPE getDataType() {
    }

    public Pack getPack() {
        return this.pack;
    }

    protected int getPushLoseDelayTime() {
    }

    public byte[] getRecData() {
    }

    protected byte[] getRecData(int v, int v1, int v2) {
    }

    public int getRecDataLen() {
    }

    protected byte[] getSendData() {
    }

    public int getSenderId() {
    }

    public int getSenderType() {
    }

    protected String getUTF8(int v, int v1) {
    }

    protected String getUTF8(int v, int v1, int v2) {
    }

    public void interrupt() {
    }

    protected boolean isChanged(byte[] arr_b) {
    }

    public boolean isGetted() {
    }

    public boolean isGetted(int v) {
    }

    public boolean isGettedPack() {
    }

    private boolean isNeedPushAll() {
    }

    public boolean isPushLosed() {
    }

    public boolean isPushLosed(int v) {
    }

    protected boolean isWantPush() {
    }

    public void join() {
    }

    protected boolean needRecord(SendPack sendPack0) {
    }

    protected void notifyPushLoseIndexChanged(boolean z) {
    }

    public void onRecvPackSeted(RecvPack recvPack0) {
    }

    public void outerSetPushRecPack(Pack pack0) {
    }

    protected void post() {
    }

    private void postDataToUtmissIfNeed() {
    }

    public void postMockPush(byte[] arr_b, int v, int v1) throws IllegalAccessException, InvocationTargetException, InstantiationException {
    }

    private SendPack preprocessPack(SendPack sendPack0) {
    }

    protected void recordAckFailed(SendPack sendPack0) {
        if((this.needRecord(sendPack0)) && sendPack0.data != null && sendPack0.data.length >= 1) {
            DataAppOperation dataAppOperation0 = new DataAppOperation(false);
            int v = sendPack0.data[0];
            int v1 = this.recordType;
            if(v1 == 0) {
                dataAppOperation0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, APP_OPERATION_STATE.ACK_FAILED);
            }
            else if(v1 == 1) {
                dataAppOperation0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, APP_OPERATION_STATE.ACK_FAILED, true);
            }
            DJIEventBusUtil.getDefault().post(dataAppOperation0);
        }
    }

    protected void recordAckSuccess(SendPack sendPack0) {
    }

    protected void recordSend(SendPack sendPack0) {
    }

    private void sendPackResult(SendPack sendPack0, DJIDataCallBack dJIDataCallBack0, RecvPack recvPack0, boolean z) {

        class dji.midware.data.manager.P3.DataBase.3 implements Callable {
            final DataBase kgl;
            final RecvPack kgm;
            final SendPack kgn;
            final DJIDataCallBack kgo;
            final boolean kgp;

            dji.midware.data.manager.P3.DataBase.3(DataBase dataBase0, RecvPack recvPack0, SendPack sendPack0, DJIDataCallBack dJIDataCallBack0, boolean z) {
            }

            @Override
            public Object call() throws Exception {
            }

            public Integer dpB() {
            }
        }

    }

    protected void setPushLose() {
    }

    protected void setPushLose(int v) {
    }

    protected void setPushRecData(byte[] arr_b) {
    }

    protected void setPushRecPack(Pack pack0) {
        int v = 0;
        if(this.isNeedPushLosed) {
            this.isPushLosed = false;
            SparseArray sparseArray0 = this.isPushLosedList;
            if(sparseArray0 != null) {
                Boolean boolean0 = (Boolean)sparseArray0.get(pack0.senderId, null);
                this.isPushLosedList.put(pack0.senderId, Boolean.FALSE);
                if(boolean0 == null || (boolean0.booleanValue())) {
                    v = 1;
                }
            }
            DataBase.handler.removeMessages(0xFF, this);
            DataBase.handler.sendMessageDelayed(DataBase.handler.obtainMessage(0xFF, this), ((long)this.getPushLoseDelayTime()));
            DataBase.handler.removeMessages(pack0.senderId, this);
            DataBase.handler.sendMessageDelayed(DataBase.handler.obtainMessage(pack0.senderId, this), ((long)this.getPushLoseDelayTime()));
        }
        Pack pack1 = this.pack;
        if(pack1 != null && ((pack1 instanceof RecvPack))) {
            RecvPack recvPack0 = (RecvPack)pack1;
        }
        this.pack = pack0;
        this.setPushRecData(pack0.data);
        if(v != 0) {
            this.notifyPushLoseIndexChanged(true);
        }
    }

    public void setRecData(byte[] arr_b) {
    }

    public DataBase setReceiverId(int v) {
    }

    public Object setReceiverId(int v, Class class0) {
    }

    private void setRecvPack(RecvPack recvPack0) {
    }

    protected void specialChangePackWhenMultiRc(SendPack sendPack0) {
    }

    public void start(SendPack sendPack0) {
    }

    protected void start(SendPack sendPack0, DJIDataCallBack dJIDataCallBack0) {
    }

    protected void start(SendPack sendPack0, DJIDataCallBack dJIDataCallBack0, boolean z) {
    }

    protected int startWithSpecialChannel(SendPack sendPack0) {
    }

    private void submitTask(SendPack sendPack0, DJIDataCallBack dJIDataCallBack0, boolean z, boolean z1) {
    }

    public void swapValidData(int v) {
    }

    protected void syncStart(SendPack sendPack0) {
        AtomicBoolean atomicBoolean0 = new AtomicBoolean(false);
        CountDownLatch countDownLatch0 = new CountDownLatch(1);
        this.start(sendPack0, new DJIDataCallBack(atomicBoolean0, countDownLatch0) {
            final DataBase kgl;
            final AtomicBoolean kgq;
            final CountDownLatch val$latch;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
        if(!atomicBoolean0.get()) {
            try {
                countDownLatch0.await();
            }
            catch(InterruptedException interruptedException0) {
                interruptedException0.printStackTrace();
            }
            return;
        }
    }

    class dji.midware.data.manager.P3.DataBase.2 implements ProcessCallback {
        final DataBase kgl;

        dji.midware.data.manager.P3.DataBase.2(DataBase dataBase0) {
        }

        @Override  // dji.midware.data.manager.P3.DataBaseProcessor$ProcessCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SendPack sendPack0, DJIDataCallBack dJIDataCallBack0, RecvPack recvPack0, boolean z) {
        }
    }

}

