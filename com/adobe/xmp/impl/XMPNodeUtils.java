package com.adobe.xmp.impl;

import com.adobe.xmp.XMPConst;
import com.adobe.xmp.XMPException;
import com.adobe.xmp.impl.xpath.XMPPath;
import com.adobe.xmp.impl.xpath.XMPPathSegment;
import com.adobe.xmp.options.PropertyOptions;
import java.util.Iterator;

public class XMPNodeUtils implements XMPConst {
    static final boolean $assertionsDisabled;
    static final int baa;
    static final int bab;
    static final int bac;
    static final int bad;
    static final int bae;
    static final int baf;

    static {
    }

    static String Kkkkk(Object object0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) {
        if((xMPNode0.sl().sP()) && (xMPNode0.hasChildren())) {
            int v = 0;
            Iterator iterator0 = xMPNode0.su();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                if(!((XMPNode)object0).sl().tj()) {
                    continue;
                }
                v = 1;
                break;
            }
            if(v != 0) {
                xMPNode0.sl().Lllllll(true);
                XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode0);
            }
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) {
        if(!xMPNode0.sl().sQ()) {
            return;
        }
        for(int v = 2; v <= xMPNode0.sr(); ++v) {
            XMPNode xMPNode1 = xMPNode0.cJ(v);
            if((xMPNode1.sv()) && ("x-default".equals(xMPNode1.cL(1).getValue()))) {
                try {
                    xMPNode0.cK(v);
                    xMPNode0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, xMPNode1);
                }
                catch(XMPException unused_ex) {
                }
                if(v != 2) {
                    return;
                }
                xMPNode0.cJ(2).setValue(xMPNode1.getValue());
                return;
            }
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) {
    }

    static Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s, String s1) throws XMPException {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s, boolean z) throws XMPException {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s, String s1) throws XMPException {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s, String s1) throws XMPException {
    }

    private static XMPNode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s, boolean z) throws XMPException {
        XMPNode xMPNode1 = xMPNode0.O00000(s);
        if(xMPNode1 == null && (z)) {
            xMPNode1 = new XMPNode(s, null);
            xMPNode1.QQOOO(true);
            xMPNode0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode1);
        }
        return xMPNode1;
    }

    static XMPNode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s, boolean z) throws XMPException {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s) throws XMPException {
        if(xMPNode0.sl().isArray()) {
            for(int v = 1; v <= xMPNode0.sr(); ++v) {
                XMPNode xMPNode1 = xMPNode0.cJ(v);
                if((xMPNode1.sv()) && ("xml:lang".equals(xMPNode1.cL(1).getName())) && (s.equals(xMPNode1.cL(1).getValue()))) {
                    return v;
                }
            }
            return -1;
        }
        throw new XMPException("Language item must be used on array", 102);
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s, String s1, int v) throws XMPException {
    }

    static XMPNode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, XMPPath xMPPath0, boolean z, PropertyOptions propertyOptions0) throws XMPException {
        XMPNode xMPNode2;
        if(xMPPath0 != null && xMPPath0.size() != 0) {
            XMPNode xMPNode1 = XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode0, xMPPath0.cR(0).getName(), z);
            if(xMPNode1 == null) {
                return null;
            }
            if(xMPNode1.isImplicit()) {
                xMPNode1.QQOOO(false);
                xMPNode2 = xMPNode1;
            }
            else {
                xMPNode2 = null;
            }
            XMPNode xMPNode3 = xMPNode2;
            XMPNode xMPNode4 = xMPNode1;
            int v = 1;
            try {
                while(true) {
                label_12:
                    if(v >= xMPPath0.size()) {
                        goto label_34;
                    }
                    xMPNode4 = XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode4, xMPPath0.cR(v), z);
                    if(xMPNode4 == null) {
                        if(z) {
                            XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode3);
                        }
                        return null;
                    }
                    if(xMPNode4.isImplicit()) {
                        xMPNode4.QQOOO(false);
                        if(v == 1 && (xMPPath0.cR(1).isAlias()) && xMPPath0.cR(1).sN() != 0) {
                            xMPNode4.sl().Wwwwwwwwwwwwwwwwww(xMPPath0.cR(1).sN(), true);
                        }
                        else if(v < xMPPath0.size() - 1 && xMPPath0.cR(v).sM() == 1 && !xMPNode4.sl().tn()) {
                            xMPNode4.sl().Lllllllllll(true);
                        }
                        break;
                    }
                    ++v;
                }
            }
            catch(XMPException xMPException0) {
                if(xMPNode3 != null) {
                    XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode3);
                }
                throw xMPException0;
            }
            if(xMPNode3 == null) {
                xMPNode3 = xMPNode4;
            }
            ++v;
            goto label_12;
        label_34:
            if(xMPNode3 != null) {
                xMPNode4.sl().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(propertyOptions0);
                xMPNode4.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode4.sl());
            }
            return xMPNode4;
        }
        throw new XMPException("Empty XMPPath", 102);
    }

    private static XMPNode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, XMPPathSegment xMPPathSegment0, boolean z) throws XMPException {
    }

    static XMPNode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s, String s1, boolean z) throws XMPException {
    }

    static XMPNode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s, boolean z) throws XMPException {
        return XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode0, s, null, z);
    }

    static PropertyOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyOptions propertyOptions0, Object object0) throws XMPException {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, Object object0) {
    }
}

