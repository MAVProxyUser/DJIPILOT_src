package com.google.android.exoplayer.upstream;

public interface BandwidthMeter extends TransferListener {
    public interface EventListener {
        void onBandwidthSample(int arg1, long arg2, long arg3);
    }

    public static final long NO_ESTIMATE;

    long getBitrateEstimate();
}

