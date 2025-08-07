package dji.thirdparty.okhttp3.internal.connection;

import java.io.IOException;

public final class RouteException extends RuntimeException {
    private IOException firstException;
    private IOException lastException;

    public RouteException(IOException iOException0) {
    }

    public void addConnectException(IOException iOException0) {
    }

    public IOException getFirstConnectException() {
        return this.firstException;
    }

    public IOException getLastConnectException() {
    }
}

