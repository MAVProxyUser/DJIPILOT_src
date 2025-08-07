package dji.midware.data.model.P3;

import dji.midware.util.BytesUtil;
import java.util.ArrayList;

public class DataOnBoardSDKSetSpeakerParams extends DataOnBoardSDKSetAccessoryCommonParams {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ControlType extends Enum {
        public static final enum ControlType PLAY;
        public static final enum ControlType STOP;
        private static final ControlType[] kyV;
        private final int mValue;

        static {
        }

        private ControlType(String s, int v, int v1) {
        }

        public int value() {
        }

        public static ControlType valueOf(String s) {
        }

        public static ControlType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ParamType extends Enum {
        public static final enum ParamType PLAY_CONTROL;
        public static final enum ParamType PLAY_MODE;
        public static final enum ParamType PLAY_TEST;
        public static final enum ParamType RENAME_FILE;
        public static final enum ParamType VOLUME;
        private static final ParamType[] kyW;
        private final int mValue;

        static {
        }

        private ParamType(String s, int v, int v1) {
            super(s, v);
            this.mValue = v1;
        }

        public int value() {
        }

        public static ParamType valueOf(String s) {
        }

        public static ParamType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PlayMode extends Enum {
        public static final enum PlayMode LIST_CYCLE;
        public static final enum PlayMode LIST_ORDER;
        public static final enum PlayMode SINGLE_CYCLE;
        public static final enum PlayMode SINGLE_HEAD;
        private static final PlayMode[] kyX;
        private final int mValue;

        static {
        }

        private PlayMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static PlayMode find(int v) {
        }

        public int value() {
        }

        public static PlayMode valueOf(String s) {
        }

        public static PlayMode[] values() {
        }
    }

    private static final int cSB;
    private int fileIndex;
    private PlayMode kyR;
    private ControlType kyS;
    private ArrayList kyT;
    private byte[] kyU;
    private int volume;

    public DataOnBoardSDKSetSpeakerParams Kkkkkkkkkkkkkkkkkkkkkkkkkk(ArrayList arrayList0) {
    }

    @Override  // dji.midware.data.model.P3.DataOnBoardSDKSetAccessoryCommonParams
    public DataOnBoardSDKSetAccessoryCommonParams Od(int v) {
        return this.Oi(v);
    }

    public DataOnBoardSDKSetSpeakerParams Oi(int v) {
    }

    public DataOnBoardSDKSetSpeakerParams Oj(int v) {
        this.volume = v;
        return this;
    }

    public DataOnBoardSDKSetSpeakerParams Ok(int v) {
    }

    public DataOnBoardSDKSetSpeakerParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlType dataOnBoardSDKSetSpeakerParams$ControlType0) {
        this.kyS = dataOnBoardSDKSetSpeakerParams$ControlType0;
        return this;
    }

    public DataOnBoardSDKSetSpeakerParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayMode dataOnBoardSDKSetSpeakerParams$PlayMode0) {
        this.kyR = dataOnBoardSDKSetSpeakerParams$PlayMode0;
        return this;
    }

    @Override  // dji.midware.data.model.P3.DataOnBoardSDKSetAccessoryCommonParams
    protected byte[] dvG() {
    }

    private byte[] dvH() {
    }

    private byte[] dvI() {
        return new byte[]{BytesUtil.getByte(this.kyR.value())};
    }

    private byte[] dvJ() {
    }

    private byte[] dvK() {
    }

    public DataOnBoardSDKSetSpeakerParams yh(String s) {
    }
}

