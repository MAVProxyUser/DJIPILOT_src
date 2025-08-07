package dji.thirdparty.ciphersql.database;

import java.util.ArrayList;

public final class SQLiteDebug {
    public static class DbStats {
        public String dbName;
        public long dbSize;
        public int lookaside;
        public long pageSize;

        public DbStats(String s, long v, long v1, int v2) {
        }
    }

    public static class PagerStats {
        public long databaseBytes;
        public ArrayList dbStats;
        public int largestMemAlloc;
        public int memoryUsed;
        public int numPagers;
        public int pageCacheOverflo;
        public long referencedBytes;
        public long totalBytes;

    }

    public static final boolean DEBUG_ACTIVE_CURSOR_FINALIZATION;
    public static final boolean DEBUG_LOCK_TIME_TRACKING;
    public static final boolean DEBUG_LOCK_TIME_TRACKING_STACK_TRACE;
    public static final boolean DEBUG_SQL_CACHE;
    public static final boolean DEBUG_SQL_STATEMENTS;
    public static final boolean DEBUG_SQL_TIME;
    private static int sNumActiveCursorsFinalized;

    static {
    }

    public static PagerStats getDatabaseInfo() {
    }

    public static native long getHeapAllocatedSize() {
    }

    public static native void getHeapDirtyPages(int[] arg0) {
    }

    public static native long getHeapFreeSize() {
    }

    public static native long getHeapSize() {
    }

    public static int getNumActiveCursorsFinalized() {
    }

    public static native void getPagerStats(PagerStats arg0) {
    }

    static void notifyActiveCursorFinalized() {
    }
}

