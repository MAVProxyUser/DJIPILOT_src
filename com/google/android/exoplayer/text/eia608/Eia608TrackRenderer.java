package com.google.android.exoplayer.text.eia608;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer.ExoPlaybackException;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.MediaFormatHolder;
import com.google.android.exoplayer.SampleHolder;
import com.google.android.exoplayer.SampleSource;
import com.google.android.exoplayer.SampleSourceTrackRenderer;
import com.google.android.exoplayer.text.TextRenderer;
import java.util.TreeSet;

public final class Eia608TrackRenderer extends SampleSourceTrackRenderer implements Handler.Callback {
    private static final int CC_MODE_PAINT_ON;
    private static final int CC_MODE_POP_ON;
    private static final int CC_MODE_ROLL_UP;
    private static final int CC_MODE_UNKNOWN;
    private static final int DEFAULT_CAPTIONS_ROW_COUNT;
    private static final int MAX_SAMPLE_READAHEAD_US;
    private static final int MSG_INVOKE_RENDERER;
    private String caption;
    private int captionMode;
    private int captionRowCount;
    private final StringBuilder captionStringBuilder;
    private final Eia608Parser eia608Parser;
    private final MediaFormatHolder formatHolder;
    private boolean inputStreamEnded;
    private String lastRenderedCaption;
    private final TreeSet pendingCaptionLists;
    private ClosedCaptionCtrl repeatableControl;
    private final SampleHolder sampleHolder;
    private final TextRenderer textRenderer;
    private final Handler textRendererHandler;

    public Eia608TrackRenderer(SampleSource sampleSource0, TextRenderer textRenderer0, Looper looper0) {
    }

    private void clearPendingSample() {
    }

    private void consumeCaptionList(ClosedCaptionList closedCaptionList0) {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public void doSomeWork(long v, long v1, boolean z) throws ExoPlaybackException {
        if(this.isSamplePending()) {
            this.maybeParsePendingSample(v);
        }
        int v2 = this.inputStreamEnded ? -1 : -3;
        while(!this.isSamplePending() && v2 == -3) {
            v2 = this.readSource(v, this.formatHolder, this.sampleHolder);
            if(v2 == -3) {
                this.maybeParsePendingSample(v);
                continue;
            }
            if(v2 != -1) {
                continue;
            }
            this.inputStreamEnded = true;
        }
        while(!this.pendingCaptionLists.isEmpty()) {
            if(((ClosedCaptionList)this.pendingCaptionLists.first()).timeUs > v) {
                return;
            }
            ClosedCaptionList closedCaptionList0 = (ClosedCaptionList)this.pendingCaptionLists.pollFirst();
            this.consumeCaptionList(closedCaptionList0);
            if(closedCaptionList0.decodeOnly) {
                continue;
            }
            this.invokeRenderer(this.caption);
        }
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public long getBufferedPositionUs() {
    }

    private String getDisplayCaption() {
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
    }

    private void handleMiscCode(ClosedCaptionCtrl closedCaptionCtrl0) {
        switch(closedCaptionCtrl0.cc2) {
            case 0x20: {
                this.setCaptionMode(2);
                return;
            }
            case 37: {
                this.captionRowCount = 2;
                this.setCaptionMode(1);
                return;
            }
            case 38: {
                this.captionRowCount = 3;
                this.setCaptionMode(1);
                return;
            }
            case 39: {
                this.captionRowCount = 4;
                this.setCaptionMode(1);
                return;
            }
            case 41: {
                this.setCaptionMode(3);
                return;
            }
            default: {
                if(this.captionMode == 0) {
                    return;
                }
                int v = closedCaptionCtrl0.cc2;
                if(v != 33) {
                    switch(v) {
                        case 44: {
                            this.caption = null;
                            switch(this.captionMode) {
                                case 1: 
                                case 3: {
                                    this.captionStringBuilder.setLength(0);
                                    return;
                                }
                            }
                            return;
                        }
                        case 45: {
                            this.maybeAppendNewline();
                            return;
                        }
                        case 46: {
                            this.captionStringBuilder.setLength(0);
                            return;
                        }
                        case 0x2F: {
                            break;
                        }
                        default: {
                            return;
                        }
                    }
                    this.caption = this.getDisplayCaption();
                    this.captionStringBuilder.setLength(0);
                    return;
                }
                if(this.captionStringBuilder.length() > 0) {
                    this.captionStringBuilder.setLength(this.captionStringBuilder.length() - 1);
                }
                return;
            }
        }
    }

    private void handlePreambleAddressCode() {
    }

    private void handleText(ClosedCaptionText closedCaptionText0) {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public boolean handlesTrack(MediaFormat mediaFormat0) {
        return this.eia608Parser.canParse(mediaFormat0.mimeType);
    }

    private void invokeRenderer(String s) {
    }

    private void invokeRendererInternal(String s) {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    public boolean isEnded() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    public boolean isReady() {
    }

    private boolean isSamplePending() {
    }

    private void maybeAppendNewline() {
    }

    private void maybeParsePendingSample(long v) {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public void onDiscontinuity(long v) {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public void onEnabled(int v, long v1, boolean z) throws ExoPlaybackException {
    }

    private void setCaptionMode(int v) {
    }
}

