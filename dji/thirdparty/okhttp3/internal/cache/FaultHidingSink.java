package dji.thirdparty.okhttp3.internal.cache;

import java.io.IOException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

class FaultHidingSink extends ForwardingSink {
    private boolean hasErrors;

    FaultHidingSink(Sink sink0) {
    }

    @Override  // okio.ForwardingSink
    public void close() throws IOException {
    }

    @Override  // okio.ForwardingSink
    public void flush() throws IOException {
    }

    protected void onException(IOException iOException0) {
    }

    @Override  // okio.ForwardingSink
    public void write(Buffer buffer0, long v) throws IOException {
    }
}

