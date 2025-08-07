package dji.thirdparty.okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;

public final class Route {
    final Address address;
    final InetSocketAddress inetSocketAddress;
    final Proxy proxy;

    public Route(Address address0, Proxy proxy0, InetSocketAddress inetSocketAddress0) {
        if(address0 != null) {
            if(proxy0 != null) {
                if(inetSocketAddress0 != null) {
                    this.address = address0;
                    this.proxy = proxy0;
                    this.inetSocketAddress = inetSocketAddress0;
                    return;
                }
                throw new NullPointerException("inetSocketAddress == null");
            }
            throw new NullPointerException("proxy == null");
        }
        throw new NullPointerException("address == null");
    }

    public Address address() {
    }

    @Override
    public boolean equals(Object object0) {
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

