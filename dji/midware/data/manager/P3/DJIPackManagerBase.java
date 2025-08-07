package dji.midware.data.manager.P3;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.log.DJILog;
import dji.log.DJILogUtils;
import dji.midware.data.model.common.ByteObject;
import dji.midware.data.packages.P3.RecvPack;
import dji.midware.reflect.MidwareInjectManager;
import dji.midware.reflect.MidwareToP3Injectable;
import dji.midware.util.BackgroundLooper;
import dji.midware.util.DJIDeviceUtils;
import dji.midware.util.SimpleComsumer.Callback;
import dji.midware.util.SimpleComsumer;
import dji.publics.DJIExecutor;
import java.util.concurrent.locks.ReentrantLock;

public abstract class DJIPackManagerBase {
    private static final int CHECK_MODULE_CAMERA_LOSE;
    private static final int DELAY_RC_CONNECT_CHECK;
    public static final int DRONE_DISCONNECT;
    private static final int EVENTBUS_CHECK_DELAY_TIME;
    private static final int MSG_EVENTBUS_POST_TOO_LONG;
    private static final int RC_CONNECT_ABNORMAL;
    private String TAG;
    private int byteOffset;
    private Callback callback;
    protected ReentrantLock connectCheckLock;
    private int count;
    protected DataCameraEvent curCameraEvent;
    private DataBaseProcessor dataBaseProcessor;
    protected boolean enabledSetDataEvent;
    private DJIEncryManager encryManager;
    protected Handler handler;
    byte[] header;
    protected boolean isCheck;
    byte[] mCopybuffer;
    private DataModuleEvent mCurCameraAlive;
    private Handler mEventBusConsumHandler;
    protected RcReceiveDataState mRcReceiveDataState;
    byte[] mTempbuffer;
    private MidwareToP3Injectable mToP3Injectable;
    private int[] mValidReceiverIdArray;
    byte[] mZerobuffer;
    byte[] mbuffer;
    protected String name;
    protected boolean needCheckEncrypt;
    private SimpleComsumer simpleComsumer;

    public DJIPackManagerBase() {
        this.mCurCameraAlive = DataModuleEvent.CameraLose;
        this.TAG = this.getClass().getSimpleName();
        this.needCheckEncrypt = true;
        this.isCheck = true;
        this.connectCheckLock = new ReentrantLock();
        this.mRcReceiveDataState = RcReceiveDataState.ABNORMAL;
        this.curCameraEvent = DataCameraEvent.ConnectLose;
        this.mToP3Injectable = MidwareInjectManager.getInstance().dGf();
        this.handler = new Handler(BackgroundLooper.getLooper(), new Handler.Callback() {
            final DJIPackManagerBase kfv;

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        });
        this.mEventBusConsumHandler = new Handler(DJIExecutor.getLooper(), new Handler.Callback() {
            final DJIPackManagerBase kfv;

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
                if(message0.what == 1 && this.kfv.simpleComsumer != null) {
                    DJILog.logWriteD("ConnectDebug", "eventbus consume time too long, name: " + this.kfv.simpleComsumer.getName() + "\nthread state: " + this.kfv.simpleComsumer.getState() + "\nstack trace: " + DJILogUtils.getThreadStack(this.kfv.simpleComsumer), "ConnectDebug");
                }
                return false;
            }
        });
        this.header = new byte[4];
        this.mbuffer = new byte[0x14000];
        this.mTempbuffer = new byte[0x14000];
        this.mZerobuffer = new byte[0x14000];
        this.callback = new Callback() {
            final DJIPackManagerBase kfv;

            @Override  // dji.midware.util.SimpleComsumer$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
                ByteObject byteObject0 = (ByteObject)message0.obj;
                int v = message0.arg2;
                System.arraycopy(byteObject0.getBytes(), 0, this.kfv.mbuffer, DJIPackManagerBase.access$200(this.kfv), v);
                byteObject0.recycle();
                DJIPackManagerBase.access$202(this.kfv, DJIPackManagerBase.access$200(this.kfv) + v);
                while(DJIPackManagerBase.access$300(this.kfv)) {
                }
                System.arraycopy(this.kfv.mZerobuffer, 0, this.kfv.mTempbuffer, 0, DJIPackManagerBase.access$200(this.kfv));
                System.arraycopy(this.kfv.mbuffer, DJIPackManagerBase.access$400(this.kfv), this.kfv.mTempbuffer, 0, DJIPackManagerBase.access$200(this.kfv));
                this.kfv.mCopybuffer = this.kfv.mbuffer;
                this.kfv.mbuffer = this.kfv.mTempbuffer;
                this.kfv.mTempbuffer = this.kfv.mCopybuffer;
                DJIPackManagerBase.access$402(this.kfv, 0);
            }

