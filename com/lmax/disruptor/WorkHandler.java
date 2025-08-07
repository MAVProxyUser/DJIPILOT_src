package com.lmax.disruptor;

public interface WorkHandler {
    void onEvent(Object arg1) throws Exception;
}

