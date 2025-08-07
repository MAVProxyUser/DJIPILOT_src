package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;

public final class HighLevelEncoder {
    private static final int[][] CHAR_MAP;
    static final int[][] LATCH_TABLE;
    static final int MODE_DIGIT;
    static final int MODE_LOWER;
    static final int MODE_MIXED;
    static final String[] MODE_NAMES;
    static final int MODE_PUNCT;
    static final int MODE_UPPER;
    static final int[][] SHIFT_TABLE;
    private final byte[] text;

    static {
    }

    public HighLevelEncoder(byte[] arr_b) {
    }

    // This method was un-flattened
    public BitArray encode() {
        int v2;
        Collection collection0 = Collections.singletonList(State.INITIAL_STATE);
        for(int v = 0; true; ++v) {
            byte[] arr_b = this.text;
            if(v >= arr_b.length) {
                break;
            }
            int v1 = v + 1 < arr_b.length ? arr_b[v + 1] : 0;
            switch(this.text[v]) {
                case 13: {
                    if(v1 != 10) {
                        v2 = 0;
                        collection0 = this.updateStateListForChar(collection0, v);
                        break;
                    }
                    collection0 = HighLevelEncoder.updateStateListForPair(collection0, v, v2);
                    ++v;
                    break;
                }
                case 44: {
                    if(v1 != 0x20) {
                        v2 = 0;
                        collection0 = this.updateStateListForChar(collection0, v);
                        break;
                    }
                    v2 = 4;
                    collection0 = HighLevelEncoder.updateStateListForPair(collection0, v, v2);
                    ++v;
                    break;
                }
                case 46: {
                    if(v1 != 0x20) {
                        v2 = 0;
                        collection0 = this.updateStateListForChar(collection0, v);
                        break;
                    }
                    v2 = 3;
                    collection0 = HighLevelEncoder.updateStateListForPair(collection0, v, v2);
                    ++v;
                    break;
                }
                case 58: {
                    if(v1 == 0x20) {
                        v2 = 5;
                        collection0 = HighLevelEncoder.updateStateListForPair(collection0, v, v2);
                        ++v;
                        break;
                    }
                    v2 = 0;
                    collection0 = this.updateStateListForChar(collection0, v);
                    break;
                }
                default: {
                    v2 = 0;
                    collection0 = this.updateStateListForChar(collection0, v);
                    break;
                }
            }
        }
        return ((State)Collections.min(collection0, new Comparator() {
            public int compare(State state0, State state1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        })).toBitArray(this.text);
    }

    private static Collection simplifyStates(Iterable iterable0) {
    }

    private void updateStateForChar(State state0, int v, Collection collection0) {
    }

    private static void updateStateForPair(State state0, int v, int v1, Collection collection0) {
    }

    private Collection updateStateListForChar(Iterable iterable0, int v) {
    }

    private static Collection updateStateListForPair(Iterable iterable0, int v, int v1) {
        LinkedList linkedList0 = new LinkedList();
        for(Object object0: iterable0) {
            HighLevelEncoder.updateStateForPair(((State)object0), v, v1, linkedList0);
        }
        return HighLevelEncoder.simplifyStates(linkedList0);
    }
}

