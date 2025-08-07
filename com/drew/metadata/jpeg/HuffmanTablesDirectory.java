package com.drew.metadata.jpeg;

import com.drew.metadata.Directory;
import com.drew.metadata.MetadataException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class HuffmanTablesDirectory extends Directory {
    public static class HuffmanTable {
        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class HuffmanTableClass extends Enum {
            public static final enum HuffmanTableClass AC;
            public static final enum HuffmanTableClass DC;
            public static final enum HuffmanTableClass UNKNOWN;
            private static final HuffmanTableClass[] hQW;

            static {
                HuffmanTableClass.DC = new HuffmanTableClass("DC", 0);
                HuffmanTableClass.AC = new HuffmanTableClass("AC", 1);
                HuffmanTableClass.UNKNOWN = new HuffmanTableClass("UNKNOWN", 2);
                HuffmanTableClass.hQW = new HuffmanTableClass[]{HuffmanTableClass.DC, HuffmanTableClass.AC, HuffmanTableClass.UNKNOWN};
            }

            private HuffmanTableClass(String s, int v) {
                super(s, v);
            }

            public static HuffmanTableClass typeOf(int v) {
            }

            public static HuffmanTableClass valueOf(String s) {
            }

            public static HuffmanTableClass[] values() {
            }
        }

        private final int hQR;
        private final HuffmanTableClass hQS;
        private final int hQT;
        private final byte[] hQU;
        private final byte[] hQV;

        public HuffmanTable(HuffmanTableClass huffmanTablesDirectory$HuffmanTable$HuffmanTableClass0, int v, byte[] arr_b, byte[] arr_b1) {
        }

        public boolean cmL() {
            if(this.hQS == HuffmanTableClass.DC) {
                return (Arrays.equals(this.hQU, HuffmanTablesDirectory.hQI)) && (Arrays.equals(this.hQV, HuffmanTablesDirectory.hQJ)) || (Arrays.equals(this.hQU, HuffmanTablesDirectory.hQK)) && (Arrays.equals(this.hQV, HuffmanTablesDirectory.hQL));
            }
            return this.hQS == HuffmanTableClass.AC ? (Arrays.equals(this.hQU, HuffmanTablesDirectory.hQM)) && (Arrays.equals(this.hQV, HuffmanTablesDirectory.hQN)) || (Arrays.equals(this.hQU, HuffmanTablesDirectory.hQO)) && (Arrays.equals(this.hQV, HuffmanTablesDirectory.hQP)) : false;
        }

        public boolean cmM() {
        }

        public int cmN() {
        }

        public HuffmanTableClass cmO() {
        }

        public int cmP() {
        }

        public byte[] cmQ() {
        }

        public byte[] cmR() {
            byte[] arr_b = this.hQV;
            if(arr_b == null) {
                return null;
            }
            byte[] arr_b1 = new byte[arr_b.length];
            System.arraycopy(arr_b, 0, arr_b1, 0, arr_b.length);
            return arr_b1;
        }
    }

    public static final int hQH;
    protected static final byte[] hQI;
    protected static final byte[] hQJ;
    protected static final byte[] hQK;
    protected static final byte[] hQL;
    protected static final byte[] hQM;
    protected static final byte[] hQN;
    protected static final byte[] hQO;
    protected static final byte[] hQP;
    protected final List hQQ;
    protected static final HashMap hrp;

    static {
    }

    public HuffmanTable Al(int v) {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
        return HuffmanTablesDirectory.hrp;
    }

    public int cmJ() throws MetadataException {
    }

    protected List cmK() {
    }

    public boolean cmL() {
    }

    public boolean cmM() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

