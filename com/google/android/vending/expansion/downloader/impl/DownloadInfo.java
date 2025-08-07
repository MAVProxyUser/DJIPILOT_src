package com.google.android.vending.expansion.downloader.impl;

public class DownloadInfo {
    public int mControl;
    public long mCurrentBytes;
    public String mETag;
    public final String mFileName;
    public int mFuzz;
    public final int mIndex;
    boolean mInitialized;
    public long mLastMod;
    public int mNumFailed;
    public int mRedirectCount;
    public int mRetryAfter;
    public int mStatus;
    public long mTotalBytes;
    public String mUri;

    public DownloadInfo(int v, String s, String s1) {
    }

    public void logVerboseInfo() {
    }

    public void resetDownload() {
    }

    public long restartTime(long v) {
    }
}

