package com.dji.mobileinfra.cloudcontrol;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class CloudControlConfiguration {
    public static final class Entry {
        private final String a;
        private final Object b;

        public Entry(String s, Object object0) {
        }

        private static boolean Kkkkkkkkkkkkkkkkkkkkkkk(Object object0, Object object1) {
            return object0 == object1 || object0 != null && (object0.equals(object1));
        }

        public double Www(double f) {
            Double double0 = this.bYU();
            return double0 == null ? f : ((double)double0);
        }

        public long Xxxx(long v) {
        }

        public Boolean bYS() {
            Object object0 = this.b;
            if((object0 instanceof Boolean)) {
                return (Boolean)object0;
            }
            if((object0 instanceof String)) {
                if("true".equalsIgnoreCase(((String)object0))) {
                    return Boolean.valueOf(true);
                }
                return "false".equalsIgnoreCase(((String)object0)) ? Boolean.valueOf(false) : null;
            }
            return null;
        }

        public boolean bYT() {
        }

        public Double bYU() {
        }

        public double bYV() {
        }

        public Integer bYW() {
        }

        public int bYX() {
        }

        public Long bYY() {
        }

        public long bYZ() {
        }

        public String bZa() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public String getKey() {
        }

        public String getStringValue() {
        }

        public Object getValue() {
        }

        @Override
        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.a, this.b});
        }

        public boolean mB(boolean z) {
        }

        public String ox(String s) {
        }

        public int yX(int v) {
            Integer integer0 = this.bYW();
            return integer0 == null ? v : ((int)integer0);
        }
    }

    public static class Namespace {
        private final String a;
        private final Map b;

        public Namespace(String s, Map map0) {
        }

        public Map getEntries() {
        }

        public String getName() {
        }

        public Entry oy(String s) {
        }
    }

    static class a {
        String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CloudControlConfiguration cloudControlConfiguration0) throws ParseError {
        }

        CloudControlConfiguration oz(String s) throws ParseError {
        }
    }

    private final Map a;

    CloudControlConfiguration(Map map0) {
    }

    public Namespace ow(String s) {
    }

    public Map rV() {
        return new HashMap(this.a);
    }
}

