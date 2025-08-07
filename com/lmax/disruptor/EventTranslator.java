package com.lmax.disruptor;

public interface EventTranslator {
    void translateTo(Object arg1, long arg2);
}

