package com.amap.api.maps;

public interface ExceptionLogger {
    void onDownloaderException(int arg1, int arg2);

    void onException(Throwable arg1);
}

