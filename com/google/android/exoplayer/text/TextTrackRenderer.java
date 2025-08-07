package com.google.android.exoplayer.text;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer.ExoPlaybackException;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.MediaFormatHolder;
import com.google.android.exoplayer.SampleSource;
import com.google.android.exoplayer.SampleSourceTrackRenderer;
import com.google.android.exoplayer.text.subrip.SubripParser;
import com.google.android.exoplayer.text.ttml.TtmlParser;
import com.google.android.exoplayer.text.tx3g.Tx3gParser;
import com.google.android.exoplayer.text.webvtt.Mp4WebvttParser;
import com.google.android.exoplayer.text.webvtt.WebvttParser;
import java.util.ArrayList;
import java.util.List;

public final class TextTrackRenderer extends SampleSourceTrackRenderer implements Handler.Callback {
    private static final List DEFAULT_PARSER_CLASSES;
    private static final int MSG_UPDATE_OVERLAY;
    private final MediaFormatHolder formatHolder;
    private boolean inputStreamEnded;
    private PlayableSubtitle nextSubtitle;
    private int nextSubtitleEventIndex;
    private SubtitleParserHelper parserHelper;
    private int parserIndex;
    private HandlerThread parserThread;
    private PlayableSubtitle subtitle;
    private final SubtitleParser[] subtitleParsers;
    private final TextRenderer textRenderer;
    private final Handler textRendererHandler;

    static {
        TextTrackRenderer.DEFAULT_PARSER_CLASSES = new ArrayList();
        try {
            Class class0 = WebvttParser.class.asSubclass(SubtitleParser.class);
            TextTrackRenderer.DEFAULT_PARSER_CLASSES.add(class0);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class1 = TtmlParser.class.asSubclass(SubtitleParser.class);
            TextTrackRenderer.DEFAULT_PARSER_CLASSES.add(class1);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class2 = Mp4WebvttParser.class.asSubclass(SubtitleParser.class);
            TextTrackRenderer.DEFAULT_PARSER_CLASSES.add(class2);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class3 = SubripParser.class.asSubclass(SubtitleParser.class);
            TextTrackRenderer.DEFAULT_PARSER_CLASSES.add(class3);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class4 = Tx3gParser.class.asSubclass(SubtitleParser.class);
            TextTrackRenderer.DEFAULT_PARSER_CLASSES.add(class4);
        }
        catch(ClassNotFoundException unused_ex) {
        }
    }

    public TextTrackRenderer(SampleSource sampleSource0, TextRenderer textRenderer0, Looper looper0, SubtitleParser[] arr_subtitleParser) {
    }

    public TextTrackRenderer(SampleSource[] arr_sampleSource, TextRenderer textRenderer0, Looper looper0, SubtitleParser[] arr_subtitleParser) {
    }

    private void clearTextRenderer() {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public void doSomeWork(long v, long v1, boolean z) throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public long getBufferedPositionUs() {
    }

    private long getNextEventTime() {
    }

    private int getParserIndex(MediaFormat mediaFormat0) {
        for(int v = 0; true; ++v) {
            SubtitleParser[] arr_subtitleParser = this.subtitleParsers;
            if(v >= arr_subtitleParser.length) {
                return -1;
            }
            if(arr_subtitleParser[v].canParse(mediaFormat0.mimeType)) {
                return v;
            }
        }
        return -1;
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public boolean handlesTrack(MediaFormat mediaFormat0) {
    }

    private void invokeRendererInternalCues(List list0) {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    public boolean isEnded() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    public boolean isReady() {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public void onDisabled() throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public void onDiscontinuity(long v) {
        this.inputStreamEnded = false;
        this.subtitle = null;
        this.nextSubtitle = null;
        this.clearTextRenderer();
        SubtitleParserHelper subtitleParserHelper0 = this.parserHelper;
        if(subtitleParserHelper0 != null) {
            subtitleParserHelper0.flush();
        }
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public void onEnabled(int v, long v1, boolean z) throws ExoPlaybackException {
    }

    private void updateTextRenderer(List list0) {
    }
}

