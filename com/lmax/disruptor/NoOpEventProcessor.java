package com.lmax.disruptor;

import java.util.concurrent.atomic.AtomicBoolean;

public final class NoOpEventProcessor implements EventProcessor {
    static final class SequencerFollowingSequence extends Sequence {
        private final RingBuffer sequencer;

        private SequencerFollowingSequence(RingBuffer ringBuffer0) {
        }

        SequencerFollowingSequence(RingBuffer ringBuffer0, com.lmax.disruptor.NoOpEventProcessor.1 noOpEventProcessor$10) {
        }

        @Override  // com.lmax.disruptor.Sequence
        public long get() {
        }
    }

    private final AtomicBoolean running;
    private final SequencerFollowingSequence sequence;

    public NoOpEventProcessor(RingBuffer ringBuffer0) {
    }

    @Override  // com.lmax.disruptor.EventProcessor
    public Sequence getSequence() {
        return this.sequence;
    }

    @Override  // com.lmax.disruptor.EventProcessor
    public void halt() {
    }

    @Override  // com.lmax.disruptor.EventProcessor
    public boolean isRunning() {
        return this.running.get();
    }

    @Override
    public void run() {
    }

    class com.lmax.disruptor.NoOpEventProcessor.1 {
    }

}

