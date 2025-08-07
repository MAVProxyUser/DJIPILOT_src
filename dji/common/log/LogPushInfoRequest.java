package dji.common.log;

public class LogPushInfoRequest {
    public static class Builder {
        LogPushInfoRequest request;

        public LogPushInfoRequest build() {
        }

        public Builder setDomain(String s) {
        }

        public Builder setIp(String s) {
        }

        public Builder setKey(String s) {
        }

        public Builder setValue(String s) {
        }

        public Builder setValue_len(int v) {
        }
    }

    private String domain;
    private String ip;
    private String key;
    private String value;
    private int value_len;

    static String access$002(LogPushInfoRequest logPushInfoRequest0, String s) {
    }

    static String access$102(LogPushInfoRequest logPushInfoRequest0, String s) {
    }

    static String access$202(LogPushInfoRequest logPushInfoRequest0, String s) {
    }

    static int access$302(LogPushInfoRequest logPushInfoRequest0, int v) {
    }

    static String access$402(LogPushInfoRequest logPushInfoRequest0, String s) {
    }

    public String getDomain() {
    }

    public String getIp() {
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
    }

    public int getValue_len() {
    }
}

