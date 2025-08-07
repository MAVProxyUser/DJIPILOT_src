package com.google.android.vending.expansion.downloader.impl;

import android.content.Context;
import com.google.android.vending.expansion.downloader.Helpers;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;

public class DownloadThread {
    static class InnerState {
        public int mBytesNotified;
        public int mBytesSoFar;
        public int mBytesThisSession;
        public boolean mContinuingDownload;
        public String mHeaderContentDisposition;
        public String mHeaderContentLength;
        public String mHeaderContentLocation;
        public String mHeaderETag;
        public long mTimeLastNotification;

        private InnerState() {
            this.mBytesSoFar = 0;
            this.mBytesThisSession = 0;
            this.mContinuingDownload = false;
            this.mBytesNotified = 0;
            this.mTimeLastNotification = 0L;
        }

        InnerState(com.google.android.vending.expansion.downloader.impl.DownloadThread.1 downloadThread$10) {
        }
    }

    static class RetryDownload extends Throwable {
        private static final long serialVersionUID;

        private RetryDownload() {
        }

        RetryDownload(com.google.android.vending.expansion.downloader.impl.DownloadThread.1 downloadThread$10) {
        }
    }

    static class State {
        public boolean mCountRetry;
        public String mFilename;
        public boolean mGotData;
        public String mNewUri;
        public int mRedirectCount;
        public String mRequestUri;
        public int mRetryAfter;
        public FileOutputStream mStream;

        public State(DownloadInfo downloadInfo0, DownloaderService downloaderService0) {
            this.mCountRetry = false;
            this.mRetryAfter = 0;
            this.mRedirectCount = 0;
            this.mGotData = false;
            this.mRedirectCount = downloadInfo0.mRedirectCount;
            this.mRequestUri = downloadInfo0.mUri;
            this.mFilename = downloaderService0.generateTempSaveFileName(downloadInfo0.mFileName);
        }
    }

    static class StopRequest extends Throwable {
        public int mFinalStatus;
        private static final long serialVersionUID;

        public StopRequest(int v, String s) {
            super(s);
            this.mFinalStatus = v;
        }

        public StopRequest(int v, String s, Throwable throwable0) {
        }
    }

    private Context mContext;
    private final DownloadsDB mDB;
    private DownloadInfo mInfo;
    private DownloaderService mService;
    private String mUserAgent;

    public DownloadThread(DownloadInfo downloadInfo0, DownloaderService downloaderService0, DownloadNotification downloadNotification0) {
    }

    private void addRequestHeaders(InnerState downloadThread$InnerState0, HttpGet httpGet0) {
        if(downloadThread$InnerState0.mContinuingDownload) {
            if(downloadThread$InnerState0.mHeaderETag != null) {
                httpGet0.addHeader("If-Match", downloadThread$InnerState0.mHeaderETag);
            }
            httpGet0.addHeader("Range", "bytes=" + downloadThread$InnerState0.mBytesSoFar + "-");
        }
    }

    private boolean cannotResume(InnerState downloadThread$InnerState0) {
    }

    private void checkConnectivity(State downloadThread$State0) throws StopRequest {
    }

    private void checkPausedOrCanceled(State downloadThread$State0) throws StopRequest {
    }

    private void cleanupDestination(State downloadThread$State0, int v) {
    }

    private void closeDestination(State downloadThread$State0) {
    }

    private void executeDownload(State downloadThread$State0, AndroidHttpClient androidHttpClient0, HttpGet httpGet0) throws StopRequest, RetryDownload {
    }

    private void finalizeDestinationFile(State downloadThread$State0) throws StopRequest {
    }

    private int getFinalStatusForHttpError(State downloadThread$State0) {
    }

    public HttpHost getPreferredHttpHost(Context context0, String s) {
    }

    private void handleEndOfStream(State downloadThread$State0, InnerState downloadThread$InnerState0) throws StopRequest {
    }

    private void handleExceptionalStatus(State downloadThread$State0, InnerState downloadThread$InnerState0, HttpResponse httpResponse0) throws StopRequest, RetryDownload {
    }

    private void handleOtherStatus(State downloadThread$State0, InnerState downloadThread$InnerState0, int v) throws StopRequest {
    }

    private void handleRedirect(State downloadThread$State0, HttpResponse httpResponse0, int v) throws StopRequest, RetryDownload {
    }

