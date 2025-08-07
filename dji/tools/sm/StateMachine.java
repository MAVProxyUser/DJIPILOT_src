package dji.tools.sm;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Vector;

public class StateMachine {
    public static class LogRec {
        private IState mDstState;
        private String mInfo;
        private IState mOrgState;
        private StateMachine mSm;
        private IState mState;
        private long mTime;
        private int mWhat;

        LogRec(StateMachine stateMachine0, Message message0, String s, IState iState0, IState iState1, IState iState2) {
        }

        public IState getDestState() {
        }

        public String getInfo() {
        }

        public IState getOriginalState() {
        }

        public IState getState() {
            return this.mState;
        }

        public long getTime() {
        }

        public long getWhat() {
            return (long)this.mWhat;
        }

        @Override
        public String toString() {
        }

        public void update(StateMachine stateMachine0, Message message0, String s, IState iState0, IState iState1, IState iState2) {
        }
    }

    static class LogRecords {
        private static final int DEFAULT_SIZE;
        private int mCount;
        private boolean mLogOnlyTransitions;
        private Vector mLogRecVector;
        private int mMaxSize;
        private int mOldestIndex;

        private LogRecords() {
        }

        LogRecords(dji.tools.sm.StateMachine.1 stateMachine$10) {
        }

        static int access$1700(LogRecords stateMachine$LogRecords0) {
        }

        static Vector access$1800(LogRecords stateMachine$LogRecords0) {
        }

        void add(StateMachine stateMachine0, Message message0, String s, IState iState0, IState iState1, IState iState2) {
        }

        void cleanup() {
        }

        int count() {
        }

        LogRec get(int v) {
        }

        boolean logOnlyTransitions() {
            __monitor_enter(this);
            __monitor_exit(this);
            return this.mLogOnlyTransitions;
        }

        void setLogOnlyTransitions(boolean z) {
        }

        void setSize(int v) {
        }

        int size() {
        }
    }

    static class SmHandler extends Handler {
        class HaltingState extends State {
            private HaltingState(SmHandler stateMachine$SmHandler0) {
            }

            HaltingState(SmHandler stateMachine$SmHandler0, dji.tools.sm.StateMachine.1 stateMachine$10) {
            }

            @Override  // dji.tools.sm.State
            public boolean processMessage(Message message0) {
                return true;
            }
        }

        class QuittingState extends State {
            private QuittingState() {
            }

            QuittingState(dji.tools.sm.StateMachine.1 stateMachine$10) {
            }

            @Override  // dji.tools.sm.State
            public boolean processMessage(Message message0) {
                return false;
            }
        }

        class StateInfo {
            boolean active;
            StateInfo parentStateInfo;
            State state;

            private StateInfo(SmHandler stateMachine$SmHandler0) {
            }

            StateInfo(dji.tools.sm.StateMachine.1 stateMachine$10) {
            }

            @Override
            public String toString() {
            }
        }

        private boolean mDbg;
        private ArrayList mDeferredMessages;
        private State mDestState;
        private HaltingState mHaltingState;
        private boolean mHasQuit;
        private State mInitialState;
        private boolean mIsConstructionCompleted;
        private LogRecords mLogRecords;
        private QuittingState mQuittingState;
        private StateMachine mSm;
        private static final Object mSmHandlerObj;
        private HashMap mStateInfo;
        private StateInfo[] mStateStack;
        private int mStateStackTopIndex;
        private StateInfo[] mTempStateStack;
        private int mTempStateStackCount;
        private boolean mTransitionInProgress;

        static {
            SmHandler.mSmHandlerObj = new Object();
        }

        private SmHandler(Looper looper0, StateMachine stateMachine0) {
            super(looper0);
            this.mHasQuit = false;
            this.mDbg = false;
            this.mLogRecords = new LogRecords(null);
            this.mStateStackTopIndex = -1;
            this.mHaltingState = new HaltingState(this, null);
            this.mQuittingState = new QuittingState(this, null);
            this.mStateInfo = new HashMap();
            this.mTransitionInProgress = false;
            this.mDeferredMessages = new ArrayList();
            this.mSm = stateMachine0;
            this.addState(this.mHaltingState, null);
            this.addState(this.mQuittingState, null);
        }

        SmHandler(Looper looper0, StateMachine stateMachine0, dji.tools.sm.StateMachine.1 stateMachine$10) {
            this(looper0, stateMachine0);
        }

        static void access$1000(SmHandler stateMachine$SmHandler0, State state0) {
        }

        static void access$1200(SmHandler stateMachine$SmHandler0, IState iState0) {
        }

        static HaltingState access$1300(SmHandler stateMachine$SmHandler0) {
        }

        static void access$1400(SmHandler stateMachine$SmHandler0, Message message0) {
        }

        static boolean access$1500(SmHandler stateMachine$SmHandler0) {
        }

