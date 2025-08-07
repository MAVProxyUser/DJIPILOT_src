package com.dji.industry.pilot.domain.model;

public class SDCardState {
    private long availableCaptureCount;
    private int availableRecordingTime;
    private boolean hasError;
    private boolean isFormatted;
    private boolean isFormatting;
    private boolean isFull;
    private boolean isInitializing;
    private boolean isInserted;
    private boolean isInvalidFormat;
    private boolean isReadOnly;
    private boolean isVerified;
    private int remainingSpace;
    private int totalSpace;

    public void QQO(long v) {
        this.availableCaptureCount = v;
    }

    public boolean aqU() {
    }

    public int aqV() {
    }

    public void da(boolean z) {
    }

    public void db(boolean z) {
        this.isInvalidFormat = z;
    }

    public void dc(boolean z) {
        this.isFormatted = z;
    }

    public void dd(boolean z) {
        this.isFormatting = z;
    }

    public void de(boolean z) {
    }

    public void df(boolean z) {
    }

    public void dg(boolean z) {
        this.isInserted = z;
    }

    public long getAvailableCaptureCount() {
    }

    public int getRemainingSpace() {
        return this.remainingSpace;
    }

    public int getTotalSpace() {
    }

    public boolean isFormatted() {
    }

    public boolean isFormatting() {
    }

    public boolean isFull() {
    }

    public boolean isInitializing() {
    }

    public boolean isInserted() {
        return this.isInserted;
    }

    public boolean isInvalidFormat() {
    }

    public boolean isReadOnly() {
    }

    public boolean isVerified() {
    }

    public void mx(int v) {
    }

    public void my(int v) {
    }

    public void mz(int v) {
    }

    public void setHasError(boolean z) {
        this.hasError = z;
    }

    public void setReadOnly(boolean z) {
    }
}

