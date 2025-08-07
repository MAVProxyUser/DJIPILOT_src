package okhttp3;

import java.io.IOException;
import okio.Timeout;

public interface Call extends Cloneable {
    public interface Factory {
        Call newCall(Request arg1);
    }

    void cancel();

    Call clone();

    void enqueue(Callback arg1);

    Response execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    Request request();

    Timeout timeout();
}

