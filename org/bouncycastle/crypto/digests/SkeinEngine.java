package org.bouncycastle.crypto.digests;

import java.util.Hashtable;
import org.bouncycastle.crypto.engines.ThreefishEngine;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Memoable;

public class SkeinEngine implements Memoable {
    static class Configuration {
        private byte[] bytes;

        public Configuration(long v) {
        }

        public byte[] getBytes() {
            return this.bytes;
        }
    }

    public static class Parameter {
        private int type;
        private byte[] value;

        public Parameter(int v, byte[] arr_b) {
        }

        public int getType() {
        }

        public byte[] getValue() {
            return this.value;
        }
    }

    class UBI {
        private byte[] currentBlock;
        private int currentOffset;
        private long[] message;
        private final UbiTweak tweak;

        public UBI(SkeinEngine skeinEngine0, int v) {
        }

        public void doFinal(long[] arr_v) {
        }

        private void processBlock(long[] arr_v) {
        }

        public void reset(int v) {
        }

        public void reset(UBI skeinEngine$UBI0) {
        }

        public void update(byte[] arr_b, int v, int v1, long[] arr_v) {
            int v2 = 0;
            while(v1 > v2) {
                if(this.currentOffset == this.currentBlock.length) {
                    this.processBlock(arr_v);
                    this.tweak.setFirst(false);
                    this.currentOffset = 0;
                }
                int v3 = Math.min(v1 - v2, this.currentBlock.length - this.currentOffset);
                System.arraycopy(arr_b, v + v2, this.currentBlock, this.currentOffset, v3);
                v2 += v3;
                this.currentOffset += v3;
                this.tweak.advancePosition(v3);
            }
        }
    }

    static class UbiTweak {
        private static final long LOW_RANGE;
        private static final long T1_FINAL;
        private static final long T1_FIRST;
        private boolean extendedPosition;
        private long[] tweak;

        public void advancePosition(int v) {
        }

        public int getType() {
        }

        public long[] getWords() {
        }

        public boolean isFinal() {
        }

        public boolean isFirst() {
            return (this.tweak[1] & 0x4000000000000000L) != 0L;
        }

        public void reset() {
        }

        public void reset(UbiTweak skeinEngine$UbiTweak0) {
            this.tweak = Arrays.clone(skeinEngine$UbiTweak0.tweak, this.tweak);
            this.extendedPosition = skeinEngine$UbiTweak0.extendedPosition;
        }

        public void setFinal(boolean z) {
        }

        public void setFirst(boolean z) {
            if(z) {
                this.tweak[1] |= 0x4000000000000000L;
                return;
            }
            this.tweak[1] &= 0xBFFFFFFFFFFFFFFFL;
        }

        public void setType(int v) {
        }

        @Override
        public String toString() {
        }
    }

    private static final Hashtable INITIAL_STATES;
    private static final int PARAM_TYPE_CONFIG;
    private static final int PARAM_TYPE_KEY;
    private static final int PARAM_TYPE_MESSAGE;
    private static final int PARAM_TYPE_OUTPUT;
    public static final int SKEIN_1024;
    public static final int SKEIN_256;
    public static final int SKEIN_512;
    long[] chain;
    private long[] initialState;
    private byte[] key;
    private final int outputSizeBytes;
    private Parameter[] postMessageParameters;
    private Parameter[] preMessageParameters;
    private final byte[] singleByte;
    final ThreefishEngine threefish;
    private final UBI ubi;

    static {
    }

    public SkeinEngine(int v, int v1) {
        this.singleByte = new byte[1];
        if(v1 % 8 == 0) {
            this.outputSizeBytes = v1 / 8;
            this.threefish = new ThreefishEngine(v);
            this.ubi = new UBI(this, this.threefish.getBlockSize());
            return;
        }
        throw new IllegalArgumentException("Output size must be a multiple of 8 bits. :" + v1);
    }

    public SkeinEngine(SkeinEngine skeinEngine0) {
    }

    private void checkInitialised() {
    }

    private static Parameter[] clone(Parameter[] arr_skeinEngine$Parameter, Parameter[] arr_skeinEngine$Parameter1) {
        if(arr_skeinEngine$Parameter == null) {
            return null;
        }
        if(arr_skeinEngine$Parameter1 == null || arr_skeinEngine$Parameter1.length != arr_skeinEngine$Parameter.length) {
            arr_skeinEngine$Parameter1 = new Parameter[arr_skeinEngine$Parameter.length];
        }
        System.arraycopy(arr_skeinEngine$Parameter, 0, arr_skeinEngine$Parameter1, 0, arr_skeinEngine$Parameter1.length);
        return arr_skeinEngine$Parameter1;
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    private void copyIn(SkeinEngine skeinEngine0) {
    }

    private void createInitialState() {
    }

    public int doFinal(byte[] arr_b, int v) {
    }

    public int getBlockSize() {
        return this.threefish.getBlockSize();
    }

    public int getOutputSize() {
    }

    public void init(SkeinParameters skeinParameters0) {
        this.chain = null;
        this.key = null;
        this.preMessageParameters = null;
        this.postMessageParameters = null;
        if(skeinParameters0 != null) {
            if(skeinParameters0.getKey().length >= 16) {
                this.initParams(skeinParameters0.getParameters());
                goto label_9;
            }
            throw new IllegalArgumentException("Skein key must be at least 128 bits.");
        }
    label_9:
        this.createInitialState();
        this.ubiInit(0x30);
    }

    private void initParams(Hashtable hashtable0) {
    }

    private static void initialState(int v, int v1, long[] arr_v) {
    }

    private void output(long v, byte[] arr_b, int v1, int v2) {
    }

    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }

    private static void sort(Parameter[] arr_skeinEngine$Parameter) {
        if(arr_skeinEngine$Parameter == null) {
            return;
        }
        for(int v = 1; v < arr_skeinEngine$Parameter.length; ++v) {
            Parameter skeinEngine$Parameter0 = arr_skeinEngine$Parameter[v];
            int v1;
            for(v1 = v; v1 > 0 && skeinEngine$Parameter0.getType() < arr_skeinEngine$Parameter[v1 - 1].getType(); --v1) {
                arr_skeinEngine$Parameter[v1] = arr_skeinEngine$Parameter[v1 - 1];
            }
            arr_skeinEngine$Parameter[v1] = skeinEngine$Parameter0;
        }
    }

    private void ubiComplete(int v, byte[] arr_b) {
    }

    private void ubiFinal() {
    }

    private void ubiInit(int v) {
    }

    public void update(byte b) {
        this.singleByte[0] = b;
        this.update(this.singleByte, 0, 1);
    }

    public void update(byte[] arr_b, int v, int v1) {
    }

    private static Integer variantIdentifier(int v, int v1) {
    }
}

