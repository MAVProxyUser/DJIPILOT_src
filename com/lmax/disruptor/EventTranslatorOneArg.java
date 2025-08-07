package com.lmax.disruptor;

public interface EventTranslatorOneArg {
    void translateTo(Object arg1, long arg2, Object arg3);
}

