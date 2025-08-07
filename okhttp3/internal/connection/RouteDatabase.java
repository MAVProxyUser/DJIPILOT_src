package okhttp3.internal.connection;

import java.util.Set;
import okhttp3.Route;

public final class RouteDatabase {
    private final Set failedRoutes;

    public void connected(Route route0) {
        synchronized(this) {
            this.failedRoutes.remove(route0);
        }
    }

    public void failed(Route route0) {
    }

    public boolean shouldPostpone(Route route0) {
    }
}

