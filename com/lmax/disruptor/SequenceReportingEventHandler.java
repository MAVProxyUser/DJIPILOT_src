package com.lmax.disruptor;

public interface SequenceReportingEventHandler extends EventHandler {
    void setSequenceCallback(Sequence arg1);
}

