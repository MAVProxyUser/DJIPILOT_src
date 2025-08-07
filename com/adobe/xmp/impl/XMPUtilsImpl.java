package com.adobe.xmp.impl;

import com.adobe.xmp.XMPConst;
import com.adobe.xmp.XMPException;
import com.adobe.xmp.XMPMeta;
import com.adobe.xmp.impl.xpath.XMPPathParser;
import com.adobe.xmp.options.PropertyOptions;
import java.util.Iterator;

public class XMPUtilsImpl implements XMPConst {
    static final boolean $assertionsDisabled;
    private static final int baJ;
    private static final int baK;
    private static final int baL;
    private static final int baM;
    private static final int baN;
    private static final int baO;
    private static final String baP;
    private static final String baQ;
    private static final String baR;
    private static final String baS;
    private static final String baT;

    static {
    }

    private static void O00(String s) throws XMPException {
    }

    private static char Wwwwwwwwwwwwwwwwwwwwwwwwwwww(char c) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(char c) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char c, char c1, char c2) {
        return c == c2 || c1 == 0x301D && c == 0x301E || c == 0x301F;
    }

    private static char Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c) throws XMPException {
    }

    private static XMPNode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, PropertyOptions propertyOptions0, XMPMetaImpl xMPMetaImpl0) throws XMPException {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0, String s, String s1, String s2, String s3, boolean z) throws XMPException {
        ParameterAsserts.IIllllllll(s);
        ParameterAsserts.Il(s1);
        ParameterAsserts.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPMeta0);
        if(s2 == null || s2.length() == 0) {
            s2 = "; ";
        }
        if(s3 == null || s3.length() == 0) {
            s3 = "\"";
        }
        XMPNode xMPNode0 = XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((XMPMetaImpl)xMPMeta0).sm(), XMPPathParser.Wwwwwwwwwwww(s, s1), false, null);
        if(xMPNode0 == null) {
            return "";
        }
        if((xMPNode0.sl().isArray()) && !xMPNode0.sl().sP()) {
            XMPUtilsImpl.O00(s2);
            int v = s3.charAt(0);
            int v1 = XMPUtilsImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s3, ((char)v));
            StringBuffer stringBuffer0 = new StringBuffer();
            Iterator iterator0 = xMPNode0.su();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                if(!((XMPNode)object0).sl().tn()) {
                    stringBuffer0.append(XMPUtilsImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((XMPNode)object0).getValue(), ((char)v), ((char)v1), z));
                    if(!iterator0.hasNext()) {
                        continue;
                    }
                    stringBuffer0.append(s2);
                    continue;
                }
                throw new XMPException("Array items must be simple", 4);
            }
            return stringBuffer0.toString();
        }
        throw new XMPException("Named property must be non-alternate array", 4);
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, char c1, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0, XMPMeta xMPMeta1, boolean z, boolean z1, boolean z2) throws XMPException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0, String s, String s1, String s2, PropertyOptions propertyOptions0, boolean z) throws XMPException {
        String s3;
        StringBuilder stringBuilder0;
        ParameterAsserts.IIllllllll(s);
        ParameterAsserts.Il(s1);
        if(s2 != null) {
            ParameterAsserts.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPMeta0);
            XMPNode xMPNode0 = XMPUtilsImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, propertyOptions0, ((XMPMetaImpl)xMPMeta0));
            int v = s2.length();
            int v1 = 0;
            int v2 = 0;
            int v3 = 0;
            while(v1 < v) {
            alab1:
                while(v1 < v) {
                    v3 = s2.charAt(v1);
                    v2 = XMPUtilsImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(((char)v3));
                    switch(v2) {
                        case 0: 
                        case 4: {
                            break alab1;
                        }
                    }
                    ++v1;
                }
                if(v1 >= v) {
                    return;
                }
                int v4 = 1;
                if(v2 == 4) {
                    int v8 = XMPUtilsImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(((char)v3));
                    ++v1;
                    s3 = "";
                    int v9 = v3;
                    while(v1 < v) {
                        v9 = s2.charAt(v1);
                        v2 = XMPUtilsImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(((char)v9));
                        if(v2 == 4 && (XMPUtilsImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((char)v9), ((char)v3), ((char)v8)))) {
                            if(v9 == (v1 + 1 >= v ? 59 : s2.charAt(v1 + 1))) {
                                s3 = s3 + ((char)v9);
                                ++v1;
                                goto label_61;
                            }
                            if(!XMPUtilsImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((char)v9), ((char)v3), ((char)v8))) {
                                stringBuilder0 = new StringBuilder();
                                goto label_58;
                            }
                            v3 = v9;
                            ++v1;
                            goto label_64;
                        }
                        stringBuilder0 = new StringBuilder();
                    label_58:
                        stringBuilder0.append(s3);
                        stringBuilder0.append(((char)v9));
                        s3 = stringBuilder0.toString();
                    label_61:
                        ++v1;
                    }
                    v3 = v9;
                }
                else {
                    int v5 = v3;
                    int v6 = v2;
                    int v7 = v1;
                    while(v7 < v) {
                        v5 = s2.charAt(v7);
                        v6 = XMPUtilsImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(((char)v5));
                        switch(v6) {
                            case 0: 
                            case 4: {
                                goto label_32;
                            }
                        }
                        if(v6 != 2 || !z) {
                            if(v6 != 1 || v7 + 1 >= v) {
                                break;
                            }
                            v5 = s2.charAt(v7 + 1);
                            switch(XMPUtilsImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(((char)v5))) {
                                case 2: {
                                    goto label_31;
                                }
                                case 0: 
                                case 4: {
                                    goto label_32;
                                }
                            }
                            break;
                        label_31:
                            if(!z) {
                                break;
                            }
                        }
                    label_32:
                        ++v7;
                    }
                    s3 = s2.substring(v1, v7);
                    v1 = v7;
                    v2 = v6;
                    v3 = v5;
                }
            label_64:
                while(v4 <= xMPNode0.sr()) {
                    if(s3.equals(xMPNode0.cJ(v4).getValue())) {
                        goto label_69;
                    }
                    ++v4;
                }
                v4 = -1;
            label_69:
                if(v4 >= 0) {
                    continue;
                }
                xMPNode0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new XMPNode("[]", s3, null));
            }
            return;
        }
        throw new XMPException("Parameter must not be null", 4);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0, String s, String s1, boolean z, boolean z1) throws XMPException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, XMPNode xMPNode0, XMPNode xMPNode1, boolean z, boolean z1) throws XMPException {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char c, char c1, char c2) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, XMPNode xMPNode1) throws XMPException {
        int v;
        PropertyOptions propertyOptions0 = xMPNode0.sl();
        if(propertyOptions0.equals(xMPNode1.sl())) {
            return false;
        }
        if(propertyOptions0.sX() == 0) {
            if(!xMPNode0.getValue().equals(xMPNode1.getValue())) {
                return false;
            }
            return xMPNode0.sl().tj() != xMPNode1.sl().tj() ? false : !xMPNode0.sl().tj() || (xMPNode0.cL(1).getValue().equals(xMPNode1.cL(1).getValue()));
        }
        if(propertyOptions0.tl()) {
            if(xMPNode0.sr() != xMPNode1.sr()) {
                return false;
            }
            Iterator iterator0 = xMPNode0.su();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                XMPNode xMPNode2 = XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode1, ((XMPNode)object0).getName(), false);
                if(xMPNode2 != null && (XMPUtilsImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((XMPNode)object0), xMPNode2))) {
                    continue;
                }
                return false;
            }
        }
        else {
            Iterator iterator1 = xMPNode0.su();
            while(iterator1.hasNext()) {
                Object object1 = iterator1.next();
                XMPNode xMPNode3 = (XMPNode)object1;
                Iterator iterator2 = xMPNode1.su();
                while(iterator2.hasNext()) {
                    Object object2 = iterator2.next();
                    if(!XMPUtilsImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode3, ((XMPNode)object2))) {
                        continue;
                    }
                    v = 1;
                    goto label_29;
                }
                v = 0;
            label_29:
                if(v != 0) {
                    continue;
                }
                return false;
            }
        }
        return true;
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, boolean z) {
    }
}

