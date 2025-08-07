package com.facebook.stetho.inspector.network;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

public abstract class DownloadingAsyncPrettyPrinterFactory implements AsyncPrettyPrinterFactory {
    public class MatchResult {
        private final PrettyPrinterDisplayType mDisplayType;
        private final String mSchemaUri;

        public MatchResult(DownloadingAsyncPrettyPrinterFactory downloadingAsyncPrettyPrinterFactory0, String s, PrettyPrinterDisplayType prettyPrinterDisplayType0) {
        }

        public PrettyPrinterDisplayType getDisplayType() {
            return this.mDisplayType;
        }

        public String getSchemaUri() {
            return this.mSchemaUri;
        }
    }

    static class Request implements Callable {
        private URL url;

        public Request(URL uRL0) {
        }

        @Override
        public Object call() throws Exception {
        }

        public String call() throws IOException {
        }
    }

    static void access$000(PrintWriter printWriter0, InputStream inputStream0, String s) throws IOException {
    }

    private static void doErrorPrint(PrintWriter printWriter0, InputStream inputStream0, String s) throws IOException {
    }

    protected abstract void doPrint(PrintWriter arg1, InputStream arg2, String arg3) throws IOException;

    private static AsyncPrettyPrinter getErrorAsyncPrettyPrinter(String s, String s1) {

        final class com.facebook.stetho.inspector.network.DownloadingAsyncPrettyPrinterFactory.2 implements AsyncPrettyPrinter {
            final String val$headerName;
            final String val$headerValue;

            com.facebook.stetho.inspector.network.DownloadingAsyncPrettyPrinterFactory.2(String s, String s1) {
            }

            @Override  // com.facebook.stetho.inspector.network.AsyncPrettyPrinter
            public PrettyPrinterDisplayType getPrettifiedType() {
            }

            @Override  // com.facebook.stetho.inspector.network.AsyncPrettyPrinter
            public void printTo(PrintWriter printWriter0, InputStream inputStream0) throws IOException {
            }
        }

    }

    @Override  // com.facebook.stetho.inspector.network.AsyncPrettyPrinterFactory
    public AsyncPrettyPrinter getInstance(String s, String s1) {

        class com.facebook.stetho.inspector.network.DownloadingAsyncPrettyPrinterFactory.1 implements AsyncPrettyPrinter {
            final Future val$response;
            final MatchResult val$result;

            com.facebook.stetho.inspector.network.DownloadingAsyncPrettyPrinterFactory.1(DownloadingAsyncPrettyPrinterFactory downloadingAsyncPrettyPrinterFactory0, Future future0, MatchResult downloadingAsyncPrettyPrinterFactory$MatchResult0) {
            }

            @Override  // com.facebook.stetho.inspector.network.AsyncPrettyPrinter
            public PrettyPrinterDisplayType getPrettifiedType() {
            }

            @Override  // com.facebook.stetho.inspector.network.AsyncPrettyPrinter
            public void printTo(PrintWriter printWriter0, InputStream inputStream0) throws IOException {
            }
        }

    }

    protected abstract MatchResult matchAndParseHeader(String arg1, String arg2);

    private static URL parseURL(String s) {
    }
}

