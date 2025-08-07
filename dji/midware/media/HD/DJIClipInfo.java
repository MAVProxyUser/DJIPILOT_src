package dji.midware.media.HD;

import dji.logic.album.manager.litchis.DJIFileType;
import java.util.Date;
import java.util.Locale;

public class DJIClipInfo {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TranscodeState extends Enum {
        public static final enum TranscodeState ERR_INCOMPLETE;
        public static final enum TranscodeState ERR_UNSPECIFIED;
        public static final enum TranscodeState INVALID_PARAM;
        public static final enum TranscodeState SUECCESS;
        public static final enum TranscodeState UNDO;
        public static final enum TranscodeState UNKNOWN;
        private int data;
        private static final TranscodeState[] kQQ;

        static {
            TranscodeState.SUECCESS = new TranscodeState("SUECCESS", 0, 0);
            TranscodeState.UNDO = new TranscodeState("UNDO", 1, 1);
            TranscodeState.INVALID_PARAM = new TranscodeState("INVALID_PARAM", 2, 2);
            TranscodeState.ERR_INCOMPLETE = new TranscodeState("ERR_INCOMPLETE", 3, 3);
            TranscodeState.ERR_UNSPECIFIED = new TranscodeState("ERR_UNSPECIFIED", 4, 4);
            TranscodeState.UNKNOWN = new TranscodeState("UNKNOWN", 5, -1);
            TranscodeState.kQQ = new TranscodeState[]{TranscodeState.SUECCESS, TranscodeState.UNDO, TranscodeState.INVALID_PARAM, TranscodeState.ERR_INCOMPLETE, TranscodeState.ERR_UNSPECIFIED, TranscodeState.UNKNOWN};
        }

        private TranscodeState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TranscodeState find(int v) {
        }

        public int value() {
        }

        public static TranscodeState valueOf(String s) {
        }

        public static TranscodeState[] values() {
            return (TranscodeState[])TranscodeState.kQQ.clone();
        }
    }

    public DJIFileType fileType;
    public String kQI;
    public TranscodeState kQJ;
    public int kQK;
    public int kQL;
    public long kQM;
    public int kQN;
    public int kQO;
    private Date kQP;

    private String cYy() {
        return this.fileType == null ? "" : "." + this.fileType.toString().toLowerCase(Locale.ENGLISH);
    }

    public Date dAD() {
        if(this.kQP == null) {
            this.kQP = new Date();
        }
        return this.kQP;
    }

    public String getNameKey() {
    }

    @Override
    public String toString() {
    }
}

