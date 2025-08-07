package com.google.android.exoplayer.util;

import android.widget.TextView;
import com.google.android.exoplayer.CodecCounters;
import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.upstream.BandwidthMeter;

public final class DebugTextViewHelper implements Runnable {
    public interface Provider {
        BandwidthMeter getBandwidthMeter();

        CodecCounters getCodecCounters();

        long getCurrentPosition();

        Format getFormat();
    }

    private static final int REFRESH_INTERVAL_MS;
    private final Provider debuggable;
    private final TextView textView;

    public DebugTextViewHelper(Provider debugTextViewHelper$Provider0, TextView textView0) {
    }

    private String getBandwidthString() {
    }

    private String getQualityString() {
        Format format0 = this.debuggable.getFormat();
        return format0 == null ? "id:? br:? h:?" : "id:" + format0.id + " br:" + format0.bitrate + " h:" + format0.height;
    }

    private String getRenderString() {
    }

    private String getTimeString() {
    }

    private String getVideoCodecCountersString() {
    }

    @Override
    public void run() {
        String s = this.getRenderString();
        this.textView.setText(s);
        this.textView.postDelayed(this, 1000L);
    }

    public void start() {
    }

    public void stop() {
    }
}