    private void handleServiceUnavailable(State downloadThread$State0, HttpResponse httpResponse0) throws StopRequest {
        downloadThread$State0.mCountRetry = true;
        Header header0 = httpResponse0.getFirstHeader("Retry-After");
        if(header0 != null) {
            try {
                downloadThread$State0.mRetryAfter = Integer.parseInt(header0.getValue());
                if(downloadThread$State0.mRetryAfter >= 0) {
                    if(downloadThread$State0.mRetryAfter < 30) {
                        downloadThread$State0.mRetryAfter = 30;
                    }
                    else if(downloadThread$State0.mRetryAfter > 86400) {
                        downloadThread$State0.mRetryAfter = 86400;
                    }
                    downloadThread$State0.mRetryAfter += Helpers.sRandom.nextInt(0x1F);
                    downloadThread$State0.mRetryAfter *= 1000;
                }
                else {
                    downloadThread$State0.mRetryAfter = 0;
                }
            }
            catch(NumberFormatException unused_ex) {
            }
        }
        throw new StopRequest(0xC2, "got 503 Service Unavailable, will retry later");
    }

    private static final boolean isLocalHost(String s) {
    }

    private void logNetworkState() {
    }

    private void notifyDownloadCompleted(int v, boolean z, int v1, int v2, boolean z1, String s) {
    }

    private InputStream openResponseEntity(State downloadThread$State0, HttpResponse httpResponse0) throws StopRequest {
    }

    private void processResponseHeaders(State downloadThread$State0, InnerState downloadThread$InnerState0, HttpResponse httpResponse0) throws StopRequest {
    }

    private int readFromResponse(State downloadThread$State0, InnerState downloadThread$InnerState0, byte[] arr_b, InputStream inputStream0) throws StopRequest {
        try {
            return inputStream0.read(arr_b);
        }
        catch(IOException iOException0) {
            this.logNetworkState();
            this.mInfo.mCurrentBytes = (long)downloadThread$InnerState0.mBytesSoFar;
            this.mDB.updateDownload(this.mInfo);
            throw this.cannotResume(downloadThread$InnerState0) ? new StopRequest(489, "while reading response: " + iOException0.toString() + ", can\'t resume interrupted download with no ETag", iOException0) : new StopRequest(this.getFinalStatusForHttpError(downloadThread$State0), "while reading response: " + iOException0.toString(), iOException0);
        }
    }

    private void readResponseHeaders(State downloadThread$State0, InnerState downloadThread$InnerState0, HttpResponse httpResponse0) throws StopRequest {
    }

    private void reportProgress(State downloadThread$State0, InnerState downloadThread$InnerState0) {
    }

    public void run() {
    }

    private HttpResponse sendRequest(State downloadThread$State0, AndroidHttpClient androidHttpClient0, HttpGet httpGet0) throws StopRequest {
        try {
            return androidHttpClient0.execute(((HttpUriRequest)httpGet0));
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            throw new StopRequest(0x1EF, "while trying to execute request: " + illegalArgumentException0.toString(), illegalArgumentException0);
        }
        catch(IOException iOException0) {
            this.logNetworkState();
            throw new StopRequest(this.getFinalStatusForHttpError(downloadThread$State0), "while trying to execute request: " + iOException0.toString(), iOException0);
        }
    }

    private void setupDestinationFile(State downloadThread$State0, InnerState downloadThread$InnerState0) throws StopRequest {
    }

    private void syncDestination(State downloadThread$State0) {
    }

    private void transferData(State downloadThread$State0, InnerState downloadThread$InnerState0, byte[] arr_b, InputStream inputStream0) throws StopRequest {
    }

    private void updateDatabaseFromHeaders(State downloadThread$State0, InnerState downloadThread$InnerState0) {
    }

    private void updateDownloadDatabase(int v, boolean z, int v1, int v2, boolean z1, String s) {
    }

    private String userAgent() {
    }

    private void writeDataToDestination(State downloadThread$State0, byte[] arr_b, int v) throws StopRequest {
        try {
            if(downloadThread$State0.mStream == null) {
                downloadThread$State0.mStream = new FileOutputStream(downloadThread$State0.mFilename, true);
            }
            downloadThread$State0.mStream.write(arr_b, 0, v);
            this.closeDestination(downloadThread$State0);
            return;
        }
        catch(IOException iOException0) {
            if(Helpers.isExternalMediaMounted()) {
                throw Helpers.getAvailableBytes(Helpers.getFilesystemRoot(downloadThread$State0.mFilename)) >= ((long)v) ? new StopRequest(492, "while writing destination file: " + iOException0.toString(), iOException0) : new StopRequest(0x1F2, "insufficient space while writing destination file", iOException0);
            }
            throw new StopRequest(0x1F3, "external media not mounted while writing destination file");
        }
    }

    class com.google.android.vending.expansion.downloader.impl.DownloadThread.1 {
    }

}

