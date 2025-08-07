package com.google.android.exoplayer.dash.mpd;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.upstream.Loader.Callback;
import com.google.android.exoplayer.upstream.Loader.Loadable;
import com.google.android.exoplayer.upstream.Loader;
import com.google.android.exoplayer.upstream.UriDataSource;
import com.google.android.exoplayer.upstream.UriLoadable.Parser;
import com.google.android.exoplayer.upstream.UriLoadable;
import com.google.android.exoplayer.util.Util;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;

public final class UtcTimingElementResolver implements Callback {
    static class Iso8601Parser implements Parser {
        private Iso8601Parser() {
        }

        Iso8601Parser(com.google.android.exoplayer.dash.mpd.UtcTimingElementResolver.1 utcTimingElementResolver$10) {
        }

        public Long parse(String s, InputStream inputStream0) throws ParserException, IOException {
        }

        @Override  // com.google.android.exoplayer.upstream.UriLoadable$Parser
        public Object parse(String s, InputStream inputStream0) throws ParserException, IOException {
        }
    }

    public interface UtcTimingCallback {
        void onTimestampError(UtcTimingElement arg1, IOException arg2);

        void onTimestampResolved(UtcTimingElement arg1, long arg2);
    }

    static class XsDateTimeParser implements Parser {
        private XsDateTimeParser() {
        }

        XsDateTimeParser(com.google.android.exoplayer.dash.mpd.UtcTimingElementResolver.1 utcTimingElementResolver$10) {
        }

        public Long parse(String s, InputStream inputStream0) throws ParserException, IOException {
        }

        @Override  // com.google.android.exoplayer.upstream.UriLoadable$Parser
        public Object parse(String s, InputStream inputStream0) throws ParserException, IOException {
        }
    }

    private final UtcTimingCallback callback;
    private UriLoadable singleUseLoadable;
    private Loader singleUseLoader;
    private final UtcTimingElement timingElement;
    private final long timingElementElapsedRealtime;
    private final UriDataSource uriDataSource;

    private UtcTimingElementResolver(UriDataSource uriDataSource0, UtcTimingElement utcTimingElement0, long v, UtcTimingCallback utcTimingElementResolver$UtcTimingCallback0) {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadCanceled(Loadable loader$Loadable0) {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadCompleted(Loadable loader$Loadable0) {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadError(Loadable loader$Loadable0, IOException iOException0) {
        this.releaseLoader();
        this.callback.onTimestampError(this.timingElement, iOException0);
    }

    private void releaseLoader() {
        this.singleUseLoader.release();
    }

    private void resolve() {
    }

    private void resolveDirect() {
        try {
            long v = Util.parseXsDateTime(this.timingElement.value);
            this.callback.onTimestampResolved(this.timingElement, v - this.timingElementElapsedRealtime);
        }
        catch(ParseException parseException0) {
            ParserException parserException0 = new ParserException(parseException0);
            this.callback.onTimestampError(this.timingElement, parserException0);
        }
    }

    private void resolveHttp(Parser uriLoadable$Parser0) {
    }

    public static void resolveTimingElement(UriDataSource uriDataSource0, UtcTimingElement utcTimingElement0, long v, UtcTimingCallback utcTimingElementResolver$UtcTimingCallback0) {
    }

    class com.google.android.exoplayer.dash.mpd.UtcTimingElementResolver.1 {
    }

}

