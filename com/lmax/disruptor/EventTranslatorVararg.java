package com.lmax.disruptor;

public interface EventTranslatorVararg {
    void translateTo(Object arg1, long arg2, Object[] arg3);
}