        static LogRecords access$1600(SmHandler stateMachine$SmHandler0) {
            return stateMachine$SmHandler0.mLogRecords;
        }

        static ArrayList access$1900(SmHandler stateMachine$SmHandler0) {
        }

        static boolean access$2000(SmHandler stateMachine$SmHandler0, Message message0) {
        }

        static void access$2100(SmHandler stateMachine$SmHandler0) {
        }

        static void access$2200(SmHandler stateMachine$SmHandler0) {
        }

        static boolean access$2300(SmHandler stateMachine$SmHandler0) {
        }

        static void access$2400(SmHandler stateMachine$SmHandler0, boolean z) {
            stateMachine$SmHandler0.setDbg(z);
        }

        static void access$2500(SmHandler stateMachine$SmHandler0) {
        }

        static StateMachine access$300(SmHandler stateMachine$SmHandler0) {
            return stateMachine$SmHandler0.mSm;
        }

        static StateInfo access$900(SmHandler stateMachine$SmHandler0, State state0, State state1) {
        }

        private final StateInfo addState(State state0, State state1) {
        }

        private final void cleanupAfterQuitting() {
        }

        private final void completeConstruction() {
        }

        private final void deferMessage(Message message0) {
        }

        private final IState getCurrentState() {
        }

        @Override  // android.os.Handler
        public final void handleMessage(Message message0) {
        }

        private final void invokeEnterMethods(int v) {
        }

        private final void invokeExitMethods(StateInfo stateMachine$SmHandler$StateInfo0) {
        }

        private final boolean isDbg() {
        }

        private final boolean isQuit(Message message0) {
        }

        private final void moveDeferredMessageAtFrontOfQueue() {
        }

        private final int moveTempStateStackToStateStack() {
        }

        private void performTransitions(State state0, Message message0) {
        }

        private final State processMsg(Message message0) {
        }

        private final void quit() {
            if(this.mDbg) {
                this.mSm.log("quit:");
            }
            this.sendMessage(this.obtainMessage(-1, SmHandler.mSmHandlerObj));
        }

        private final void quitNow() {
        }

        private final void setDbg(boolean z) {
        }

        private final void setInitialState(State state0) {
        }

        private final void setupInitialStateStack() {
        }

        private final StateInfo setupTempStateStackWithStatesToEnter(State state0) {
        }

        private final void transitionTo(IState iState0) {
        }
    }

    public static final boolean HANDLED;
    public static final boolean NOT_HANDLED;
    private static final int SM_INIT_CMD;
    private static final int SM_QUIT_CMD;
    private String mName;
    private SmHandler mSmHandler;
    private HandlerThread mSmThread;

    protected StateMachine(String s) {
        this.mSmThread = new HandlerThread(s);
        this.mSmThread.start();
        this.initStateMachine(s, this.mSmThread.getLooper());
    }

    protected StateMachine(String s, Handler handler0) {
    }

    protected StateMachine(String s, Looper looper0) {
    }

    static HandlerThread access$400(StateMachine stateMachine0) {
    }

    static HandlerThread access$402(StateMachine stateMachine0, HandlerThread handlerThread0) {
    }

    static SmHandler access$502(StateMachine stateMachine0, SmHandler stateMachine$SmHandler0) {
    }

    static String access$700(StateMachine stateMachine0) {
    }

    public final void addState(State state0) {
    }

    public final void addState(State state0, State state1) {
    }

    public final Collection copyLogRecs() {
    }

    public final void deferMessage(Message message0) {
    }

    public void dump(FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        printWriter0.println(this.getName() + ":");
        printWriter0.println(" total records=" + this.getLogRecCount());
        for(int v = 0; v < this.getLogRecSize(); ++v) {
            printWriter0.println(" rec[" + v + "]: " + this.getLogRec(v).toString());
            printWriter0.flush();
        }
        printWriter0.println("curState=" + this.getCurrentState().getName());
    }

    public final IState getCurrentState() {
        return this.mSmHandler == null ? null : this.mSmHandler.getCurrentState();
    }

    public final Handler getHandler() {
    }

    public final LogRec getLogRec(int v) {
    }

    public final int getLogRecCount() {
        return this.mSmHandler == null ? 0 : SmHandler.access$1600(this.mSmHandler).count();
    }

    public final int getLogRecMaxSize() {
    }

    public final int getLogRecSize() {
    }

    protected String getLogRecString(Message message0) {
    }

    public final String getName() {
        return this.mName;
    }

    protected String getWhatToString(int v) {
    }

    protected void haltedProcessMessage(Message message0) {
    }

    protected final boolean hasDeferredMessages(int v) {
    }

    protected final boolean hasMessages(int v) {
    }

    private void initStateMachine(String s, Looper looper0) {
    }

    public boolean isDbg() {
        return this.mSmHandler == null ? false : SmHandler.access$2300(this.mSmHandler);
    }

