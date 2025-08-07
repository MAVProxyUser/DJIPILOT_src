package com.drew.lang;

import java.util.Map;

public class ByteTrie {
    static class ByteTrieNode {
        private Object _value;
        private final Map hqu;

        static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteTrieNode byteTrie$ByteTrieNode0) {
        }

        static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteTrieNode byteTrie$ByteTrieNode0) {
        }

        public void setValue(Object object0) {
        }
    }

    private final ByteTrieNode hqs;
    private int hqt;

    public ByteTrie() {
        this.hqs = new ByteTrieNode();
    }

    public Object Illlllllllllllllll(byte[] arr_b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, byte[][] arr2_b) {
        ByteTrieNode byteTrie$ByteTrieNode0 = this.hqs;
        int v = 0;
        int v1 = 0;
        while(v < arr2_b.length) {
            byte[] arr_b = arr2_b[v];
            ByteTrieNode byteTrie$ByteTrieNode1 = byteTrie$ByteTrieNode0;
            for(int v2 = 0; v2 < arr_b.length; ++v2) {
                int v3 = arr_b[v2];
                ByteTrieNode byteTrie$ByteTrieNode2 = (ByteTrieNode)ByteTrieNode.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byteTrie$ByteTrieNode1).get(Byte.valueOf(((byte)v3)));
                if(byteTrie$ByteTrieNode2 == null) {
                    byteTrie$ByteTrieNode2 = new ByteTrieNode();
                    ByteTrieNode.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byteTrie$ByteTrieNode1).put(Byte.valueOf(((byte)v3)), byteTrie$ByteTrieNode2);
                }
                byteTrie$ByteTrieNode1 = byteTrie$ByteTrieNode2;
                ++v1;
            }
            ++v;
            byteTrie$ByteTrieNode0 = byteTrie$ByteTrieNode1;
        }
        byteTrie$ByteTrieNode0.setValue(object0);
        this.hqt = Math.max(this.hqt, v1);
    }

    public int ccQ() {
    }

    public void setDefaultValue(Object object0) {
    }
}

