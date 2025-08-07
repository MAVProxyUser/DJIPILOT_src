package dji.midware.transfer;

import dji.log.DJILog;

public class FileTransferLog {
    private static final String TAG;
    private static final boolean jkU;

    public static void d(String s) {
    }

    public static void e(String s) {
        DJILog.logWriteD("MultiFileTransfer", s, "MultiFileTransfer");
    }
}

