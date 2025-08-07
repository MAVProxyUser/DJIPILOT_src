package com.amap.api.mapcore.util;

public class ft extends Exception {
    private String a;
    private int b;

    public ft() {
    }

    public ft(String s) {
    }

    private void a(String s) {
        if("用户签名未通过".equals(s)) {
            this.b = 1001;
            return;
        }
        if("用户key不正确或过期".equals(s)) {
            this.b = 1002;
            return;
        }
        if("请求服务不存在".equals(s)) {
            this.b = 1003;
            return;
        }
        if("访问已超出日访问量".equals(s)) {
            this.b = 1004;
            return;
        }
        if("用户访问过于频繁".equals(s)) {
            this.b = 1005;
            return;
        }
        if("用户IP无效".equals(s)) {
            this.b = 1006;
            return;
        }
        if("用户域名无效".equals(s)) {
            this.b = 1007;
            return;
        }
        if("用户MD5安全码未通过".equals(s)) {
            this.b = 0x3F0;
            return;
        }
        if("请求key与绑定平台不符".equals(s)) {
            this.b = 1009;
            return;
        }
        if("IP访问超限".equals(s)) {
            this.b = 1010;
            return;
        }
        if("服务不支持https请求".equals(s)) {
            this.b = 0x3F3;
            return;
        }
        if("权限不足，服务请求被拒绝".equals(s)) {
            this.b = 0x3F4;
            return;
        }
        if("开发者删除了key，key被删除后无法正常使用".equals(s)) {
            this.b = 0x3F5;
            return;
        }
        if("请求服务响应错误".equals(s)) {
            this.b = 1100;
            return;
        }
        if("引擎返回数据异常".equals(s)) {
            this.b = 1101;
            return;
        }
        if("服务端请求链接超时".equals(s)) {
            this.b = 1102;
            return;
        }
        if("读取服务结果超时".equals(s)) {
            this.b = 0x44F;
            return;
        }
        if("请求参数非法".equals(s)) {
            this.b = 1200;
            return;
        }
        if("缺少必填参数".equals(s)) {
            this.b = 1201;
            return;
        }
        if("请求协议非法".equals(s)) {
            this.b = 1202;
            return;
        }
        if("其他未知错误".equals(s)) {
            this.b = 1203;
            return;
        }
        if("协议解析错误 - ProtocolException".equals(s)) {
            this.b = 0x709;
            return;
        }
        if("socket 连接超时 - SocketTimeoutException".equals(s)) {
            this.b = 0x70A;
            return;
        }
        if("url异常 - MalformedURLException".equals(s)) {
            this.b = 0x70B;
            return;
        }
        if("未知主机 - UnKnowHostException".equals(s)) {
            this.b = 0x70C;
            return;
        }
        if("未知错误".equals(s)) {
            this.b = 1900;
            return;
        }
        if("无效的参数 - IllegalArgumentException".equals(s)) {
            this.b = 1901;
            return;
        }
        if("http或socket连接失败 - ConnectionException".equals(s)) {
            this.b = 0x70E;
            return;
        }
        if("IO 操作异常 - IOException".equals(s)) {
            this.b = 1902;
            return;
        }
        if("空指针异常 - NullPointException".equals(s)) {
            this.b = 0x76F;
            return;
        }
        this.b = 1800;
    }

    public String a() {
    }
}

