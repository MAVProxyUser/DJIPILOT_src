package com.google.firebase.installations;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

class CrossProcessLock {
    private static final String TAG;
    private final FileChannel channel;
    private final FileLock lock;

    private CrossProcessLock(FileChannel fileChannel0, FileLock fileLock0) {
        this.channel = fileChannel0;
        this.lock = fileLock0;
    }

    static CrossProcessLock acquire(Context context0, String s) {
    }

    void releaseAndClose() {
        try {
            this.lock.release();
            this.channel.close();
        }
        catch(IOException iOException0) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", iOException0);
        }
    }
}

