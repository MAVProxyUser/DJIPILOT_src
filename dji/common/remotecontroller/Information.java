package dji.common.remotecontroller;

public class Information {
    public static final class Builder {
        private boolean hasGimbalControlPermission;
        private int id;
        private String name;
        private String password;
        private short signalQuality;

        static int access$100(Builder information$Builder0) {
            return information$Builder0.id;
        }

        static String access$200(Builder information$Builder0) {
        }

        static String access$300(Builder information$Builder0) {
            return information$Builder0.password;
        }

        static short access$400(Builder information$Builder0) {
        }

        static boolean access$500(Builder information$Builder0) {
        }

        public Information build() {
        }

        public Builder hasGimbalControlPermission(boolean z) {
            this.hasGimbalControlPermission = z;
            return this;
        }

        public Builder identifier(int v) {
            this.id = v;
            return this;
        }

        public Builder name(String s) {
        }

        public Builder password(String s) {
        }

        public Builder signalQuality(short v) {
        }
    }

    public interface ControlRequestCallback {
        void onReceive(Information arg1);
    }

    private boolean hasGimbalControlPermission;
    private int id;
    private String name;
    private String password;
    private short signalQuality;

    private Information(Builder information$Builder0) {
    }

    Information(Builder information$Builder0, dji.common.remotecontroller.Information.1 information$10) {
    }

    public int getId() {
    }

    public String getName() {
        return this.name;
    }

    public String getPassword() {
    }

    public short getSignalQuality() {
    }

    public boolean hasGimbalControlPermission() {
    }

    class dji.common.remotecontroller.Information.1 {
    }

}

