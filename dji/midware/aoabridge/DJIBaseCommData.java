package dji.midware.aoabridge;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class DJIBaseCommData {
    public class DJIBaseCommDataEncodeHeader implements Serializable {
        public byte[] data;
        public int size;
        public int tag;

        public DJIBaseCommDataEncodeHeader(DJIBaseCommData dJIBaseCommData0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIBaseCommDataTag extends Enum {
        public static final enum DJIBaseCommDataTag DJIBaseCommData_Data;
        public static final enum DJIBaseCommDataTag DJIBaseCommData_Event;
        public static final enum DJIBaseCommDataTag DJIBaseCommData_Test;
        public static final enum DJIBaseCommDataTag DJIBaseCommData_Who;
        private static final DJIBaseCommDataTag[] jUG;
        private int tag;

        static {
            DJIBaseCommDataTag.DJIBaseCommData_Test = new DJIBaseCommDataTag("DJIBaseCommData_Test", 0, 0);
            DJIBaseCommDataTag.DJIBaseCommData_Who = new DJIBaseCommDataTag("DJIBaseCommData_Who", 1, 1);
            DJIBaseCommDataTag.DJIBaseCommData_Event = new DJIBaseCommDataTag("DJIBaseCommData_Event", 2, 2);
            DJIBaseCommDataTag.DJIBaseCommData_Data = new DJIBaseCommDataTag("DJIBaseCommData_Data", 3, 3);
            DJIBaseCommDataTag.jUG = new DJIBaseCommDataTag[]{DJIBaseCommDataTag.DJIBaseCommData_Test, DJIBaseCommDataTag.DJIBaseCommData_Who, DJIBaseCommDataTag.DJIBaseCommData_Event, DJIBaseCommDataTag.DJIBaseCommData_Data};
        }

        private DJIBaseCommDataTag(String s, int v, int v1) {
            super(s, v);
            this.tag = 0;
            this.tag = v1;
        }

        public int getTag() {
        }

        public static DJIBaseCommDataTag valueOf(String s) {
            return (DJIBaseCommDataTag)Enum.valueOf(DJIBaseCommDataTag.class, s);
        }

        public static DJIBaseCommDataTag[] values() {
        }
    }

    public int iEI;
    public static final int jUA;
    public static final int jUB;
    public static final int jUC;
    private static final byte[] jUD;
    private static final byte[] jUE;
    private HashMap jUF;
    public static final int jUy;
    public static final int jUz;
    public int sender;

    static {
    }

    public DJIBaseCommData() {
        this.jUF = new HashMap();
    }

    public byte[] HN(int v) {
    }

    public boolean Wwwwwwwwww(byte[] arr_b, int v) {
    }

    public void Wwwwwwwwwww(byte[] arr_b, int v) {
    }

    private byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Byte[] arr_byte) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBaseCommDataTag dJIBaseCommData$DJIBaseCommDataTag0) {
    }

    public void co(int v, int v1) {
    }

    public ArrayList djp() {
    }

    public byte[] djq() {
    }
}

