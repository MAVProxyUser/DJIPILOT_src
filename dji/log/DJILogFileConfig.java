package dji.log;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class DJILogFileConfig {
    public static class Builder {
        private static final int CORE_POOL_SIZE;
        private static final int CPU_COUNT;
        private static final int MAXIMUM_POOL_SIZE;
        DJILogFileConfig config;

        static {
        }

        public Builder(Context context0) {

            class dji.log.DJILogFileConfig.Builder.1 implements ThreadFactory {
                private final AtomicInteger mCount;

                dji.log.DJILogFileConfig.Builder.1(Builder dJILogFileConfig$Builder0) {
                }

                @Override
                public Thread newThread(Runnable runnable0) {
                }
            }

        }

        public DJILogFileConfig build() {
        }

        public Builder setEncryption(IEncryption iEncryption0) {
        }

        public Builder setExecutorService(ExecutorService executorService0) {
        }

        public Builder setFileFormat(IFileFormat iFileFormat0) {
        }

        public Builder setFilePrefix(String s) {
        }

        public Builder setFileType(String s) {
            this.config.LOG_FILE_TYPE = s;
            return this;
        }

        public Builder setLineFeed(String s) {
        }

        public Builder setLogTimeFormat(String s) {
        }

        public Builder setOpen(boolean z) {
        }

        public Builder setPathRoot(String s) {
            this.config.LOG_PATH_ROOT = s;
            return this;
        }

        public Builder setSpaceMarginal(long v) {
        }

        public Builder setVersionCode(int v) {
        }

        public Builder setVersionName(String s) {
        }
    }

    public String LINE_FEED;
    public String LOG_FILE_PREFIX;
    public String LOG_FILE_TYPE;
    public String LOG_PATH_ROOT;
    public String LOG_TIME_FORMAT;
    public long SPACE_MARGINAL;
    public IEncryption encryption;
    public IFileFormat fileFormat;
    public boolean open;
    public ExecutorService service;
    public int versionCode;
    public String versionName;

}

