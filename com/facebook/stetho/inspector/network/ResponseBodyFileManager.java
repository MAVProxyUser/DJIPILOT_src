package com.facebook.stetho.inspector.network;

import android.content.Context;
import android.util.Base64OutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.Callable;

public class ResponseBodyFileManager {
    class AsyncPrettyPrintingCallable implements Callable {
        private final AsyncPrettyPrinter mAsyncPrettyPrinter;
        private final InputStream mInputStream;

        public AsyncPrettyPrintingCallable(ResponseBodyFileManager responseBodyFileManager0, InputStream inputStream0, AsyncPrettyPrinter asyncPrettyPrinter0) {
        }

        @Override
        public Object call() throws Exception {
        }

        public String call() throws IOException {
        }

        private String prettyPrintContent(InputStream inputStream0, AsyncPrettyPrinter asyncPrettyPrinter0) throws IOException {
        }
    }

    private static final String FILENAME_PREFIX;
    private static final int PRETTY_PRINT_TIMEOUT_SEC;
    private static final String TAG;
    private final Context mContext;
    private final Map mRequestIdMap;

    public ResponseBodyFileManager(Context context0) {
    }

    public void associateAsyncPrettyPrinterWithId(String s, AsyncPrettyPrinter asyncPrettyPrinter0) {
    }

    public void cleanupFiles() {
    }

    private static String getFilename(String s) {
    }

    public OutputStream openResponseBodyFile(String s, boolean z) throws IOException {
        OutputStream outputStream0 = this.mContext.openFileOutput("network-response-body-" + s, 0);
        outputStream0.write(((int)z));
        return z ? new Base64OutputStream(outputStream0, 0) : outputStream0;
    }

    private String prettyPrintContentWithTimeOut(AsyncPrettyPrinter asyncPrettyPrinter0, InputStream inputStream0) throws IOException {
    }

    public ResponseBodyData readFile(String s) throws IOException {
    }
}

