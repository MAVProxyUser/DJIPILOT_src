package com.lmax.disruptor;

public interface Sequenced {
    int getBufferSize();

    boolean hasAvailableCapacity(int arg1);

    long next();

    long next(int arg1);

    void publish(long arg1);

    void publish(long arg1, long arg2);

    long remainingCapacity();

    long tryNext() throws InsufficientCapacityException;

    long tryNext(int arg1) throws InsufficientCapacityException;
}

