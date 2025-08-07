package com.adobe.xmp.impl;

import com.adobe.xmp.XMPException;
import com.adobe.xmp.options.PropertyOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class XMPNode implements Comparable {
    static final boolean $assertionsDisabled;
    private XMPNode aZS;
    private List aZT;
    private PropertyOptions aZU;
    private boolean aZV;
    private boolean aZW;
    private boolean aZX;
    private boolean aZY;
    private List children;
    private String name;
    private String value;

    static {
    }

    public XMPNode(String s, PropertyOptions propertyOptions0) {
    }

    public XMPNode(String s, String s1, PropertyOptions propertyOptions0) {
    }

    private void O000(String s) throws XMPException {
        if(!"[]".equals(s) && this.O00000(s) != null) {
            throw new XMPException("Duplicate \'" + s + "\' qualifier", 203);
        }
    }

    private void O0000(String s) throws XMPException {
    }

    public XMPNode O00000(String s) {
    }

    public XMPNode O000000(String s) {
    }

    public void QQO(boolean z) {
        this.aZX = z;
    }

    public void QQOO(boolean z) {
    }

    public void QQOOO(boolean z) {
    }

    public String QQOOOO(boolean z) {
        StringBuffer stringBuffer0 = new StringBuffer(0x200);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuffer0, z, 0, 0);
        return stringBuffer0.toString();
    }

    public void Sssssssssss(boolean z) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) {
        try {
            Iterator iterator0 = this.su();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                xMPNode0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((XMPNode)((XMPNode)object0).clone()));
            }
            Iterator iterator1 = this.sw();
            while(true) {
                if(!iterator1.hasNext()) {
                    return;
                }
                Object object1 = iterator1.next();
                xMPNode0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((XMPNode)((XMPNode)object1).clone()));
            }
        }
        catch(XMPException unused_ex) {
            return;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) throws XMPException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, XMPNode xMPNode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, XMPNode xMPNode0) throws XMPException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) throws XMPException {
        this.O0000(xMPNode0.getName());
        xMPNode0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.getChildren().add(xMPNode0);
    }

    private XMPNode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s) {
        if(list0 != null) {
            for(Object object0: list0) {
                XMPNode xMPNode0 = (XMPNode)object0;
                if(!xMPNode0.getName().equals(s)) {
                    continue;
                }
                return xMPNode0;
            }
        }
        return null;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuffer stringBuffer0, boolean z, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyOptions propertyOptions0) {
    }

    public XMPNode cJ(int v) {
    }

    public void cK(int v) {
    }

    public XMPNode cL(int v) {
    }

    public void clear() {
    }

    @Override
    public Object clone() {
    }

    @Override
    public int compareTo(Object object0) {
    }

    private List getChildren() {
        if(this.children == null) {
            this.children = new ArrayList(0);
        }
        return this.children;
    }

    public String getName() {
    }

    public String getValue() {
    }

    public boolean hasChildren() {
    }

    public boolean isAlias() {
    }

    public boolean isImplicit() {
    }

    private boolean sA() {
    }

    public List sB() {
    }

    private List sC() {
        if(this.aZT == null) {
            this.aZT = new ArrayList(0);
        }
        return this.aZT;
    }

    public void setName(String s) {
    }

    public void setValue(String s) {
        this.value = s;
    }

    public PropertyOptions sl() {
    }

    public XMPNode so() {
    }

    public void sort() {
    }

    protected void sp() {
        if(this.children.isEmpty()) {
            this.children = null;
        }
    }

    public void sq() {
    }

    public int sr() {
    }

    public int ss() {
    }

    public void st() {
        PropertyOptions propertyOptions0 = this.sl();
        propertyOptions0.Ooooo(false);
        propertyOptions0.Ooo(false);
        propertyOptions0.Llllllllllll(false);
        this.aZT = null;
    }

    public Iterator su() {
    }

    public boolean sv() {
    }

    public Iterator sw() {

        class com.adobe.xmp.impl.XMPNode.1 implements Iterator {
            final XMPNode aZZ;
            final Iterator val$it;

            com.adobe.xmp.impl.XMPNode.1(XMPNode xMPNode0, Iterator iterator0) {
            }

            @Override
            public boolean hasNext() {
            }

            @Override
            public Object next() {
            }

            @Override
            public void remove() {
            }
        }

    }

    public boolean sx() {
    }

    public boolean sy() {
    }

    private boolean sz() {
    }
}

