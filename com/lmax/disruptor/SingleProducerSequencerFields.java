package com.lmax.disruptor;

abstract class SingleProducerSequencerFields extends SingleProducerSequencerPad {
    long cachedValue;
    long nextValue;

    SingleProducerSequencerFields(int v, WaitStrategy waitStrategy0) {
    }
}

