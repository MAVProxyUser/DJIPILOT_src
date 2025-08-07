package okhttp3.internal.connection;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;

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
            if(this.hasNext()) {
                int v = this.nextRouteIndex;
                this.nextRouteIndex = v + 1;
                return (Route)this.routes.get(v);
            }
            throw new NoSuchElementException();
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
    }
}

