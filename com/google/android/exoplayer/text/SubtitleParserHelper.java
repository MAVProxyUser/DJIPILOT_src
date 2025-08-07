package com.google.android.exoplayer.text;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.SampleHolder;
import java.io.IOException;

final class SubtitleParserHelper implements Handler.Callback {
    private static final int MSG_FORMAT;
    private static final int MSG_SAMPLE;
    private IOException error;
    private final Handler handler;
    private final SubtitleParser parser;
    private boolean parsing;
    private PlayableSubtitle result;
    private RuntimeException runtimeError;
    private SampleHolder sampleHolder;
    private long subtitleOffsetUs;
    private boolean subtitlesAreRelative;

    public SubtitleParserHelper(Looper looper0, SubtitleParser subtitleParser0) {
    }

    public void flush() {
    }

    public PlayableSubtitle getAndClearResult() throws IOException {
    }

    public SampleHolder getSampleHolder() {
    }

    private void handleFormat(MediaFormat mediaFormat0) {
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
    }

    private void handleSample(long v, SampleHolder sampleHolder0) {
    }

    public boolean isParsing() {
    }

    public void setFormat(MediaFormat mediaFormat0) {
        this.handler.obtainMessage(0, mediaFormat0).sendToTarget();
    }

    public void startParseOperation() {
    }
}

