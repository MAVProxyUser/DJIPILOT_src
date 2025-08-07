package com.lmax.disruptor;

public interface Sequencer extends Cursored, Sequenced {
    public static final long INITIAL_CURSOR_VALUE;

    void addGatingSequences(Sequence[] arg1);

    void claim(long arg1);

    long getHighestPublishedSequence(long arg1, long arg2);

    long getMinimumSequence();

    boolean isAvailable(long arg1);

    SequenceBarrier newBarrier(Sequence[] arg1);

    EventPoller newPoller(DataProvider arg1, Sequence[] arg2);

    boolean removeGatingSequence(Sequence arg1);
}

