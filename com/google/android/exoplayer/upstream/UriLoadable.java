package com.google.android.exoplayer.upstream;

import android.net.Uri;
import com.google.android.exoplayer.ParserException;
import java.io.IOException;
import java.io.InputStream;

public final class UriLoadable implements Loadable {
    public interface Parser {
        Object parse(String arg1, InputStream arg2) throws ParserException, IOException;
    }

    private final DataSpec dataSpec;
    private volatile boolean isCanceled;
    private final Parser parser;
    private volatile Object result;
    private final UriDataSource uriDataSource;

    public UriLoadable(String s, UriDataSource uriDataSource0, Parser uriLoadable$Parser0) {
        this.uriDataSource = uriDataSource0;
        this.parser = uriLoadable$Parser0;
        this.dataSpec = new DataSpec(Uri.parse(s), 1);
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public final void cancelLoad() {
    }

    public final Object getResult() {
        return this.result;
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public final boolean isLoadCanceled() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public final void load() throws IOException, InterruptedException {
    }
}

