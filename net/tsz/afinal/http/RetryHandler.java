package net.tsz.afinal.http;

import java.io.IOException;
import java.util.HashSet;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.protocol.HttpContext;

public class RetryHandler implements HttpRequestRetryHandler {
    private static final int RETRY_SLEEP_TIME_MILLIS;
    private static HashSet exceptionBlacklist;
    private static HashSet exceptionWhitelist;
    private final int maxRetries;

    static {
    }

    public RetryHandler(int v) {
    }

    public boolean retryRequest(IOException iOException0, int v, HttpContext httpContext0) {
    }
}

