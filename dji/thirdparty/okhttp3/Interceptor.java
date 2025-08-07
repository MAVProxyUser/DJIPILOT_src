package dji.thirdparty.okhttp3;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public interface Interceptor {
    public interface Chain {
        Call call();

        int connectTimeoutMillis();

        Connection connection();

        Response proceed(Request arg1) throws IOException;

        int readTimeoutMillis();

        Request request();

        Chain withConnectTimeout(int arg1, TimeUnit arg2);

        Chain withReadTimeout(int arg1, TimeUnit arg2);

        Chain withWriteTimeout(int arg1, TimeUnit arg2);

        int writeTimeoutMillis();
    }

    Response intercept(Chain arg1) throws IOException;
}

