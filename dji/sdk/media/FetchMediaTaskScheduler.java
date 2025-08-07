package dji.sdk.media;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public class FetchMediaTaskScheduler {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FetchMediaTaskSchedulerState extends Enum {
        public static final enum FetchMediaTaskSchedulerState EXECUTING;
        public static final enum FetchMediaTaskSchedulerState IDLE;
        public static final enum FetchMediaTaskSchedulerState SUSPENDED;
        public static final enum FetchMediaTaskSchedulerState UNKNOWN;
        private static final FetchMediaTaskSchedulerState[] lHB;

        static {
        }

        private FetchMediaTaskSchedulerState(String s, int v) {
            super(s, v);
        }

        public static FetchMediaTaskSchedulerState valueOf(String s) {
        }

        public static FetchMediaTaskSchedulerState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class InternalState extends Enum {
        public static final enum InternalState lHC;
        public static final enum InternalState lHD;
        public static final enum InternalState lHE;
        public static final enum InternalState lHF;
        public static final enum InternalState lHG;
        public static final enum InternalState lHH;
        public static final enum InternalState lHI;
        private static final InternalState[] lHJ;

        static {
        }

        private InternalState(String s, int v) {
            super(s, v);
        }

        public static InternalState valueOf(String s) {
        }

        public static InternalState[] values() {
        }
    }

    class WorkingLoopHandler extends Handler {
        final FetchMediaTaskScheduler lHy;

        private WorkingLoopHandler(FetchMediaTaskScheduler fetchMediaTaskScheduler0, Looper looper0) {
        }

        WorkingLoopHandler(FetchMediaTaskScheduler fetchMediaTaskScheduler0, Looper looper0, dji.sdk.media.FetchMediaTaskScheduler.1 fetchMediaTaskScheduler$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final String TAG;
    private Condition condition;
    private boolean lHj;
    private FetchMediaTaskSchedulerState lHk;
    private List lHl;
    private InternalState lHm;
    private Lock lHn;
    private CompletionCallback lHo;
    private CompletionCallback lHp;
    private WorkingLoopHandler lHq;
    private HandlerThread lHr;
    private static final ArrayList lHs;
    private static final int lHt;
    private static final int lHu;
    private static final int lHv;
    private Lock lock;

    static {
        FetchMediaTaskScheduler.lHs = new ArrayList();
    }

    private void Kkkkkkkkk(DJIError dJIError0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {
        WorkingLoopHandler fetchMediaTaskScheduler$WorkingLoopHandler0 = this.lHq;
        if(fetchMediaTaskScheduler$WorkingLoopHandler0 != null) {
            Message message0 = fetchMediaTaskScheduler$WorkingLoopHandler0.obtainMessage(1);
            message0.obj = commonCallbacks$CompletionCallback0;
            this.lHq.sendMessageDelayed(message0, 4000L);
        }
    }

    public void Www(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTaskScheduler fetchMediaTaskScheduler0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTaskScheduler fetchMediaTaskScheduler0) {
        return fetchMediaTaskScheduler0.lHj;
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTaskScheduler fetchMediaTaskScheduler0) {
    }

    static InternalState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTaskScheduler fetchMediaTaskScheduler0) {
        return fetchMediaTaskScheduler0.lHm;
    }

    static WorkingLoopHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTaskScheduler fetchMediaTaskScheduler0) {
    }

    static Condition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTaskScheduler fetchMediaTaskScheduler0) {
        return fetchMediaTaskScheduler0.condition;
    }

    static CompletionCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTaskScheduler fetchMediaTaskScheduler0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTask fetchMediaTask0) {
        this.lock.lock();
        try {
            this.lHl.add(0, fetchMediaTask0);
            this.condition.signal();
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
        this.lock.unlock();
    }

    static CompletionCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTaskScheduler fetchMediaTaskScheduler0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private CompletionCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, FetchMediaTaskContent fetchMediaTaskContent0, Callback fetchMediaTask$Callback0) {
        return new CompletionCallback(fetchMediaTask$Callback0, mediaFile0, fetchMediaTaskContent0) {
            final MediaFile cPw;
            final Callback lHw;
            final FetchMediaTaskContent lHx;
            final FetchMediaTaskScheduler lHy;

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        };
    }

    static InternalState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTaskScheduler fetchMediaTaskScheduler0, InternalState fetchMediaTaskScheduler$InternalState0) {
        fetchMediaTaskScheduler0.lHm = fetchMediaTaskScheduler$InternalState0;
        return fetchMediaTaskScheduler$InternalState0;
    }

    static Lock Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTaskScheduler fetchMediaTaskScheduler0) {
        return fetchMediaTaskScheduler0.lock;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback fetchMediaTask$Callback0, MediaFile mediaFile0, FetchMediaTaskContent fetchMediaTaskContent0, DJIError dJIError0) {

        class dji.sdk.media.FetchMediaTaskScheduler.2 implements Runnable {
            final MediaFile cPw;
            final Callback lHw;
            final FetchMediaTaskContent lHx;
            final FetchMediaTaskScheduler lHy;
            final DJIError val$error;

            dji.sdk.media.FetchMediaTaskScheduler.2(FetchMediaTaskScheduler fetchMediaTaskScheduler0, Callback fetchMediaTask$Callback0, MediaFile mediaFile0, FetchMediaTaskContent fetchMediaTaskContent0, DJIError dJIError0) {
            }

            @Override
            public void run() {
                Callback fetchMediaTask$Callback0 = this.lHw;
                if(fetchMediaTask$Callback0 != null) {
                    fetchMediaTask$Callback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cPw, this.lHx, this.val$error);
                }
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTaskScheduler fetchMediaTaskScheduler0, DJIError dJIError0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTaskScheduler fetchMediaTaskScheduler0, Callback fetchMediaTask$Callback0, MediaFile mediaFile0, FetchMediaTaskContent fetchMediaTaskContent0, DJIError dJIError0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchMediaTask fetchMediaTask0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, FetchMediaTaskContent fetchMediaTaskContent0) {
    }

    private void dOA() {
    }

    private void dOB() {
    }

    private void dOC() {
    }

    public FetchMediaTaskSchedulerState dOu() {
    }

    public List dOv() {
    }

    public void dOw() {
    }

    public boolean dOx() {
    }

    private void dOy() {
    }

    private boolean dOz() {
    }

    public void destroy() {
        this.lock.lock();
        try {
            this.lHm = InternalState.lHH;
            this.dOB();
            this.condition.signal();
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
        this.lock.unlock();
    }

    public void init() {
        this.lock.lock();
        try {
            this.lHm = InternalState.lHE;
            this.dOy();
            if(this.lHq != null) {
                this.lHq.sendEmptyMessage(2);
            }
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
        this.lock.unlock();
    }

    public void resume(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void vD(boolean z) {
    }

    class dji.sdk.media.FetchMediaTaskScheduler.3 {
        static final int[] lHA;
        static final int[] lHz;

        static {
        }
    }

}

