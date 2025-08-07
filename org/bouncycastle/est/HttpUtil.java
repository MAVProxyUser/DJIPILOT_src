package org.bouncycastle.est;

import java.io.StringWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;

class HttpUtil {
    static class Headers extends HashMap {
        private String actualKey(String s) {
        }

        public void add(String s, String s1) {
        }

        @Override
        public Object clone() {
            Object object0 = new Headers();
            for(Object object1: this.entrySet()) {
                ((Headers)object0).put(((String)((Map.Entry)object1).getKey()), this.copy(((String[])((Map.Entry)object1).getValue())));
            }
            return object0;
        }

        private String[] copy(String[] arr_s) {
            String[] arr_s1 = new String[arr_s.length];
            System.arraycopy(arr_s, 0, arr_s1, 0, arr_s1.length);
            return arr_s1;
        }

        public void ensureHeader(String s, String s1) {
        }

        public String getFirstValue(String s) {
        }

        public String[] getValues(String s) {
        }

        private boolean hasHeader(String s) {
        }

        public void set(String s, String s1) {
        }
    }

    static class PartLexer {
        int last;
        int p;
        private final String src;

        PartLexer(String s) {
        }

        Map Parse() {
        }

        private String consumeAlpha() {
        }

        private boolean consumeIf(char c) {
            if(this.p < this.src.length() && this.src.charAt(this.p) == c) {
                ++this.p;
                return true;
            }
            return false;
        }

        private String consumeUntil(char c) {
        }

        private void discard() {
        }

        private void discard(int v) {
            this.p += v;
            this.last = this.p;
        }

        private void skipWhiteSpace() {
        }
    }

    public static String[] append(String[] arr_s, String s) {
    }

    static String mergeCSL(String s, Map map0) {
        StringWriter stringWriter0 = new StringWriter();
        stringWriter0.write(s);
        stringWriter0.write(0x20);
        Iterator iterator0 = map0.entrySet().iterator();
        int v = 0;
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(v == 0) {
                v = 1;
            }
            else {
                stringWriter0.write(44);
            }
            stringWriter0.write(((String)((Map.Entry)object0).getKey()));
            stringWriter0.write("=\"");
            stringWriter0.write(((String)((Map.Entry)object0).getValue()));
            stringWriter0.write(34);
        }
        return stringWriter0.toString();
    }

    static Map splitCSL(String s, String s1) {
    }
}

