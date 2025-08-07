package com.lmax.disruptor;

public interface TimeoutHandler {
    void onTimeout(long arg1) throws Exception;
}

