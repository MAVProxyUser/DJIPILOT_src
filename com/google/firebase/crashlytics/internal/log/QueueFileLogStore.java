package com.google.firebase.crashlytics.internal.log;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

class QueueFileLogStore implements FileLogStore {
    class LogBytes {
        public final byte[] bytes;
        public final int offset;

        LogBytes(QueueFileLogStore queueFileLogStore0, byte[] arr_b, int v) {
        }
    }

    private static final Charset UTF_8;
    private QueueFile logFile;
    private final int maxLogSize;
    private final File workingFile;

    static {
    }

    QueueFileLogStore(File file0, int v) {
    }

    @Override  // com.google.firebase.crashlytics.internal.log.FileLogStore
    public void closeLogFile() {
        CommonUtils.closeOrLog(this.logFile, "There was a problem closing the Crashlytics log file.");
        this.logFile = null;
    }

    @Override  // com.google.firebase.crashlytics.internal.log.FileLogStore
    public void deleteLogFile() {
    }

    private void doWriteToLog(long v, String s) {
    }

    @Override  // com.google.firebase.crashlytics.internal.log.FileLogStore
    public byte[] getLogAsBytes() {
        LogBytes queueFileLogStore$LogBytes0 = this.getLogBytes();
        if(queueFileLogStore$LogBytes0 == null) {
            return null;
        }
        byte[] arr_b = new byte[queueFileLogStore$LogBytes0.offset];
        System.arraycopy(queueFileLogStore$LogBytes0.bytes, 0, arr_b, 0, queueFileLogStore$LogBytes0.offset);
        return arr_b;
    }

    @Override  // com.google.firebase.crashlytics.internal.log.FileLogStore
    public String getLogAsString() {
        byte[] arr_b = this.getLogAsBytes();
        return arr_b == null ? null : new String(arr_b, QueueFileLogStore.UTF_8);
    }

    private LogBytes getLogBytes() {
        if(!this.workingFile.exists()) {
            return null;
        }
        this.openLogFile();
        QueueFile queueFile0 = this.logFile;
        if(queueFile0 == null) {
            return null;
        }
        int[] arr_v = {0};
        byte[] arr_b = new byte[queueFile0.usedBytes()];
        try {
            this.logFile.forEach(new ElementReader(arr_b, arr_v) {
                final byte[] val$logBytes;
                final int[] val$offsetHolder;

                @Override  // com.google.firebase.crashlytics.internal.log.QueueFile$ElementReader
                public void read(InputStream inputStream0, int v) throws IOException {
                }
            });
            return new LogBytes(this, arr_b, arr_v[0]);
        }
        catch(IOException iOException0) {
            Logger.getLogger().e("A problem occurred while reading the Crashlytics log file.", iOException0);
            return new LogBytes(this, arr_b, arr_v[0]);
        }
    }

    private void openLogFile() {
        if(this.logFile == null) {
            try {
                this.logFile = new QueueFile(this.workingFile);
            }
            catch(IOException iOException0) {
                Logger.getLogger().e("Could not open log file: " + this.workingFile, iOException0);
            }
            return;
        }
    }

    @Override  // com.google.firebase.crashlytics.internal.log.FileLogStore
    public void writeToLog(long v, String s) {
    }
}

