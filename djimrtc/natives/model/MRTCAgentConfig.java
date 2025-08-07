package djimrtc.natives.model;

public class MRTCAgentConfig {
    public static final class Builder {
        private String agentID;
        private String agentIP;
        private int agentMediaPort;
        private String agentName;
        private String agentPassword;
        private int agentPort;
        private String channelID;
        private String protocolName;
        private String serverID;
        private String serverIP;
        private String serverName;
        private String serverPassword;
        private int serverPort;

        static String access$000(Builder mRTCAgentConfig$Builder0) {
            return mRTCAgentConfig$Builder0.protocolName;
        }

        static String access$100(Builder mRTCAgentConfig$Builder0) {
        }

        static String access$1000(Builder mRTCAgentConfig$Builder0) {
        }

        static String access$1100(Builder mRTCAgentConfig$Builder0) {
        }

        static int access$1200(Builder mRTCAgentConfig$Builder0) {
        }

        static String access$200(Builder mRTCAgentConfig$Builder0) {
            return mRTCAgentConfig$Builder0.serverID;
        }

        static String access$300(Builder mRTCAgentConfig$Builder0) {
        }

        static String access$400(Builder mRTCAgentConfig$Builder0) {
        }

        static int access$500(Builder mRTCAgentConfig$Builder0) {
        }

        static String access$600(Builder mRTCAgentConfig$Builder0) {
            return mRTCAgentConfig$Builder0.agentName;
        }

        static String access$700(Builder mRTCAgentConfig$Builder0) {
            return mRTCAgentConfig$Builder0.agentID;
        }

        static String access$800(Builder mRTCAgentConfig$Builder0) {
        }

        static int access$900(Builder mRTCAgentConfig$Builder0) {
        }

        public Builder agentID(String s) {
        }

        public Builder agentIP(String s) {
            this.agentIP = s;
            return this;
        }

        public Builder agentMediaPort(int v) {
        }

        public Builder agentName(String s) {
        }

        public Builder agentPassword(String s) {
        }

        public Builder agentPort(int v) {
        }

        public MRTCAgentConfig build() {
        }

        public Builder channelID(String s) {
        }

        public Builder protocolName(String s) {
            this.protocolName = s;
            return this;
        }

        public Builder serverID(String s) {
        }

        public Builder serverIP(String s) {
            this.serverIP = s;
            return this;
        }

        public Builder serverName(String s) {
        }

        public Builder serverPassword(String s) {
        }

        public Builder serverPort(int v) {
            this.serverPort = v;
            return this;
        }
    }

    private final String agentID;
    private final String agentIP;
    private final int agentMediaPort;
    private final String agentName;
    private final String agentPassword;
    private final int agentPort;
    private final String channelID;
    private final String protocolName;
    private final String serverID;
    private final String serverIP;
    private final String serverName;
    private final String serverPassword;
    private final int serverPort;

    public MRTCAgentConfig(Builder mRTCAgentConfig$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getAgentID() {
    }

    public String getAgentIP() {
    }

    public int getAgentMediaPort() {
    }

    public String getAgentName() {
    }

    public String getAgentPassword() {
    }

    public int getAgentPort() {
    }

    public String getChannelID() {
    }

    public String getProtocolName() {
    }

    public String getServerID() {
    }

    public String getServerIP() {
        return this.serverIP;
    }

    public String getServerName() {
    }

    public String getServerPassword() {
    }

    public int getServerPort() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

