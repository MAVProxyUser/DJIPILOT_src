package dji.thirdparty.afinal.http;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.HashSet;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.NoHttpResponseException;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.protocol.HttpContext;

public class RetryHandler implements HttpRequestRetryHandler {
    private static final int RETRY_SLEEP_TIME_MILLIS;
    private static HashSet exceptionBlacklist;
    private static HashSet exceptionWhitelist;
    private final int maxRetries;

    static {
        RetryHandler.exceptionWhitelist = new HashSet();
        RetryHandler.exceptionBlacklist = new HashSet();
        RetryHandler.exceptionWhitelist.add(NoHttpResponseException.class);
        RetryHandler.exceptionWhitelist.add(UnknownHostException.class);
        RetryHandler.exceptionWhitelist.add(SocketException.class);
        RetryHandler.exceptionBlacklist.add(InterruptedIOException.class);
        RetryHandler.exceptionBlacklist.add(SSLHandshakeException.class);
    }

    public RetryHandler(int v) {
    }

    public boolean retryRequest(IOException iOException0, int v, HttpContext httpContext0) {
    }
}

