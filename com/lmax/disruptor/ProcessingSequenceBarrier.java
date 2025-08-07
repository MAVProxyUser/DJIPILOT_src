package com.lmax.disruptor;

final class ProcessingSequenceBarrier implements SequenceBarrier {
    private volatile boolean alerted;
    private final Sequence cursorSequence;
    private final Sequence dependentSequence;
    private final Sequencer sequencer;
    private final WaitStrategy waitStrategy;

    ProcessingSequenceBarrier(Sequencer sequencer0, WaitStrategy waitStrategy0, Sequence sequence0, Sequence[] arr_sequence) {
        this.alerted = false;
        this.sequencer = sequencer0;
        this.waitStrategy = waitStrategy0;
        this.cursorSequence = sequence0;
        if(arr_sequence.length == 0) {
            this.dependentSequence = sequence0;
            return;
        }
        this.dependentSequence = new FixedSequenceGroup(arr_sequence);
    }

    @Override  // com.lmax.disruptor.SequenceBarrier
    public void alert() {
    }

    @Override  // com.lmax.disruptor.SequenceBarrier
    public void checkAlert() throws AlertException {
    }

    @Override  // com.lmax.disruptor.SequenceBarrier
    public void clearAlert() {
    }

    @Override  // com.lmax.disruptor.SequenceBarrier
    public long getCursor() {
    }

    @Override  // com.lmax.disruptor.SequenceBarrier
    public boolean isAlerted() {
        return this.alerted;
    }

    @Override  // com.lmax.disruptor.SequenceBarrier
    public long waitFor(long v) throws AlertException, InterruptedException, TimeoutException {
    }
}

