package com.adobe.xmp.impl;

import com.adobe.xmp.XMPConst;
import com.adobe.xmp.XMPDateTime;
import com.adobe.xmp.XMPException;
import com.adobe.xmp.XMPIterator;
import com.adobe.xmp.XMPMeta;
import com.adobe.xmp.XMPPathFactory;
import com.adobe.xmp.impl.xpath.XMPPath;
import com.adobe.xmp.impl.xpath.XMPPathParser;
import com.adobe.xmp.options.IteratorOptions;
import com.adobe.xmp.options.ParseOptions;
import com.adobe.xmp.options.PropertyOptions;
import com.adobe.xmp.properties.XMPProperty;
import java.util.Calendar;

public class XMPMetaImpl implements XMPConst, XMPMeta {
    static final boolean $assertionsDisabled;
    private static final int aZE;
    private static final int aZF;
    private static final int aZG;
    private static final int aZH;
    private static final int aZI;
    private static final int aZJ;
    private static final int aZK;
    private static final int aZL;
    private XMPNode aZM;
    private String aZN;

    static {
    }

    public XMPMetaImpl() {
    }

    public XMPMetaImpl(XMPNode xMPNode0) {
        this.aZN = null;
        this.aZM = xMPNode0;
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Illllllllllllllll(String s) {
    }

    public void O0000000(String s) {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public String Wwwwwwwwwwwwwwwwwww(String s, String s1) throws XMPException {
        return (String)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, 0);
    }

    @Override  // com.adobe.xmp.XMPMeta
    public byte[] Wwwwwwwwwwwwwwwwwwww(String s, String s1) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public Calendar Wwwwwwwwwwwwwwwwwwwww(String s, String s1) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public XMPDateTime Wwwwwwwwwwwwwwwwwwwwww(String s, String s1) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public Double Wwwwwwwwwwwwwwwwwwwwwww(String s, String s1) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public Long Wwwwwwwwwwwwwwwwwwwwwwww(String s, String s1) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public Integer Wwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public Boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1) {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public XMPProperty Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) throws XMPException {

        class com.adobe.xmp.impl.XMPMetaImpl.1 implements XMPProperty {
            final XMPNode aZO;
            final XMPMetaImpl aZP;

            com.adobe.xmp.impl.XMPMetaImpl.1(XMPMetaImpl xMPMetaImpl0, XMPNode xMPNode0) {
            }

            @Override  // com.adobe.xmp.properties.XMPProperty
            public String getLanguage() {
            }

            @Override  // com.adobe.xmp.properties.XMPProperty
            public String getValue() {
            }

            @Override  // com.adobe.xmp.properties.XMPProperty
            public PropertyOptions sl() {
            }

            @Override
            public String toString() {
                return this.aZO.getValue().toString();
            }
        }

    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1) {
        try {
            ParameterAsserts.IIllllllll(s);
            ParameterAsserts.IIlllllllll(s1);
            XMPPath xMPPath0 = XMPPathParser.Wwwwwwwwwwww(s, s1);
            XMPNode xMPNode0 = XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aZM, xMPPath0, false, null);
            if(xMPNode0 != null) {
                XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode0);
            }
        }
        catch(XMPException unused_ex) {
        }
    }

    @Override  // com.adobe.xmp.XMPMeta
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1) throws XMPException {
    }

    protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public XMPProperty Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1) throws XMPException {
    }

    protected XMPProperty Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v) throws XMPException {

        class com.adobe.xmp.impl.XMPMetaImpl.2 implements XMPProperty {
            final XMPMetaImpl aZP;
            final XMPNode aZQ;
            final Object val$value;

            com.adobe.xmp.impl.XMPMetaImpl.2(Object object0, XMPNode xMPNode0) {
                XMPMetaImpl.this = xMPMetaImpl0;
                this.val$value = object0;
                this.aZQ = xMPNode0;
                super();
            }

            @Override  // com.adobe.xmp.properties.XMPProperty
            public String getLanguage() {
                return null;
            }

            @Override  // com.adobe.xmp.properties.XMPProperty
            public String getValue() {
            }

            @Override  // com.adobe.xmp.properties.XMPProperty
            public PropertyOptions sl() {
            }

            @Override
            public String toString() {
                return this.val$value.toString();
            }
        }

    }

    @Override  // com.adobe.xmp.XMPMeta
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
        try {
            ParameterAsserts.IIllllllll(s);
            ParameterAsserts.IIlllll(s1);
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1 + XMPPathFactory.Wwwwwwwwwwwwwwwwww(s2, s3));
        }
        catch(XMPException unused_ex) {
            return false;
        }
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4) throws XMPException {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, s2, s3, s4, null);
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4, PropertyOptions propertyOptions0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v) {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public XMPProperty Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v) {
        try {
            ParameterAsserts.IIllllllll(s);
            ParameterAsserts.Il(s1);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(s, XMPPathFactory.Wwwwwwwwwwwwwwwwwwwwwwwwww(s1, v));
        }
        catch(XMPException unused_ex) {
        }
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, String s2) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, String s2, PropertyOptions propertyOptions0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4, PropertyOptions propertyOptions0) throws XMPException {
    }

    private Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, XMPNode xMPNode0) throws XMPException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, int v, String s, PropertyOptions propertyOptions0, boolean z) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public XMPIterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IteratorOptions iteratorOptions0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public XMPIterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, IteratorOptions iteratorOptions0) throws XMPException {
        return new XMPIteratorImpl(this, s, s1, iteratorOptions0);
    }

    @Override  // com.adobe.xmp.XMPMeta
    public XMPProperty Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public XMPProperty Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) throws XMPException {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, Object object0, PropertyOptions propertyOptions0, boolean z) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParseOptions parseOptions0) throws XMPException {
        if(parseOptions0 == null) {
            parseOptions0 = new ParseOptions();
        }
        XMPNormalizer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, parseOptions0);
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, double f) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, double f, PropertyOptions propertyOptions0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, PropertyOptions propertyOptions0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, String s2) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, String s2, PropertyOptions propertyOptions0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, long v) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, long v, PropertyOptions propertyOptions0) throws XMPException {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, new Long(v), propertyOptions0);
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, XMPDateTime xMPDateTime0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, XMPDateTime xMPDateTime0, PropertyOptions propertyOptions0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, PropertyOptions propertyOptions0, String s2, PropertyOptions propertyOptions1) throws XMPException {
        ParameterAsserts.IIllllllll(s);
        ParameterAsserts.Il(s1);
        if(propertyOptions0 == null) {
            propertyOptions0 = new PropertyOptions();
        }
        if(propertyOptions0.tp()) {
            PropertyOptions propertyOptions2 = XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(propertyOptions0, null);
            XMPPath xMPPath0 = XMPPathParser.Wwwwwwwwwwww(s, s1);
            XMPNode xMPNode0 = XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aZM, xMPPath0, false, null);
            if(xMPNode0 != null) {
                if(xMPNode0.sl().isArray()) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode0, -1, s2, propertyOptions1, true);
                    return;
                }
                throw new XMPException("The named property is not an array", 102);
            }
            if(propertyOptions2.isArray()) {
                xMPNode0 = XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aZM, xMPPath0, true, propertyOptions2);
                if(xMPNode0 != null) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode0, -1, s2, propertyOptions1, true);
                    return;
                }
                throw new XMPException("Failure creating array node", 102);
            }
            throw new XMPException("Explicit arrayOptions required to create new array", 103);
        }
        throw new XMPException("Only array form flags allowed for arrayOptions", 103);
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Object object0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Object object0, PropertyOptions propertyOptions0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4) throws XMPException {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, s2, s3, s4, null);
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4, PropertyOptions propertyOptions0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Calendar calendar0) throws XMPException {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, calendar0, null);
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Calendar calendar0, PropertyOptions propertyOptions0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z, PropertyOptions propertyOptions0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, byte[] arr_b) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, byte[] arr_b, PropertyOptions propertyOptions0) throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public Object clone() {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public XMPIterator rN() throws XMPException {
    }

    @Override  // com.adobe.xmp.XMPMeta
    public String rO() {
        return this.aZM.getName() == null ? "" : this.aZM.getName();
    }

    @Override  // com.adobe.xmp.XMPMeta
    public String rP() {
        return this.aZN;
    }

    @Override  // com.adobe.xmp.XMPMeta
    public String rQ() {
        return this.sm().QQOOOO(true);
    }

    public XMPNode sm() {
        return this.aZM;
    }

    @Override  // com.adobe.xmp.XMPMeta
    public void sort() {
    }
}

