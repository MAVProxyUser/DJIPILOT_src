package com.amazonaws.event;

public class ProgressEvent {
    public static final int CANCELED_EVENT_CODE;
    public static final int COMPLETED_EVENT_CODE;
    public static final int FAILED_EVENT_CODE;
    public static final int PART_COMPLETED_EVENT_CODE;
    public static final int PART_FAILED_EVENT_CODE;
    public static final int PART_STARTED_EVENT_CODE;
    public static final int PREPARING_EVENT_CODE;
    public static final int RESET_EVENT_CODE;
    public static final int STARTED_EVENT_CODE;
    protected long bytesTransferred;
    protected int eventCode;

    public ProgressEvent(int v, long v1) {
    }

    public ProgressEvent(long v) {
        this.bytesTransferred = v;
    }

    public long getBytesTransferred() {
        return this.bytesTransferred;
    }

    public int getEventCode() {
    }

    public void setBytesTransferred(long v) {
    }

    public void setEventCode(int v) {
    }
}

