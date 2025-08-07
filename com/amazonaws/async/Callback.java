package com.amazonaws.async;

public interface Callback {
    void onError(Exception arg1);

    void onResult(Object arg1);
}

