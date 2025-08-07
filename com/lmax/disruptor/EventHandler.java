package com.lmax.disruptor;

public interface EventHandler {
    void onEvent(Object arg1, long arg2, boolean arg3) throws Exception;
}

