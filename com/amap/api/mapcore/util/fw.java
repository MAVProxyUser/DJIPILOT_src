package com.amap.api.mapcore.util;

import java.util.List;

public class fw {
    private static String[] a;

    static {
    }

    public static int a(List list0) {
    }

    protected static void a(int v, String s, String s1) throws ft {
        if(v != 0) {
            switch(v) {
                case 10000: {
                    return;
                }
                case 10001: {
                    throw new ft("用户key不正确或过期");
                }
                case 10002: {
                    throw new ft("请求服务不存在");
                }
                case 10003: {
                    throw new ft("访问已超出日访问量");
                }
                case 10004: {
                    throw new ft("用户访问过于频繁");
                }
                case 10005: {
                    throw new ft("用户IP无效");
                }
                case 10006: {
                    throw new ft("用户域名无效");
                }
                case 10007: {
                    throw new ft("用户签名未通过");
                }
                case 10008: {
                    throw new ft("用户MD5安全码未通过");
                }
                case 10009: {
                    throw new ft("请求key与绑定平台不符");
                }
                case 10010: {
                    throw new ft("IP访问超限");
                }
                case 10011: {
                    throw new ft("服务不支持https请求");
                }
                case 10012: {
                    throw new ft("权限不足，服务请求被拒绝");
                }
                case 10013: {
                    throw new ft("开发者删除了key，key被删除后无法正常使用");
                }
                case 20000: {
                    throw new ft("请求参数非法");
                }
                case 20001: {
                    throw new ft("缺少必填参数");
                }
                case 20002: {
                    throw new ft("请求协议非法");
                }
                case 20003: {
                    throw new ft("其他未知错误");
                }
                case 30000: {
                    throw new ft("请求服务响应错误");
                }
                case 30001: {
                    throw new ft("引擎返回数据异常");
                }
                case 30002: {
                    throw new ft("服务端请求链接超时");
                }
                case 30003: {
                    throw new ft("读取服务结果超时");
                }
                default: {
                    throw new ft(s);
                }
            }
        }
    }

    public static void a(String s, String s1) throws ft {
    }
}

