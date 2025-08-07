package com.facebook.stetho.inspector.network;

import com.facebook.stetho.common.ExceptionUtil;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class GunzippingOutputStream extends FilterOutputStream {
    static class GunzippingCallable implements Callable {
        private final InputStream mIn;
        private final OutputStream mOut;

        public GunzippingCallable(InputStream inputStream0, OutputStream outputStream0) {
        }

        @Override
        public Object call() throws Exception {
            return this.call();
        }

        public Void call() throws IOException {
        }
    }

    private final Future mCopyFuture;
    private static final ExecutorService sExecutor;

    static {
        GunzippingOutputStream.sExecutor = Executors.newCachedThreadPool();
    }

    private GunzippingOutputStream(OutputStream outputStream0, Future future0) throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    public static GunzippingOutputStream create(OutputStream outputStream0) throws IOException {
    }

    private static Object getAndRethrow(Future future0) throws IOException {
        try {
            return future0.get();
        }
        catch(InterruptedException unused_ex) {
            return future0.get();
        }
        catch(ExecutionException executionException0) {
        }
        Throwable throwable0 = executionException0.getCause();
        ExceptionUtil.propagateIfInstanceOf(throwable0, IOException.class);
        ExceptionUtil.propagate(throwable0);
        return future0.get();
    }
}

