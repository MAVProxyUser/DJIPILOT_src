package com.google.android.exoplayer.extractor.ts;

import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;

abstract class ElementaryStreamReader {
    protected final TrackOutput output;

    protected ElementaryStreamReader(TrackOutput trackOutput0) {
        this.output = trackOutput0;
    }

    public abstract void consume(ParsableByteArray arg1);

    public abstract void packetFinished();

    public abstract void packetStarted(long arg1, boolean arg2);

    public abstract void seek();
}

