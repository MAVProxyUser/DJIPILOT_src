package com.amazonaws.services.s3.model;

import com.amazonaws.logging.Log;
import java.io.File;
import java.io.InputStream;

public interface S3DataSource {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Utils extends Enum {
        private static final Utils[] $VALUES;

        static {
        }

        private Utils(String s, int v) {
        }

        public static void cleanupDataSource(S3DataSource s3DataSource0, File file0, InputStream inputStream0, InputStream inputStream1, Log log0) {
        }

        public static Utils valueOf(String s) {
        }

        public static Utils[] values() {
        }
    }

    File getFile();

    InputStream getInputStream();

    void setFile(File arg1);

    void setInputStream(InputStream arg1);
}

