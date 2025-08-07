package com.google.android.exoplayer.upstream;

import android.os.Handler;
import com.google.android.exoplayer.util.Clock;
import com.google.android.exoplayer.util.SlidingPercentile;
import com.google.android.exoplayer.util.SystemClock;

public final class DefaultBandwidthMeter implements BandwidthMeter {
    public static final int DEFAULT_MAX_WEIGHT;
    private long bitrateEstimate;
    private long bytesAccumulator;
    private final Clock clock;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private final SlidingPercentile slidingPercentile;
    private long startTimeMs;
    private int streamCount;

    public DefaultBandwidthMeter() {
        this(null, null);
    }

    public DefaultBandwidthMeter(Handler handler0, EventListener bandwidthMeter$EventListener0) {
        this(handler0, bandwidthMeter$EventListener0, new SystemClock());
    }

    public DefaultBandwidthMeter(Handler handler0, EventListener bandwidthMeter$EventListener0, int v) {
        this(handler0, bandwidthMeter$EventListener0, new SystemClock(), v);
    }

    public DefaultBandwidthMeter(Handler handler0, EventListener bandwidthMeter$EventListener0, Clock clock0) {
    }

    public DefaultBandwidthMeter(Handler handler0, EventListener bandwidthMeter$EventListener0, Clock clock0, int v) {
    }

    static EventListener access$000(DefaultBandwidthMeter defaultBandwidthMeter0) {
    }

    @Override  // com.google.android.exoplayer.upstream.BandwidthMeter
    public long getBitrateEstimate() {
    }

    private void notifyBandwidthSample(int v, long v1, long v2) {

        class com.google.android.exoplayer.upstream.DefaultBandwidthMeter.1 implements Runnable {
            final long val$bitrate;
            final long val$bytes;
            final int val$elapsedMs;

            com.google.android.exoplayer.upstream.DefaultBandwidthMeter.1(DefaultBandwidthMeter defaultBandwidthMeter0, int v, long v1, long v2) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.google.android.exoplayer.upstream.TransferListener
    public void onBytesTransferred(int v) {
    }

    @Override  // com.google.android.exoplayer.upstream.TransferListener
    public void onTransferEnd() {
    }

    @Override  // com.google.android.exoplayer.upstream.TransferListener
    public void onTransferStart() {
    }
}

