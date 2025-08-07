package com.dji.mapkit.mapbox.offlinemap.common;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DownloadTaskState extends Enum {
    public static final enum DownloadTaskState CANCEL;
    public static final enum DownloadTaskState COMPLETE;
    public static final enum DownloadTaskState FINISH_DELETE;
    public static final enum DownloadTaskState PAUSE;
    public static final enum DownloadTaskState RESUME;
    public static final enum DownloadTaskState START;
    public static final enum DownloadTaskState START_DELETE;
    private static final DownloadTaskState[] heb;

    static {
    }

    private DownloadTaskState(String s, int v) {
    }

    public static DownloadTaskState valueOf(String s) {
    }

    public static DownloadTaskState[] values() {
        return (DownloadTaskState[])DownloadTaskState.heb.clone();
    }
}

