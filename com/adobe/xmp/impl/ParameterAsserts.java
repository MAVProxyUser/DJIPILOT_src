package com.adobe.xmp.impl;

import com.adobe.xmp.XMPConst;
import com.adobe.xmp.XMPException;
import com.adobe.xmp.XMPMeta;

class ParameterAsserts implements XMPConst {
    public static void IIlllll(String s) throws XMPException {
    }

    public static void IIllllll(String s) throws XMPException {
    }

    public static void IIlllllll(String s) throws XMPException {
        if(s != null && s.length() != 0) {
            return;
        }
        throw new XMPException("Empty prefix", 4);
    }

    public static void IIllllllll(String s) throws XMPException {
    }

    public static void IIlllllllll(String s) throws XMPException {
    }

    public static void Il(String s) throws XMPException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0) throws XMPException {
    }

    public static void assertNotNull(Object object0) throws XMPException {
        if(object0 != null) {
            if(((object0 instanceof String)) && ((String)object0).length() == 0) {
                throw new XMPException("Parameter must not be null or empty", 4);
            }
            return;
        }
        throw new XMPException("Parameter must not be null", 4);
    }
}

