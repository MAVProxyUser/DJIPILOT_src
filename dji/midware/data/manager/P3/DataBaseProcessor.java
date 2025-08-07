package dji.midware.data.manager.P3;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.lmax.disruptor.EventHandler;
import com.lmax.disruptor.RingBuffer;
import com.lmax.disruptor.TimeoutException;
import com.lmax.disruptor.dsl.Disruptor;
import dji.log.DJILog;
import dji.midware.data.packages.P3.Pack;
import dji.midware.data.packages.P3.RecvPack;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class DataBaseProcessor {
    public static class DataBean {
        DJIDataCallBack jCK;
        SendPack kgK;
        boolean kgL;
        boolean kgM;
        ProcessCallback processCallback;
        RecvPack recvPack;

    }

    class MyHandler extends Handler {
        final DataBaseProcessor kgJ;

        public MyHandler(DataBaseProcessor dataBaseProcessor0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    public interface ProcessCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SendPack arg1, DJIDataCallBack arg2, RecvPack arg3, boolean arg4);
    }

    static class SingletonHolder {
        private static final DataBaseProcessor kgN;

        static {
        }

        static DataBaseProcessor dpF() {
            return SingletonHolder.kgN;
        }
    }

    class SpecialDataBeanConsumer implements EventHandler {
        final DataBaseProcessor kgJ;

        private SpecialDataBeanConsumer(DataBaseProcessor dataBaseProcessor0) {
        }

        SpecialDataBeanConsumer(DataBaseProcessor dataBaseProcessor0, dji.midware.data.manager.P3.DataBaseProcessor.1 dataBaseProcessor$10) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBeanEvent dataBeanEvent0, long v, boolean z) throws Exception {
            if(DataBaseProcessor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kgJ) == null) {
                this.kgJ.kgD = Thread.currentThread();
            }
            DataBaseProcessor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kgJ, dataBeanEvent0.dpG(), dataBeanEvent0.getKey());
        }

        @Override  // com.lmax.disruptor.EventHandler
        public void onEvent(Object object0, long v, boolean z) throws Exception {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DataBeanEvent)object0), v, z);
        }
    }

    private static final int MSG_TIMEOUT;
    private static final String TAG;
    private Handler handler;
    private HandlerThread handlerThread;
    private static final int kgA;
    private static final int kgB;
    private Disruptor kgC;
    private Thread kgD;
    private ThreadFactory kgE;
    private int kgF;
    private boolean kgG;
    private int kgH;
    private static final int kgI;
    boolean kgu;
    AtomicInteger kgv;
    AtomicInteger kgw;
    ConcurrentHashMap kgx;
    Runnable kgy;
    private ConcurrentHashMap kgz;

    private DataBaseProcessor() {

        class dji.midware.data.manager.P3.DataBaseProcessor.1 implements Runnable {
            final DataBaseProcessor kgJ;

            dji.midware.data.manager.P3.DataBaseProcessor.1() {
                DataBaseProcessor.this = dataBaseProcessor0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    DataBaseProcessor(dji.midware.data.manager.P3.DataBaseProcessor.1 dataBaseProcessor$10) {
    }

    private void IM(int v) {
    }

    public void O(long v) throws TimeoutException {
    }

    static Thread Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBaseProcessor dataBaseProcessor0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pack pack0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBean dataBaseProcessor$DataBean0, int v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pack pack0) {
        return pack0.seq | (pack0.cmdSet << 24 | pack0.cmdId << 16);
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBaseProcessor dataBaseProcessor0) {
    }

    static ConcurrentHashMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBaseProcessor dataBaseProcessor0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RingBuffer ringBuffer0) {
        if(this.kgF % 500 == 0) {
            DJILog.saveConnectDebug(("---send disruptor capacity: " + ringBuffer0.remainingCapacity()));
            this.kgF = 0;
        }
        ++this.kgF;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBean dataBaseProcessor$DataBean0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBaseProcessor dataBaseProcessor0, DataBean dataBaseProcessor$DataBean0, int v) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SendPack sendPack0, DJIDataCallBack dJIDataCallBack0, ProcessCallback dataBaseProcessor$ProcessCallback0, boolean z, boolean z1, boolean z2) {
    }

    public void dpD() {
        this.dpE();
    }

    private void dpE() {
    }

    public static DataBaseProcessor getInstance() {
    }

    class dji.midware.data.manager.P3.DataBaseProcessor.2 implements ThreadFactory {
        final DataBaseProcessor kgJ;

        dji.midware.data.manager.P3.DataBaseProcessor.2(DataBaseProcessor dataBaseProcessor0) {
        }

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }

}

