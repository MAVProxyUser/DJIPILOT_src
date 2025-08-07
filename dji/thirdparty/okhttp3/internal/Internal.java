package dji.thirdparty.okhttp3.internal;

import dji.thirdparty.okhttp3.Address;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.ConnectionPool;
import dji.thirdparty.okhttp3.ConnectionSpec;
import dji.thirdparty.okhttp3.Headers.Builder;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Route;
import dji.thirdparty.okhttp3.internal.cache.InternalCache;
import dji.thirdparty.okhttp3.internal.connection.RealConnection;
import dji.thirdparty.okhttp3.internal.connection.RouteDatabase;
import dji.thirdparty.okhttp3.internal.connection.StreamAllocation;
import java.net.Socket;
import javax.net.ssl.SSLSocket;

public abstract class Internal {
    public static Internal instance;

    public abstract void addLenient(Builder arg1, String arg2);

    public abstract void addLenient(Builder arg1, String arg2, String arg3);

    public abstract void apply(ConnectionSpec arg1, SSLSocket arg2, boolean arg3);

    public abstract int code(dji.thirdparty.okhttp3.Response.Builder arg1);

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

    public abstract void setCache(dji.thirdparty.okhttp3.OkHttpClient.Builder arg1, InternalCache arg2);

    public abstract StreamAllocation streamAllocation(Call arg1);
}

