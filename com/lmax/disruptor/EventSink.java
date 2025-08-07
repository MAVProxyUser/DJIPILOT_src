package com.lmax.disruptor;

public interface EventSink {
    void publishEvent(EventTranslator arg1);

    void publishEvent(EventTranslatorOneArg arg1, Object arg2);

    void publishEvent(EventTranslatorThreeArg arg1, Object arg2, Object arg3, Object arg4);

    void publishEvent(EventTranslatorTwoArg arg1, Object arg2, Object arg3);

    void publishEvent(EventTranslatorVararg arg1, Object[] arg2);

    void publishEvents(EventTranslatorOneArg arg1, int arg2, int arg3, Object[] arg4);

    void publishEvents(EventTranslatorOneArg arg1, Object[] arg2);

    void publishEvents(EventTranslatorThreeArg arg1, int arg2, int arg3, Object[] arg4, Object[] arg5, Object[] arg6);

    void publishEvents(EventTranslatorThreeArg arg1, Object[] arg2, Object[] arg3, Object[] arg4);

    void publishEvents(EventTranslatorTwoArg arg1, int arg2, int arg3, Object[] arg4, Object[] arg5);

    void publishEvents(EventTranslatorTwoArg arg1, Object[] arg2, Object[] arg3);

    void publishEvents(EventTranslatorVararg arg1, int arg2, int arg3, Object[][] arg4);

    void publishEvents(EventTranslatorVararg arg1, Object[][] arg2);

    void publishEvents(EventTranslator[] arg1);

    void publishEvents(EventTranslator[] arg1, int arg2, int arg3);

    boolean tryPublishEvent(EventTranslator arg1);

    boolean tryPublishEvent(EventTranslatorOneArg arg1, Object arg2);

    boolean tryPublishEvent(EventTranslatorThreeArg arg1, Object arg2, Object arg3, Object arg4);

    boolean tryPublishEvent(EventTranslatorTwoArg arg1, Object arg2, Object arg3);

    boolean tryPublishEvent(EventTranslatorVararg arg1, Object[] arg2);

    boolean tryPublishEvents(EventTranslatorOneArg arg1, int arg2, int arg3, Object[] arg4);

    boolean tryPublishEvents(EventTranslatorOneArg arg1, Object[] arg2);

    boolean tryPublishEvents(EventTranslatorThreeArg arg1, int arg2, int arg3, Object[] arg4, Object[] arg5, Object[] arg6);

    boolean tryPublishEvents(EventTranslatorThreeArg arg1, Object[] arg2, Object[] arg3, Object[] arg4);

    boolean tryPublishEvents(EventTranslatorTwoArg arg1, int arg2, int arg3, Object[] arg4, Object[] arg5);

    boolean tryPublishEvents(EventTranslatorTwoArg arg1, Object[] arg2, Object[] arg3);

    boolean tryPublishEvents(EventTranslatorVararg arg1, int arg2, int arg3, Object[][] arg4);

    boolean tryPublishEvents(EventTranslatorVararg arg1, Object[][] arg2);

    boolean tryPublishEvents(EventTranslator[] arg1);

    boolean tryPublishEvents(EventTranslator[] arg1, int arg2, int arg3);
}

