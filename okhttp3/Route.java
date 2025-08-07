package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

public final class Route {
    final Address address;
    final InetSocketAddress inetSocketAddress;
    final Proxy proxy;

    public Route(Address address0, Proxy proxy0, InetSocketAddress inetSocketAddress0) {
    }

    public Address address() {
    }

    @Override
    public boolean equals(@Nullable Object object0) {
        return ((object0 instanceof Route)) && (((Route)object0).address.equals(this.address)) && (((Route)object0).proxy.equals(this.proxy)) && (((Route)object0).inetSocketAddress.equals(this.inetSocketAddress));
    }

    @Override
    public int hashCode() {
    }

    public Proxy proxy() {
        return this.proxy;
    }

    public boolean requiresTunnel() {
    }

    public InetSocketAddress socketAddress() {
    }

    @Override
    public String toString() {
    }
}

