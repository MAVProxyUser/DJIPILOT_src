package okhttp3.internal.connection;

import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.ConnectionSpec;

public final class ConnectionSpecSelector {
    private final List connectionSpecs;
    private boolean isFallback;
    private boolean isFallbackPossible;
    private int nextModeIndex;

    public ConnectionSpecSelector(List list0) {
    }

    public ConnectionSpec configureSecureSocket(SSLSocket sSLSocket0) throws IOException {
    }

    public boolean connectionFailed(IOException iOException0) {
    }

    private boolean isFallbackPossible(SSLSocket sSLSocket0) {
    }
}

