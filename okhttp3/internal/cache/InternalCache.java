package okhttp3.internal.cache;

import java.io.IOException;
import okhttp3.Request;
import okhttp3.Response;

public interface InternalCache {
    Response get(Request arg1) throws IOException;

    CacheRequest put(Response arg1) throws IOException;

    void remove(Request arg1) throws IOException;

    void trackConditionalCacheHit();

    void trackResponse(CacheStrategy arg1);

    void update(Response arg1, Response arg2);
}

