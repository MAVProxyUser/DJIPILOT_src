package com.google.android.exoplayer.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer.util.Assertions;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

public final class Loader {
    public interface Callback {
        void onLoadCanceled(Loadable arg1);

        void onLoadCompleted(Loadable arg1);

        void onLoadError(Loadable arg1, IOException arg2);
    }

    final class LoadTask extends Handler implements Runnable {
        private static final String TAG;
        private final Callback callback;
        private volatile Thread executorThread;
        private final Loadable loadable;

        public LoadTask(Loader loader0, Looper looper0, Loadable loader$Loadable0, Callback loader$Callback0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            if(message0.what != 2) {
                this.onFinished();
                if(this.loadable.isLoadCanceled()) {
                    this.callback.onLoadCanceled(this.loadable);
                    return;
                }
                switch(message0.what) {
                    case 0: {
                        this.callback.onLoadCompleted(this.loadable);
                        return;
                    }
                    case 1: {
                        break;
                    }
                    default: {
                        return;
                    }
                }
                this.callback.onLoadError(this.loadable, ((IOException)message0.obj));
                return;
            }
            throw (Error)message0.obj;
        }

        private void onFinished() {
        }

        public void quit() {
        }

        @Override
        public void run() {
        }
    }

    public interface Loadable {
        void cancelLoad();

        boolean isLoadCanceled();

        void load() throws IOException, InterruptedException;
    }

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Exception exception0) {
            super("Unexpected " + exception0.getClass().getSimpleName() + ": " + exception0.getMessage(), exception0);
        }
    }

    private static final int MSG_END_OF_SOURCE;
    private static final int MSG_FATAL_ERROR;
    private static final int MSG_IO_EXCEPTION;
    private LoadTask currentTask;
    private final ExecutorService downloadExecutorService;
    private boolean loading;

    public Loader(String s) {
    }

    static boolean access$002(Loader loader0, boolean z) {
    }

    static LoadTask access$102(Loader loader0, LoadTask loader$LoadTask0) {
    }

    public void cancelLoading() {
    }

    public boolean isLoading() {
    }

    public void release() {
        if(this.loading) {
            this.cancelLoading();
        }
        this.downloadExecutorService.shutdown();
    }

    public void startLoading(Looper looper0, Loadable loader$Loadable0, Callback loader$Callback0) {
        Assertions.checkState(((boolean)(this.loading ^ 1)));
        this.loading = true;
        this.currentTask = new LoadTask(this, looper0, loader$Loadable0, loader$Callback0);
        this.downloadExecutorService.submit(this.currentTask);
    }

    public void startLoading(Loadable loader$Loadable0, Callback loader$Callback0) {
    }
}

