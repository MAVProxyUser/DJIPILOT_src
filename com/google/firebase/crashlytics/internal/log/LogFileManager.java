package com.google.firebase.crashlytics.internal.log;

import android.content.Context;
import java.io.File;
import java.util.Set;

public class LogFileManager {
    public interface DirectoryProvider {
        File getLogFileDir();
    }

    static final class NoopLogStore implements FileLogStore {
        private NoopLogStore() {
        }

        NoopLogStore(com.google.firebase.crashlytics.internal.log.LogFileManager.1 logFileManager$10) {
        }

        @Override  // com.google.firebase.crashlytics.internal.log.FileLogStore
        public void closeLogFile() {
        }

        @Override  // com.google.firebase.crashlytics.internal.log.FileLogStore
        public void deleteLogFile() {
        }

        @Override  // com.google.firebase.crashlytics.internal.log.FileLogStore
        public byte[] getLogAsBytes() {
        }

        @Override  // com.google.firebase.crashlytics.internal.log.FileLogStore
        public String getLogAsString() {
        }

        @Override  // com.google.firebase.crashlytics.internal.log.FileLogStore
        public void writeToLog(long v, String s) {
        }
    }

    private static final String COLLECT_CUSTOM_LOGS;
    private static final String LOGFILE_EXT;
    private static final String LOGFILE_PREFIX;
    static final int MAX_LOG_SIZE;
    private static final NoopLogStore NOOP_LOG_STORE;
    private final Context context;
    private FileLogStore currentLog;
    private final DirectoryProvider directoryProvider;

    static {
    }

    public LogFileManager(Context context0, DirectoryProvider logFileManager$DirectoryProvider0) {
    }

    public LogFileManager(Context context0, DirectoryProvider logFileManager$DirectoryProvider0, String s) {
    }

    public void clearLog() {
    }

    public void discardOldLogFiles(Set set0) {
    }

    public byte[] getBytesForLog() {
        return this.currentLog.getLogAsBytes();
    }

    public String getLogString() {
    }

    private String getSessionIdForFile(File file0) {
    }

    private File getWorkingFileForSession(String s) {
        return new File(this.directoryProvider.getLogFileDir(), "crashlytics-userlog-" + s + ".temp");
    }

    public final void setCurrentSession(String s) {
    }

    void setLogFile(File file0, int v) {
    }

    public void writeToLog(long v, String s) {
    }

    class com.google.firebase.crashlytics.internal.log.LogFileManager.1 {
    }

}

