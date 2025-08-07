package dji.thirdparty.okhttp3.internal.connection;

import dji.thirdparty.okhttp3.ConnectionSpec;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLSocket;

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
        for(int v = this.nextModeIndex; v < this.connectionSpecs.size(); ++v) {
            if(((ConnectionSpec)this.connectionSpecs.get(v)).isCompatible(sSLSocket0)) {
                return true;
            }
        }
        return false;
    }
}

