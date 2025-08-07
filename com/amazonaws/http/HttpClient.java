package com.amazonaws.http;

import java.io.IOException;

public interface HttpClient {
    HttpResponse execute(HttpRequest arg1) throws IOException;

    void shutdown();
}

