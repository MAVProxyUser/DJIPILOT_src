package com.amap.api.mapcore.util;

public class gb extends Exception {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private int f;

    public gb(String s) {
    }

    public gb(String s, String s1, String s2) {
    }

    private void a(String s) {
        if("IO 操作异常 - IOException".equals(s)) {
            this.f = 21;
            this.d = "1902";
            this.e = "IOException";
            return;
        }
        if("socket 连接异常 - SocketException".equals(s)) {
            this.f = 22;
            return;
        }
        if("socket 连接超时 - SocketTimeoutException".equals(s)) {
            this.f = 23;
            this.d = "1802";
            this.e = "SocketTimeoutException";
            return;
        }
        if("无效的参数 - IllegalArgumentException".equals(s)) {
            this.f = 24;
            this.d = "1901";
            this.e = "IllegalArgumentException";
            return;
        }
        if("空指针异常 - NullPointException".equals(s)) {
            this.f = 25;
            this.d = "1903";
            this.e = "NullPointException";
            return;
        }
        if("url异常 - MalformedURLException".equals(s)) {
            this.f = 26;
            this.d = "1803";
            this.e = "MalformedURLException";
            return;
        }
        if("未知主机 - UnKnowHostException".equals(s)) {
            this.f = 27;
            this.d = "1804";
            this.e = "UnknownHostException";
            return;
        }
        if("服务器连接失败 - UnknownServiceException".equals(s)) {
            this.f = 28;
            this.d = "1805";
            this.e = "CannotConnectToHostException";
            return;
        }
        if("协议解析错误 - ProtocolException".equals(s)) {
            this.f = 29;
            this.d = "1801";
            this.e = "ProtocolException";
            return;
        }
        if("http连接失败 - ConnectionException".equals(s)) {
            this.f = 30;
            this.d = "1806";
            this.e = "ConnectionException";
            return;
        }
        if("未知的错误".equals(s)) {
            this.f = 0x1F;
            return;
        }
        if("key鉴权失败".equals(s)) {
            this.f = 0x20;
            return;
        }
        if("requeust is null".equals(s)) {
            this.f = 1;
            return;
        }
        if("request url is empty".equals(s)) {
            this.f = 2;
            return;
        }
        if("response is null".equals(s)) {
            this.f = 3;
            return;
        }
        if("thread pool has exception".equals(s)) {
            this.f = 4;
            return;
        }
        if("sdk name is invalid".equals(s)) {
            this.f = 5;
            return;
        }
        if("sdk info is null".equals(s)) {
            this.f = 6;
            return;
        }
        if("sdk packages is null".equals(s)) {
            this.f = 7;
            return;
        }
        if("线程池为空".equals(s)) {
            this.f = 8;
            return;
        }
        if("获取对象错误".equals(s)) {
            this.f = 101;
            return;
        }
        this.f = -1;
    }

    public String a() {
    }

    public void a(int v) {
    }

    public String b() {
    }

    public String c() {
    }

    public String d() {
    }

    public String e() {
        return this.c;
    }
}

