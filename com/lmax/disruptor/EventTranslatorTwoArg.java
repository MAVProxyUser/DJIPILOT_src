package com.lmax.disruptor;

public interface EventTranslatorTwoArg {
    void translateTo(Object arg1, long arg2, Object arg3, Object arg4);
}

