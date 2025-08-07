package okhttp3.internal.proxy;

import java.io.IOException;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

public class NullProxySelector extends ProxySelector {
    @Override
    public void connectFailed(URI uRI0, SocketAddress socketAddress0, IOException iOException0) {
    }

    @Override
    public List select(URI uRI0) {
    }
}

