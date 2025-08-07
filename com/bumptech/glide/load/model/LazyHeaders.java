package com.bumptech.glide.load.model;

import java.util.List;
import java.util.Map;

public final class LazyHeaders implements Headers {
    public static final class Builder {
        private static final String DEFAULT_ENCODING;
        private static final String DEFAULT_USER_AGENT;
        private static final String USER_AGENT_HEADER;
        private static final String bxI;
        private static final Map bxJ;
        private boolean bxK;
        private boolean bxL;
        private boolean bxM;
        private Map headers;

        static {
        }

        private List Cccccc(String s) {
        }

        private void Cr() {
        }

        public LazyHeaders Cs() {
        }

        private Map Ct() {
        }

        public Builder Kkkkkkkkkkkkkkkkkkkk(String s, String s1) {
            return s1 == null ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, null) : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, new StringHeaderFactory(s1));
        }

        public Builder Kkkkkkkkkkkkkkkkkkkkk(String s, String s1) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, LazyHeaderFactory lazyHeaderFactory0) {
            this.Cr();
            if(lazyHeaderFactory0 == null) {
                this.headers.remove(s);
            }
            else {
                List list0 = this.Cccccc(s);
                list0.clear();
                list0.add(lazyHeaderFactory0);
            }
            if((this.bxL) && ("Accept-Encoding".equalsIgnoreCase(s))) {
                this.bxL = false;
            }
            if((this.bxM) && ("User-Agent".equalsIgnoreCase(s))) {
                this.bxM = false;
            }
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, LazyHeaderFactory lazyHeaderFactory0) {
        }
    }

    static final class StringHeaderFactory implements LazyHeaderFactory {
        private final String value;

        StringHeaderFactory(String s) {
            this.value = s;
        }

        @Override  // com.bumptech.glide.load.model.LazyHeaderFactory
        public String Cp() {
            return this.value;
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    private volatile Map bxH;
    private final Map headers;

    LazyHeaders(Map map0) {
    }

    private Map Cq() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.bumptech.glide.load.model.Headers
    public Map getHeaders() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

