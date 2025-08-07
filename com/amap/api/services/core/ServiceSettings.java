package com.amap.api.services.core;

public class ServiceSettings {
    public static final String CHINESE;
    public static final String ENGLISH;
    public static final int HTTP;
    public static final int HTTPS;
    private String a;
    private int b;
    private static ServiceSettings c;
    private int d;
    private int e;

    public void destroyInnerAsynThreadPool() {
    }

    public int getConnectionTimeOut() {
    }

    public static ServiceSettings getInstance() {
        if(ServiceSettings.c == null) {
            ServiceSettings.c = new ServiceSettings();
        }
        return ServiceSettings.c;
    }

    public String getLanguage() {
    }

    public int getProtocol() {
    }

    public int getSoTimeOut() {
        return this.e;
    }

    public void setApiKey(String s) {
    }

    public void setConnectionTimeOut(int v) {
    }

    public void setLanguage(String s) {
        if(("en".equals(s)) || ("zh-CN".equals(s))) {
            this.a = s;
        }
    }

    public void setProtocol(int v) {
    }

    public void setSoTimeOut(int v) {
        if(v < 5000) {
            this.e = 5000;
            return;
        }
        if(v > 30000) {
            this.e = 30000;
            return;
        }
        this.e = v;
    }
}

