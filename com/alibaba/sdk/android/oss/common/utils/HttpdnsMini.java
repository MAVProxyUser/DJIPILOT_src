package com.alibaba.sdk.android.oss.common.utils;

import com.alibaba.sdk.android.oss.common.OSSLog;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;

public class HttpdnsMini {
    class HostObject {
        private long bnw;
        private long bnx;
        final HttpdnsMini bny;
        private String hostName;
        private String ip;

        HostObject(HttpdnsMini httpdnsMini0) {
        }

        public void Kkkkkkkkkkkkkkkkkkkk(long v) {
        }

        public void Kkkkkkkkkkkkkkkkkkkkk(long v) {
        }

        public void Llll(String s) {
        }

        public String getHostName() {
        }

        public String getIp() {
            return this.ip;
        }

        public boolean isExpired() {
        }

        public void setHostName(String s) {
        }

        @Override
        public String toString() {
        }

        public boolean xN() {
        }

        public long xO() {
        }

        public long xP() {
        }
    }

    class QueryHostTask implements Callable {
        final HttpdnsMini bny;
        private boolean bnz;
        private String hostName;

        public QueryHostTask(HttpdnsMini httpdnsMini0, String s) {
        }

        @Override
        public Object call() throws Exception {
        }

        public String call() {
        }
    }

    private static final String ACCOUNT_ID;
    private static final String TAG;
    private static final String bno;
    private static final int bnp;
    private static final int bnq;
    private static final int bnr;
    private static final int bns;
    private static HttpdnsMini bnt;
    private ConcurrentMap bnu;
    public boolean bnv;
    private ExecutorService pool;

    public String Lllll(String s) {
        if(this.bnv) {
            return "118.178.62.19";
        }
        HostObject httpdnsMini$HostObject0 = (HostObject)this.bnu.get(s);
        if(httpdnsMini$HostObject0 == null || (httpdnsMini$HostObject0.isExpired())) {
            OSSLog.Oooooooooo(("[httpdnsmini] - refresh host: " + s));
            this.pool.submit(new QueryHostTask(this, s));
        }
        return httpdnsMini$HostObject0 == null || !httpdnsMini$HostObject0.xN() ? null : httpdnsMini$HostObject0.getIp();
    }

    static ConcurrentMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpdnsMini httpdnsMini0) {
    }

    public static HttpdnsMini getInstance() {
        if(HttpdnsMini.bnt == null) {
            Class class0 = HttpdnsMini.class;
            synchronized(class0) {
                if(HttpdnsMini.bnt == null) {
                    HttpdnsMini.bnt = new HttpdnsMini();
                }
                return HttpdnsMini.bnt;
            }
        }
        return HttpdnsMini.bnt;
    }
}

