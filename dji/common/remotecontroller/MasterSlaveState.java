package dji.common.remotecontroller;

public class MasterSlaveState {
    public static final class Builder {
        private String authorizationCode;
        private String freqPoint;
        private boolean isConnected;
        private boolean isGimbalControlled;
        private String masterId;
        private RCMode rcMode;
        private String receiveFreq;
        private String rssi;
        private String sendFreq;
        private String slaveId;

        static RCMode access$000(Builder masterSlaveState$Builder0) {
        }

        static String access$100(Builder masterSlaveState$Builder0) {
        }

        static String access$200(Builder masterSlaveState$Builder0) {
            return masterSlaveState$Builder0.slaveId;
        }

        static boolean access$300(Builder masterSlaveState$Builder0) {
        }

        static boolean access$400(Builder masterSlaveState$Builder0) {
        }

        static String access$500(Builder masterSlaveState$Builder0) {
        }

        static String access$600(Builder masterSlaveState$Builder0) {
        }

        static String access$700(Builder masterSlaveState$Builder0) {
        }

        static String access$800(Builder masterSlaveState$Builder0) {
        }

        static String access$900(Builder masterSlaveState$Builder0) {
            return masterSlaveState$Builder0.rssi;
        }

        public Builder authorizationCode(String s) {
        }

        public MasterSlaveState build() {
        }

        public Builder freqPoint(String s) {
        }

        public Builder isConnected(boolean z) {
        }

        public Builder isGimbalControlled(boolean z) {
            this.isGimbalControlled = z;
            return this;
        }

        public Builder masterId(String s) {
        }

        public Builder rcMode(RCMode rCMode0) {
        }

        public Builder receiveFreq(String s) {
        }

        public Builder rssi(String s) {
        }

        public Builder sendFreq(String s) {
        }

        public Builder slaveId(String s) {
            this.slaveId = s;
            return this;
        }
    }

    public interface Callback {
        void onUpdate(MasterSlaveState arg1);
    }

    private final String authorizationCode;
    private final String freqPoint;
    private final boolean hasGimbalControl;
    private final boolean isConnected;
    private final String masterId;
    private final RCMode rcMode;
    private final String receiveFreq;
    private final String rssi;
    private final String sendFreq;
    private final String slaveId;

    private MasterSlaveState(Builder masterSlaveState$Builder0) {
    }

    MasterSlaveState(Builder masterSlaveState$Builder0, dji.common.remotecontroller.MasterSlaveState.1 masterSlaveState$10) {
        this(masterSlaveState$Builder0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getAuthorizationCode() {
        return this.authorizationCode;
    }

    public String getFreqPoint() {
    }

    public String getMasterId() {
    }

    public RCMode getRcMode() {
    }

    public String getReceiveFreq() {
    }

    public String getRssi() {
        return this.rssi;
    }

    public String getSendFreq() {
    }

    public String getSlaveId() {
        return this.slaveId;
    }

    public boolean hasGimbalControl() {
        return this.hasGimbalControl;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = (((((this.rcMode == null ? 0 : this.rcMode.hashCode()) * 0x1F + (this.masterId == null ? 0 : this.masterId.hashCode())) * 0x1F + (this.slaveId == null ? 0 : this.slaveId.hashCode())) * 0x1F + this.isConnected) * 0x1F + this.hasGimbalControl) * 0x1F;
        int v2 = this.freqPoint == null ? 0 : this.freqPoint.hashCode();
        int v3 = this.sendFreq == null ? 0 : this.sendFreq.hashCode();
        int v4 = this.receiveFreq == null ? 0 : this.receiveFreq.hashCode();
        int v5 = this.authorizationCode == null ? 0 : this.authorizationCode.hashCode();
        String s = this.rssi;
        if(s != null) {
            v = s.hashCode();
        }
        return ((((v1 + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v;
    }

    public boolean isConnected() {
        return this.isConnected;
    }

    class dji.common.remotecontroller.MasterSlaveState.1 {
    }

}

