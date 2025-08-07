package com.dji.industry.pilot.domain.model;

public class Diagnostics {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Action extends Enum {
        public static final enum Action Insert;
        public static final enum Action Remove;
        private static final Action[] dlZ;

        static {
        }

        private Action(String s, int v) {
            super(s, v);
        }

        public static Action valueOf(String s) {
        }

        public static Action[] values() {
        }
    }

    public static class Builder {
        private int code;
        private int componentIndex;
        private DiagnosticsType dlR;
        private Level dlS;
        private Type dlT;
        private Action dlU;
        private int dlV;
        private boolean dlX;
        private boolean dlY;
        private boolean dma;
        private String faqId;
        private int iconRes;
        private String reason;
        private String solution;
        private int subCode;

        public Builder(DiagnosticsType diagnostics$DiagnosticsType0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action diagnostics$Action0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level diagnostics$Level0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type diagnostics$Type0) {
        }

        public Diagnostics apo() {
        }

        public Builder cA(boolean z) {
            this.dlY = z;
            return this;
        }

        public Builder cz(boolean z) {
        }

        public Builder gv(String s) {
        }

        public Builder gw(String s) {
        }

        public Builder gx(String s) {
        }

        public Builder ma(int v) {
        }

        public Builder mb(int v) {
        }

        public Builder mc(int v) {
            this.componentIndex = v;
            return this;
        }

        public Builder md(int v) {
        }

        public Builder me(int v) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DiagnosticsType extends Enum {
        public static final enum DiagnosticsType AIR1860;
        public static final enum DiagnosticsType BATTERY;
        public static final enum DiagnosticsType CAMERA;
        public static final enum DiagnosticsType CENTER_BOARD;
        public static final enum DiagnosticsType FLIGHT_CONTROLLER;
        public static final enum DiagnosticsType FLIGHT_RECORD;
        public static final enum DiagnosticsType FLY_SAFE;
        public static final enum DiagnosticsType GIMBAL;
        public static final enum DiagnosticsType LIGHT_BRIDGE;
        public static final enum DiagnosticsType LTE;
        public static final enum DiagnosticsType OSD;
        public static final enum DiagnosticsType OTHER;
        public static final enum DiagnosticsType REMOTE_CONTROLLER;
        public static final enum DiagnosticsType RTK;
        public static final enum DiagnosticsType UTMISS;
        public static final enum DiagnosticsType VISION;
        private static final DiagnosticsType[] dmb;
        private int value;

        static {
        }

        private DiagnosticsType(String s, int v, int v1) {
        }

        public static DiagnosticsType find(int v) {
        }

        public int getValue() {
            return this.value;
        }

        public static DiagnosticsType valueOf(String s) {
        }

        public static DiagnosticsType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Level extends Enum {
        public static final enum Level ABNORMAL;
        public static final enum Level DANGEROUS;
        public static final enum Level NOTIFY;
        public static final enum Level WARNING;
        private static final Level[] dmc;
        private int value;

        static {
        }

        private Level(String s, int v, int v1) {
        }

        public static Level find(int v) {
            Level[] arr_diagnostics$Level = Level.values();
            for(int v1 = 0; v1 < arr_diagnostics$Level.length; ++v1) {
                Level diagnostics$Level0 = arr_diagnostics$Level[v1];
                if(diagnostics$Level0.getValue() == v) {
                    return diagnostics$Level0;
                }
            }
            return Level.NOTIFY;
        }

        public int getValue() {
        }

        public static Level valueOf(String s) {
            return (Level)Enum.valueOf(Level.class, s);
        }

        public static Level[] values() {
            return (Level[])Level.dmc.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type AutoDisappear;
        public static final enum Type Pinned;
        public static final enum Type PinnedNotClose;
        public static final enum Type Push;
        private static final Type[] dmd;
        private int value;

        static {
        }

        private Type(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public static Type find(int v) {
        }

        public int getValue() {
            return this.value;
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    private int code;
    private int componentIndex;
    public static final int dlP;
    public static final int dlQ;
    private DiagnosticsType dlR;
    private Level dlS;
    private Type dlT;
    private Action dlU;
    private int dlV;
    private boolean dlW;
    private boolean dlX;
    private boolean dlY;
    private String faqId;
    private int iconRes;
    private String reason;
    private String solution;
    private int subCode;

    private Diagnostics(DiagnosticsType diagnostics$DiagnosticsType0, String s, String s1) {
    }

    Diagnostics(DiagnosticsType diagnostics$DiagnosticsType0, String s, String s1, com.dji.industry.pilot.domain.model.Diagnostics.1 diagnostics$10) {
    }

    public String NA() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action diagnostics$Action0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level diagnostics$Level0) {
        this.dlS = diagnostics$Level0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type diagnostics$Type0) {
    }

    public DiagnosticsType apf() {
    }

    public Level apg() {
    }

    public Type aph() {
    }

    public int apj() {
    }

    public Action apk() {
    }

    public int apl() {
    }

    public boolean apm() {
    }

    public boolean apn() {
    }

    public void bC(String s) {
    }

    public void cw(boolean z) {
    }

    public void cx(boolean z) {
    }

    public void cy(boolean z) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getCode() {
    }

    public int getComponentIndex() {
    }

    public String getReason() {
    }

    public String getSolution() {
    }

    public int getSubCode() {
        return this.subCode;
    }

    public void gt(String s) {
    }

    public void gu(String s) {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = (((this.code * 0x1F + this.subCode) * 0x1F + (this.dlR == null ? 0 : this.dlR.getValue())) * 0x1F + this.componentIndex) * 0x1F;
        int v2 = this.reason == null ? 0 : this.reason.hashCode();
        String s = this.solution;
        if(s != null) {
            v = s.hashCode();
        }
        return (v1 + v2) * 0x1F + v;
    }

    public boolean isInsert() {
    }

    public void lY(int v) {
    }

    public void lZ(int v) {
    }

    public void setCode(int v) {
    }

    public void setComponentIndex(int v) {
    }

    public void setIconRes(int v) {
    }

    @Override
    public String toString() {
    }

    class com.dji.industry.pilot.domain.model.Diagnostics.1 {
    }

}

