package com.lmax.disruptor;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

class SequenceGroups {
    static void addSequences(Object object0, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0, Cursored cursored0, Sequence[] arr_sequence) {
    }

    private static int countMatching(Object[] arr_object, Object object0) {
    }

    static boolean removeSequence(Object object0, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0, Sequence sequence0) {
        int v;
        do {
            Sequence[] arr_sequence = (Sequence[])atomicReferenceFieldUpdater0.get(object0);
            v = SequenceGroups.countMatching(arr_sequence, sequence0);
            if(v == 0) {
                break;
            }
            Sequence[] arr_sequence1 = new Sequence[arr_sequence.length - v];
            int v2 = 0;
            for(int v1 = 0; v1 < arr_sequence.length; ++v1) {
                Sequence sequence1 = arr_sequence[v1];
                if(sequence0 != sequence1) {
                    arr_sequence1[v2] = sequence1;
                    ++v2;
                }
            }
        }
        while(!atomicReferenceFieldUpdater0.compareAndSet(object0, arr_sequence, arr_sequence1));
        return v != 0;
    }
}