    protected final boolean isQuit(Message message0) {
    }

    protected void log(String s) {
    }

    protected void logd(String s) {
    }

    protected void loge(String s) {
    }

    protected void loge(String s, Throwable throwable0) {
    }

    protected void logi(String s) {
    }

    protected void logv(String s) {
        Log.v(this.mName, s);
    }

    protected void logw(String s) {
    }

    public final Message obtainMessage() {
    }

    public final Message obtainMessage(int v) {
    }

    public final Message obtainMessage(int v, int v1) {
    }

    public final Message obtainMessage(int v, int v1, int v2) {
    }

    public final Message obtainMessage(int v, int v1, int v2, Object object0) {
    }

    public final Message obtainMessage(int v, Object object0) {
    }

    protected void onHalting() {
    }

    protected void onPostHandleMessage(Message message0) {
    }

    protected void onPreHandleMessage(Message message0) {
    }

    protected void onQuitting() {
    }

    public final void quit() {
    }

    public final void quitNow() {
    }

    protected boolean recordLogRec(Message message0) {
    }

    protected final void removeDeferredMessages(int v) {
    }

    public final void removeMessages(int v) {
    }

    public void sendMessage(int v) {
    }

    public void sendMessage(int v, int v1) {
    }

    public void sendMessage(int v, int v1, int v2) {
        SmHandler stateMachine$SmHandler0 = this.mSmHandler;
        if(stateMachine$SmHandler0 == null) {
            return;
        }
        stateMachine$SmHandler0.sendMessage(this.obtainMessage(v, v1, v2));
    }

    public void sendMessage(int v, int v1, int v2, Object object0) {
    }

    public void sendMessage(int v, Object object0) {
        SmHandler stateMachine$SmHandler0 = this.mSmHandler;
        if(stateMachine$SmHandler0 == null) {
            return;
        }
        stateMachine$SmHandler0.sendMessage(this.obtainMessage(v, object0));
    }

    public void sendMessage(Message message0) {
    }

    protected final void sendMessageAtFrontOfQueue(int v) {
        SmHandler stateMachine$SmHandler0 = this.mSmHandler;
        if(stateMachine$SmHandler0 == null) {
            return;
        }
        stateMachine$SmHandler0.sendMessageAtFrontOfQueue(this.obtainMessage(v));
    }

    protected final void sendMessageAtFrontOfQueue(int v, int v1) {
    }

    protected final void sendMessageAtFrontOfQueue(int v, int v1, int v2) {
        SmHandler stateMachine$SmHandler0 = this.mSmHandler;
        if(stateMachine$SmHandler0 == null) {
            return;
        }
        stateMachine$SmHandler0.sendMessageAtFrontOfQueue(this.obtainMessage(v, v1, v2));
    }

    protected final void sendMessageAtFrontOfQueue(int v, int v1, int v2, Object object0) {
        SmHandler stateMachine$SmHandler0 = this.mSmHandler;
        if(stateMachine$SmHandler0 == null) {
            return;
        }
        stateMachine$SmHandler0.sendMessageAtFrontOfQueue(this.obtainMessage(v, v1, v2, object0));
    }

    protected final void sendMessageAtFrontOfQueue(int v, Object object0) {
    }

    protected final void sendMessageAtFrontOfQueue(Message message0) {
        SmHandler stateMachine$SmHandler0 = this.mSmHandler;
        if(stateMachine$SmHandler0 == null) {
            return;
        }
        stateMachine$SmHandler0.sendMessageAtFrontOfQueue(message0);
    }

    public void sendMessageDelayed(int v, int v1, int v2, long v3) {
    }

    public void sendMessageDelayed(int v, int v1, int v2, Object object0, long v3) {
    }

    public void sendMessageDelayed(int v, int v1, long v2) {
    }

    public void sendMessageDelayed(int v, long v1) {
    }

    public void sendMessageDelayed(int v, Object object0, long v1) {
    }

    public void sendMessageDelayed(Message message0, long v) {
    }

    public void setDbg(boolean z) {
    }

    public final void setInitialState(State state0) {
    }

    public final void setLogOnlyTransitions(boolean z) {
    }

    public final void setLogRecSize(int v) {
    }

    public void start() {
    }

    @Override
    public String toString() {
        String s = "(null)";
        String s1 = this.mName.toString();
        try {
            s = this.mSmHandler.getCurrentState().getName().toString();
        }
        catch(NullPointerException unused_ex) {
        }
        return "name=" + s1 + " state=" + s;
    }

    public final void transitionTo(IState iState0) {
    }

    public final void transitionToHaltingState() {
    }

    protected void unhandledMessage(Message message0) {
        if(SmHandler.access$1500(this.mSmHandler)) {
            this.loge(" - unhandledMessage: msg.what=" + message0.what);
        }
    }

    class dji.tools.sm.StateMachine.1 {
    }

}

