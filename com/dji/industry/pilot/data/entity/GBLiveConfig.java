package com.dji.industry.pilot.data.entity;

public class GBLiveConfig {
    private String agentId;
    private int agentPort;
    private String channelGb1;
    private String channelGb2;
    private String ipAddress;
    private String password;
    private String port;
    private int protocolType;
    private String serverId;

    public GBLiveConfig() {
    }

    public GBLiveConfig(String s, String s1, String s2, int v, String s3, String s4, int v1, String s5, String s6) {
    }

    public String getAgentId() {
    }

    public int getAgentPort() {
    }

    public String getChannelGb1() {
    }

    public String getChannelGb2() {
        return this.channelGb2;
    }

    public String getIpAddress() {
    }

    public String getPassword() {
    }

    public String getPort() {
    }

    public int getProtocolType() {
    }

    public String getServerId() {
    }

    public void setAgentId(String s) {
        this.agentId = s;
    }

    public void setAgentPort(int v) {
    }

    public void setChannelGb1(String s) {
    }

    public void setChannelGb2(String s) {
        this.channelGb2 = s;
    }

    public void setIpAddress(String s) {
    }

    public void setPassword(String s) {
    }

    public void setPort(String s) {
    }

    public void setProtocolType(int v) {
    }

    public void setServerId(String s) {
        this.serverId = s;
    }
}

