package com.adobe.xmp.impl;

import com.adobe.xmp.XMPException;
import com.adobe.xmp.XMPIterator;
import com.adobe.xmp.options.IteratorOptions;
import com.adobe.xmp.options.PropertyOptions;
import com.adobe.xmp.properties.XMPPropertyInfo;
import java.util.Iterator;

public class XMPIteratorImpl implements XMPIterator {
    class NodeIterator implements Iterator {
        protected static final int aZr;
        protected static final int aZs;
        protected static final int aZt;
        private XMPNode aZu;
        private Iterator aZv;
        private Iterator aZw;
        private XMPPropertyInfo aZx;
        final XMPIteratorImpl aZy;
        private int index;
        private String path;
        private int state;

        public NodeIterator(XMPIteratorImpl xMPIteratorImpl0) {
        }

        public NodeIterator(XMPIteratorImpl xMPIteratorImpl0, XMPNode xMPNode0, String s, int v) {
        }

        protected XMPPropertyInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s, String s1) {

            class com.adobe.xmp.impl.XMPIteratorImpl.NodeIterator.1 implements XMPPropertyInfo {
                final String aZA;
                final String aZB;
                final NodeIterator aZC;
                final XMPNode aZz;
                final String val$value;

                com.adobe.xmp.impl.XMPIteratorImpl.NodeIterator.1(NodeIterator xMPIteratorImpl$NodeIterator0, XMPNode xMPNode0, String s, String s1, String s2) {
                }

                @Override  // com.adobe.xmp.properties.XMPProperty
                public String getLanguage() {
                }

                @Override  // com.adobe.xmp.properties.XMPPropertyInfo
                public String getNamespace() {
                }

                @Override  // com.adobe.xmp.properties.XMPPropertyInfo
                public String getPath() {
                }

                @Override  // com.adobe.xmp.properties.XMPPropertyInfo
                public String getValue() {
                }

                @Override  // com.adobe.xmp.properties.XMPPropertyInfo
                public PropertyOptions sl() {
                }
            }

        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterator iterator0) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterator iterator0) {
        }

        protected String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s, int v) {
            String s2;
            String s1;
            if(xMPNode0.so() != null && !xMPNode0.sl().tm()) {
                if(xMPNode0.so().sl().isArray()) {
                    s1 = "[" + v + "]";
                    s2 = "";
                }
                else {
                    s1 = xMPNode0.getName();
                    s2 = "/";
                }
                if(s != null && s.length() != 0) {
                    if(this.aZy.sg().sU()) {
                        return s1.startsWith("?") ? s1.substring(1) : s1;
                    }
                    return s + s2 + s1;
                }
                return s1;
            }
            return null;
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPPropertyInfo xMPPropertyInfo0) {
        }

        @Override
        public boolean hasNext() {
            if(this.aZx != null) {
                return true;
            }
            int v = this.state;
            if(v == 0) {
                return this.si();
            }
            if(v == 1) {
                if(this.aZv == null) {
                    this.aZv = this.aZu.su();
                }
                boolean z = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aZv);
                if(!z && (this.aZu.sv()) && !this.aZy.sg().sW()) {
                    this.state = 2;
                    this.aZv = null;
                    return this.hasNext();
                }
                return z;
            }
            if(this.aZv == null) {
                this.aZv = this.aZu.sw();
            }
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aZv);
        }

        @Override
        public Object next() {
        }

        @Override
        public void remove() {
        }

        protected boolean si() {
        }

        protected Iterator sj() {
        }

        protected XMPPropertyInfo sk() {
            return this.aZx;
        }
    }

    class NodeIteratorChildren extends NodeIterator {
        private String aZD;
        private Iterator aZv;
        final XMPIteratorImpl aZy;
        private int index;

        public NodeIteratorChildren(XMPNode xMPNode0, String s) {
            this.index = 0;
            if(xMPNode0.sl().tm()) {
                xMPIteratorImpl0.O00000000(xMPNode0.getName());
            }
            this.aZD = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode0, s, 1);
            this.aZv = xMPNode0.su();
        }

        @Override  // com.adobe.xmp.impl.XMPIteratorImpl$NodeIterator
        public boolean hasNext() {
        }
    }

    private IteratorOptions aZm;
    private String aZn;
    protected boolean aZo;
    protected boolean aZp;
    private Iterator aZq;

    public XMPIteratorImpl(XMPMetaImpl xMPMetaImpl0, String s, String s1, IteratorOptions iteratorOptions0) throws XMPException {
    }

    protected void O00000000(String s) {
        this.aZn = s;
    }

    @Override
    public boolean hasNext() {
        return this.aZq.hasNext();
    }

    @Override
    public Object next() {
    }

    @Override  // com.adobe.xmp.XMPIterator
    public void rL() {
    }

    @Override  // com.adobe.xmp.XMPIterator
    public void rM() {
    }

    @Override
    public void remove() {
    }

    protected IteratorOptions sg() {
    }

    protected String sh() {
        return this.aZn;
    }
}

