package com.lmax.disruptor;

public class EventPoller {
    public interface Handler {
        boolean onEvent(Object arg1, long arg2, boolean arg3) throws Exception;
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PollState extends Enum {
        private static final PollState[] $VALUES;
        public static final enum PollState GATING;
        public static final enum PollState IDLE;
        public static final enum PollState PROCESSING;

        static {
        }

        private PollState(String s, int v) {
        }

        public static PollState valueOf(String s) {
        }

        public static PollState[] values() {
        }
    }

    private final DataProvider dataProvider;
    private final Sequence gatingSequence;
    private final Sequence sequence;
    private final Sequencer sequencer;

    public EventPoller(DataProvider dataProvider0, Sequencer sequencer0, Sequence sequence0, Sequence sequence1) {
        this.dataProvider = dataProvider0;
        this.sequencer = sequencer0;
        this.sequence = sequence0;
        this.gatingSequence = sequence1;
    }

    public Sequence getSequence() {
    }

    public static EventPoller newInstance(DataProvider dataProvider0, Sequencer sequencer0, Sequence sequence0, Sequence sequence1, Sequence[] arr_sequence) {
    }

    public PollState poll(Handler eventPoller$Handler0) throws Exception {
        boolean z;
        Handler eventPoller$Handler1;
        int v6;
        long v = this.sequence.get();
        long v1 = v + 1L;
        long v2 = this.gatingSequence.get();
        long v3 = this.sequencer.getHighestPublishedSequence(v1, v2);
        if(v1 <= v3) {
            do {
                long v4 = v;
                v = v1;
                long v5 = v4;
                try {
                    Object object0 = this.dataProvider.get(v);
                    v6 = 1;
                    if(v == v3) {
                        eventPoller$Handler1 = eventPoller$Handler0;
                        z = true;
                    }
                    else {
                        eventPoller$Handler1 = eventPoller$Handler0;
                        z = false;
                    }
                    int v7 = eventPoller$Handler1.onEvent(object0, v, z);
                }
                catch(Throwable throwable0) {
                    this.sequence.set(v5);
                    throw throwable0;
                }
                v1 = v + 1L;
                if(v1 > v3) {
                    v6 = 0;
                }
            }
            while((v7 & v6) != 0);
            this.sequence.set(v);
            return PollState.PROCESSING;
        }
        return this.sequencer.getCursor() < v1 ? PollState.IDLE : PollState.GATING;
    }
}

