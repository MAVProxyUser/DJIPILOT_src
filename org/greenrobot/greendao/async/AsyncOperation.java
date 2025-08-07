package org.greenrobot.greendao.async;

import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.database.Database;

public class AsyncOperation {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OperationType extends Enum {
        private static final OperationType[] $VALUES;
        public static final enum OperationType Count;
        public static final enum OperationType Delete;
        public static final enum OperationType DeleteAll;
        public static final enum OperationType DeleteByKey;
        public static final enum OperationType DeleteInTxArray;
        public static final enum OperationType DeleteInTxIterable;
        public static final enum OperationType Insert;
        public static final enum OperationType InsertInTxArray;
        public static final enum OperationType InsertInTxIterable;
        public static final enum OperationType InsertOrReplace;
        public static final enum OperationType InsertOrReplaceInTxArray;
        public static final enum OperationType InsertOrReplaceInTxIterable;
        public static final enum OperationType Load;
        public static final enum OperationType LoadAll;
        public static final enum OperationType QueryList;
        public static final enum OperationType QueryUnique;
        public static final enum OperationType Refresh;
        public static final enum OperationType TransactionCallable;
        public static final enum OperationType TransactionRunnable;
        public static final enum OperationType Update;
        public static final enum OperationType UpdateInTxArray;
        public static final enum OperationType UpdateInTxIterable;

        static {
        }

        private OperationType(String s, int v) {
        }

        public static OperationType valueOf(String s) {
        }

        public static OperationType[] values() {
        }
    }

    public static final int FLAG_MERGE_TX;
    public static final int FLAG_STOP_QUEUE_ON_EXCEPTION;
    public static final int FLAG_TRACK_CREATOR_STACKTRACE;
    private volatile boolean completed;
    final Exception creatorStacktrace;
    final AbstractDao dao;
    private final Database database;
    final int flags;
    volatile int mergedOperationsCount;
    final Object parameter;
    volatile Object result;
    int sequenceNumber;
    volatile Throwable throwable;
    volatile long timeCompleted;
    volatile long timeStarted;
    final OperationType type;

    AsyncOperation(OperationType asyncOperation$OperationType0, AbstractDao abstractDao0, Database database0, Object object0, int v) {
    }

    public Exception getCreatorStacktrace() {
        return this.creatorStacktrace;
    }

    Database getDatabase() {
    }

    public long getDuration() {
    }

    public int getMergedOperationsCount() {
    }

    public Object getParameter() {
    }

    public Object getResult() {
    }

    public int getSequenceNumber() {
        return this.sequenceNumber;
    }

    public Throwable getThrowable() {
    }

    public long getTimeCompleted() {
    }

    public long getTimeStarted() {
    }

    public OperationType getType() {
    }

    public boolean isCompleted() {
    }

    public boolean isCompletedSucessfully() {
    }

    public boolean isFailed() {
        return this.throwable != null;
    }

    public boolean isMergeTx() {
    }

    boolean isMergeableWith(AsyncOperation asyncOperation0) {
    }

    void reset() {
    }

    void setCompleted() {
        synchronized(this) {
            this.completed = true;
            this.notifyAll();
        }
    }

    public void setThrowable(Throwable throwable0) {
        this.throwable = throwable0;
    }

    public Object waitForCompletion() {
    }

    public boolean waitForCompletion(int v) {
    }
}

