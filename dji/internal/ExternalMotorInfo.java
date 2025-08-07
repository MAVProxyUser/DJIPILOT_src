package dji.internal;

import java.util.List;

public class ExternalMotorInfo {
    public static class MotorCMD {
        public static final class Builder {
            private int jjL;
            private boolean jjM;
            private long requestId;

            public Builder FU(int v) {
            }

            public MotorCMD cUV() {
            }

            public Builder g(long v) {
            }

            public Builder pG(boolean z) {
            }
        }

        private int jjL;
        private boolean jjM;
        private long requestId;

        private MotorCMD(Builder externalMotorInfo$MotorCMD$Builder0) {
            this.requestId = externalMotorInfo$MotorCMD$Builder0.requestId;
            this.jjL = externalMotorInfo$MotorCMD$Builder0.jjL;
            this.jjM = externalMotorInfo$MotorCMD$Builder0.jjM;
        }

        MotorCMD(Builder externalMotorInfo$MotorCMD$Builder0, dji.internal.ExternalMotorInfo.1 externalMotorInfo$10) {
        }

        public int cUU() {
        }

        public long getRequestId() {
        }

        public boolean isLock() {
            return this.jjM;
        }

        @Override
        public String toString() {
        }
    }

    public static class RegisterInfo {
        public static final class dji.internal.ExternalMotorInfo.RegisterInfo.Builder {
            private int id;
            private int jjN;
            private int jjO;
            private String jjP;
            private long requestId;

            public dji.internal.ExternalMotorInfo.RegisterInfo.Builder FV(int v) {
                this.id = v;
                return this;
            }

            public dji.internal.ExternalMotorInfo.RegisterInfo.Builder FW(int v) {
            }

            public dji.internal.ExternalMotorInfo.RegisterInfo.Builder FX(int v) {
            }

            static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.internal.ExternalMotorInfo.RegisterInfo.Builder externalMotorInfo$RegisterInfo$Builder0) {
            }

            static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.internal.ExternalMotorInfo.RegisterInfo.Builder externalMotorInfo$RegisterInfo$Builder0) {
            }

            static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.internal.ExternalMotorInfo.RegisterInfo.Builder externalMotorInfo$RegisterInfo$Builder0) {
            }

            static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.internal.ExternalMotorInfo.RegisterInfo.Builder externalMotorInfo$RegisterInfo$Builder0) {
            }

            static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.internal.ExternalMotorInfo.RegisterInfo.Builder externalMotorInfo$RegisterInfo$Builder0) {
            }

            public RegisterInfo cUZ() {
            }

            public dji.internal.ExternalMotorInfo.RegisterInfo.Builder h(long v) {
            }

            public dji.internal.ExternalMotorInfo.RegisterInfo.Builder vs(String s) {
                this.jjP = s;
                return this;
            }
        }

        private int id;
        private int jjN;
        private int jjO;
        private String jjP;
        private long requestId;

        private RegisterInfo(dji.internal.ExternalMotorInfo.RegisterInfo.Builder externalMotorInfo$RegisterInfo$Builder0) {
            this.id = dji.internal.ExternalMotorInfo.RegisterInfo.Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(externalMotorInfo$RegisterInfo$Builder0);
            this.jjN = dji.internal.ExternalMotorInfo.RegisterInfo.Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(externalMotorInfo$RegisterInfo$Builder0);
            this.jjO = dji.internal.ExternalMotorInfo.RegisterInfo.Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(externalMotorInfo$RegisterInfo$Builder0);
            this.requestId = dji.internal.ExternalMotorInfo.RegisterInfo.Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(externalMotorInfo$RegisterInfo$Builder0);
            this.jjP = dji.internal.ExternalMotorInfo.RegisterInfo.Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(externalMotorInfo$RegisterInfo$Builder0);
        }

        RegisterInfo(dji.internal.ExternalMotorInfo.RegisterInfo.Builder externalMotorInfo$RegisterInfo$Builder0, dji.internal.ExternalMotorInfo.1 externalMotorInfo$10) {
        }

        public int cUW() {
        }

        public int cUX() {
        }

        public String cUY() {
        }

        public int getId() {
            return this.id;
        }

        public long getRequestId() {
        }

        @Override
        public String toString() {
        }
    }

    public static class UnregisterInfo {
        public static final class dji.internal.ExternalMotorInfo.UnregisterInfo.Builder {
            private List jjQ;
            private long requestId;

            static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.internal.ExternalMotorInfo.UnregisterInfo.Builder externalMotorInfo$UnregisterInfo$Builder0) {
            }

            static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.internal.ExternalMotorInfo.UnregisterInfo.Builder externalMotorInfo$UnregisterInfo$Builder0) {
            }

            public UnregisterInfo cVb() {
            }

            public dji.internal.ExternalMotorInfo.UnregisterInfo.Builder fj(List list0) {
            }

            public dji.internal.ExternalMotorInfo.UnregisterInfo.Builder i(long v) {
            }
        }

        private List jjQ;
        private long requestId;

        private UnregisterInfo(dji.internal.ExternalMotorInfo.UnregisterInfo.Builder externalMotorInfo$UnregisterInfo$Builder0) {
        }

        UnregisterInfo(dji.internal.ExternalMotorInfo.UnregisterInfo.Builder externalMotorInfo$UnregisterInfo$Builder0, dji.internal.ExternalMotorInfo.1 externalMotorInfo$10) {
        }

        public List cVa() {
        }

        public long getRequestId() {
        }

        @Override
        public String toString() {
        }
    }


    class dji.internal.ExternalMotorInfo.1 {
    }

}