            @Override  // dji.midware.util.SimpleComsumer$Callback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteObject byteObject0) {
            }
        };
        this.mValidReceiverIdArray = new int[]{0, 7};
        if(!this.enabledSetDataEvent) {
            this.dataBaseProcessor = DataBaseProcessor.getInstance();
            this.encryManager = DJIEncryManager.getInstance();
        }
        this.simpleComsumer = new SimpleComsumer(this.callback, this.getClass().getSimpleName());
    }

    static String access$000(DJIPackManagerBase dJIPackManagerBase0) {
    }

    static int access$200(DJIPackManagerBase dJIPackManagerBase0) {
    }

    static int access$202(DJIPackManagerBase dJIPackManagerBase0, int v) {
    }

    static boolean access$300(DJIPackManagerBase dJIPackManagerBase0) {
    }

    static int access$400(DJIPackManagerBase dJIPackManagerBase0) {
    }

    static int access$402(DJIPackManagerBase dJIPackManagerBase0, int v) {
    }

    static DataModuleEvent access$500(DJIPackManagerBase dJIPackManagerBase0) {
        return dJIPackManagerBase0.mCurCameraAlive;
    }

    protected void checkModuleAlive(RecvPack recvPack0) {
    }

    private boolean findHead() {
        int v = this.indexOf(85);
        boolean z = v >= 0;
        if(z) {
            this.byteOffset += v;
            this.count -= v;
            return z;
        }
        this.byteOffset = 0;
        this.count = 0;
        return z;
    }

    public int getConsumerQueueSize() {
    }

    private int getLength() {
    }

    public SimpleComsumer getSimpleComsumer() {
    }

    protected abstract void handleAirConnection(RecvPack arg1);

    protected void handleRcConnectState() {
    }

    private int indexOf(byte b) {
        int v = 0;
        while(v < this.count) {
            if(this.mbuffer[this.byteOffset + v] != b) {
                ++v;
                continue;
            }
            return v;
        }
        return -1;
    }

    private boolean isInnerOrDebug() {
        return this.mToP3Injectable != null && ((this.mToP3Injectable.bCN()) || (this.mToP3Injectable.bCQ()));
    }

    private boolean isValidReceiverId(int v) {
        int[] arr_v = this.mValidReceiverIdArray;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(arr_v[v1] == v) {
                return true;
            }
        }
        return v == DJIDeviceUtils.dJa();
    }

    public void parse(byte[] arr_b, int v, int v1) {
    }

    private boolean parseOne() {
    }

    protected void remoteDisconnectMsg() {
    }

    protected void removeCheckRcConnectStateMsg() {
    }

    protected void sendDisconnectMsg(long v, int v1) {
        Message message0 = Message.obtain();
        message0.what = 1;
        message0.arg1 = v1;
        this.handler.sendMessageDelayed(message0, v);
    }

    protected void setCurCameraEvent(DataCameraEvent dataCameraEvent0) {

        class dji.midware.data.manager.P3.DJIPackManagerBase.5 implements Runnable {
            final DJIPackManagerBase kfv;

            dji.midware.data.manager.P3.DJIPackManagerBase.5(DJIPackManagerBase dJIPackManagerBase0) {
            }

            @Override
            public void run() {
            }
        }

    }

    protected void setCurCameraModuleEvent(DataModuleEvent dataModuleEvent0) {

        class dji.midware.data.manager.P3.DJIPackManagerBase.6 implements Runnable {
            final DJIPackManagerBase kfv;

            dji.midware.data.manager.P3.DJIPackManagerBase.6() {
                DJIPackManagerBase.this = dJIPackManagerBase0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private void setMsg(RecvPack recvPack0) {
    }

    public void setRcReceiveDataState(RcReceiveDataState rcReceiveDataState0) {

        class dji.midware.data.manager.P3.DJIPackManagerBase.4 implements Runnable {
            final DJIPackManagerBase kfv;

            dji.midware.data.manager.P3.DJIPackManagerBase.4() {
                DJIPackManagerBase.this = dJIPackManagerBase0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }
}

