package okhttp3.internal;

import java.io.IOException;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.Headers.Builder;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Route;
import okhttp3.internal.cache.InternalCache;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.connection.StreamAllocation;

public abstract class Internal {
    public static Internal instance;

    public abstract void addLenient(Builder arg1, String arg2);

    public abstract void addLenient(Builder arg1, String arg2, String arg3);

    public abstract void apply(ConnectionSpec arg1, SSLSocket arg2, boolean arg3);

    public abstract int code(okhttp3.Response.Builder arg1);

    public abstract boolean connectionBecameIdle(ConnectionPool arg1, RealConnection arg2);

    public abstract Socket deduplicate(ConnectionPool arg1, Address arg2, StreamAllocation arg3);

    public abstract boolean equalsNonHost(Address arg1, Address arg2);

    public abstract RealConnection get(ConnectionPool arg1, Address arg2, StreamAllocation arg3, Route arg4);

    public static void initializeInstanceForTests() {
    }

    public abstract boolean isInvalidHttpUrlHost(IllegalArgumentException arg1);

    public abstract Call newWebSocketCall(OkHttpClient arg1, Request arg2);

    public abstract void put(ConnectionPool arg1, RealConnection arg2);

    public abstract RouteDatabase routeDatabase(ConnectionPool arg1);

    public abstract void setCache(okhttp3.OkHttpClient.Builder arg1, InternalCache arg2);

    public abstract StreamAllocation streamAllocation(Call arg1);

    public abstract IOException timeoutExit(Call arg1, IOException arg2);
}

