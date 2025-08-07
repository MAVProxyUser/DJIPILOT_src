package dji.thirdparty.okhttp3.internal.connection;

import dji.thirdparty.okhttp3.Address;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.EventListener;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.Route;
import dji.thirdparty.okhttp3.internal.Util;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy.Type;
import java.net.Proxy;
import java.net.URI;
import java.util.Collections;
import java.util.List;

public final class RouteSelector {
    public static final class Selection {
        private int nextRouteIndex;
        private final List routes;

        Selection(List list0) {
        }

        public List getAll() {
        }

        public boolean hasNext() {
        }

        public Route next() {
        }
    }

    private final Address address;
    private final Call call;
    private final EventListener eventListener;
    private List inetSocketAddresses;
    private int nextProxyIndex;
    private final List postponedRoutes;
    private List proxies;
    private final RouteDatabase routeDatabase;

    public RouteSelector(Address address0, RouteDatabase routeDatabase0, Call call0, EventListener eventListener0) {
    }

    public void connectFailed(Route route0, IOException iOException0) {
        Proxy.Type proxy$Type0 = Proxy.Type.DIRECT;
        if(route0.proxy().type() != proxy$Type0 && this.address.proxySelector() != null) {
            this.address.proxySelector().connectFailed(this.address.url().uri(), route0.proxy().address(), iOException0);
        }
        this.routeDatabase.failed(route0);
    }

    static String getHostString(InetSocketAddress inetSocketAddress0) {
    }

    public boolean hasNext() {
    }

    private boolean hasNextProxy() {
    }

    public Selection next() throws IOException {
    }

    private Proxy nextProxy() throws IOException {
    }

    private void resetNextInetSocketAddress(Proxy proxy0) throws IOException {
    }

    private void resetNextProxy(HttpUrl httpUrl0, Proxy proxy0) {
        if(proxy0 == null) {
            URI uRI0 = httpUrl0.uri();
            List list0 = this.address.proxySelector().select(uRI0);
            this.proxies = list0 == null || (list0.isEmpty()) ? Util.immutableList(new Proxy[]{Proxy.NO_PROXY}) : Util.immutableList(list0);
        }
        else {
            this.proxies = Collections.singletonList(proxy0);
        }
        this.nextProxyIndex = 0;
    }
}

