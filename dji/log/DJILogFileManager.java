package dji.log;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;

class DJILogFileManager {
    class TransactionJob implements Runnable {
        final List logCaches;

        public TransactionJob(List list0) {
            this.logCaches = list0;
        }

        @Override
        public void run() {
            HashMap hashMap0 = new HashMap();
            for(Object object0: this.logCaches) {
                DJILogEntry dJILogEntry0 = (DJILogEntry)object0;
                if(TextUtils.isEmpty(dJILogEntry0.path)) {
                    continue;
                }
                if(hashMap0.containsKey(dJILogEntry0.path)) {
                    DJILogEntry dJILogEntry1 = (DJILogEntry)hashMap0.get(dJILogEntry0.path);
                    dJILogEntry1.msg = dJILogEntry1.msg + DJILogFileManager.access$000(DJILogFileManager.this, dJILogEntry0.time, dJILogEntry0.level, dJILogEntry0.tag, dJILogEntry0.msg);
                    continue;
                }
                DJILogEntry dJILogEntry2 = new DJILogEntry();
                dJILogEntry2.path = dJILogEntry0.path;
                dJILogEntry2.msg = DJILogFileManager.access$000(DJILogFileManager.this, dJILogEntry0.time, dJILogEntry0.level, dJILogEntry0.tag, dJILogEntry0.msg);
                hashMap0.put(dJILogEntry0.path, dJILogEntry2);
            }
            for(Object object1: hashMap0.values()) {
                DJILogFileManager.access$100(DJILogFileManager.this, ((DJILogEntry)object1).path, ((DJILogEntry)object1).msg);
            }
            this.logCaches.clear();
        }
    }

    private static final String TAG;
    private DJILogFileConfig config;
    private ExecutorService pool;

    static String access$000(DJILogFileManager dJILogFileManager0, long v, int v1, String s, String s1) {
    }

    static void access$100(DJILogFileManager dJILogFileManager0, String s, String s1) {
    }

    private String encrypt(String s) {
    }

    private void executeJob(Runnable runnable0) {
        ExecutorService executorService0 = this.pool;
        if(executorService0 != null) {
            executorService0.execute(runnable0);
        }
    }

    private void executeTransactionJob(List list0) {
    }

    String generateFileName() {
    }

    private String generateLogMsg(long v, int v1, String s, String s1) {
    }

    protected String getCachePath() {
    }

    protected String getCachePath(String s) {
    }

    String getExtraPath(String s) {
    }

    private String getHeader(String s) {
    }

    protected String getRootDirectory() {
    }

    public void init(Context context0, DJILogFileConfig dJILogFileConfig0) {
        if(dJILogFileConfig0 == null) {
            dJILogFileConfig0 = new Builder(context0).build();
        }
        this.config = dJILogFileConfig0;
        this.pool = dJILogFileConfig0.service;
    }

    protected boolean isOpen() {
    }

    void saveLog(List list0) {
        this.executeTransactionJob(list0);
    }

    private void writeLog2File(String s, String s1) {
    }
}

