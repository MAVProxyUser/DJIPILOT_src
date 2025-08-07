package com.dji.analytics;

import android.content.Context;
import java.io.Serializable;
import java.util.HashMap;

public class ReportConfig implements Serializable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class a extends Enum {
        public static final enum a a;
        public static final enum a b;
        private static final a[] bPG;
        private String c;

        static {
        }

        private a(String s, int v, String s1) {
        }

        public String a() {
        }

        public static a valueOf(String s) {
        }

        public static a[] values() {
        }
    }

    private String a;
    private String b;
    private HashMap c;
    public boolean is4GEnable;

    public void addExtraData(String s, String s1) {
    }

    public String getAppId() {
    }

    public String getAppKey() {
    }

    public String getBaseInfoReportUrl() {
    }

    public Context getContext() {
    }

    public int getDelayMillSeconds() {
    }

    public String getEventReportUrl() {
    }

    public HashMap getExtraData() {
    }

    public HashMap getHttpHeader() {
    }

    public int getSendItemCount() {
    }

    public int getTimeOut() {
        return 30000;
    }

    public int getTotalMaxRetryCount() {
    }

    public void setAppId(String s) {
        this.b = s;
    }

    public void setAppKey(String s) {
        this.a = s;
    }
}

