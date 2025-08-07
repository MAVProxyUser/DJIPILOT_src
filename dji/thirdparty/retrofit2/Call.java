package dji.thirdparty.retrofit2;

import dji.thirdparty.okhttp3.Request;
import java.io.IOException;

public interface Call extends Cloneable {
    void cancel();

    Call clone();

    void enqueue(Callback arg1);

    Response execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    Request request();
}

