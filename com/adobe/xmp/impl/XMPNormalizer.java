package com.adobe.xmp.impl;

import com.adobe.xmp.XMPException;
import com.adobe.xmp.XMPMeta;
import com.adobe.xmp.options.ParseOptions;
import com.adobe.xmp.options.PropertyOptions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class XMPNormalizer {
    private static Map bag;

    static {
    }

    private static void Wwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) throws XMPException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) throws XMPException {
        if(xMPNode0 != null && (xMPNode0.sl().isArray())) {
            xMPNode0.sl().Lllllllll(true).Llllllll(true).Lllllll(true);
            Iterator iterator0 = xMPNode0.su();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                XMPNode xMPNode1 = (XMPNode)object0;
                if(!xMPNode1.sl().tn()) {
                    if(xMPNode1.sl().tj()) {
                        continue;
                    }
                    String s = xMPNode1.getValue();
                    if(s == null || s.length() == 0) {
                        goto label_13;
                    }
                    xMPNode1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new XMPNode("xml:lang", "x-repair", null));
                    continue;
                }
            label_13:
                iterator0.remove();
            }
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) throws XMPException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) throws XMPException {
    }

    static XMPMeta Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, ParseOptions parseOptions0) throws XMPException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0, XMPNode xMPNode0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0) throws XMPException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, XMPNode xMPNode1, boolean z) throws XMPException {
        if((xMPNode0.getValue().equals(xMPNode1.getValue())) && xMPNode0.sr() == xMPNode1.sr()) {
            if(!z && (!xMPNode0.getName().equals(xMPNode1.getName()) || !xMPNode0.sl().equals(xMPNode1.sl()) || xMPNode0.ss() != xMPNode1.ss())) {
                throw new XMPException("Mismatch between alias and base nodes", 203);
            }
            Iterator iterator0 = xMPNode0.su();
            Iterator iterator1 = xMPNode1.su();
            while((iterator0.hasNext()) && (iterator1.hasNext())) {
                Object object0 = iterator0.next();
                Object object1 = iterator1.next();
                XMPNormalizer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((XMPNode)object0), ((XMPNode)object1), false);
            }
            Iterator iterator2 = xMPNode0.sw();
            Iterator iterator3 = xMPNode1.sw();
            while((iterator2.hasNext()) && (iterator3.hasNext())) {
                Object object2 = iterator2.next();
                Object object3 = iterator3.next();
                XMPNormalizer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((XMPNode)object2), ((XMPNode)object3), false);
            }
            return;
        }
        throw new XMPException("Mismatch between alias and base nodes", 203);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, ParseOptions parseOptions0) throws XMPException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterator iterator0, XMPNode xMPNode0, XMPNode xMPNode1) throws XMPException {
    }

    private static void sD() {
        XMPNormalizer.bag = new HashMap();
        PropertyOptions propertyOptions0 = new PropertyOptions();
        propertyOptions0.Llllllllll(true);
        XMPNormalizer.bag.put("dc:contributor", propertyOptions0);
        XMPNormalizer.bag.put("dc:language", propertyOptions0);
        XMPNormalizer.bag.put("dc:publisher", propertyOptions0);
        XMPNormalizer.bag.put("dc:relation", propertyOptions0);
        XMPNormalizer.bag.put("dc:subject", propertyOptions0);
        XMPNormalizer.bag.put("dc:type", propertyOptions0);
        PropertyOptions propertyOptions1 = new PropertyOptions();
        propertyOptions1.Llllllllll(true);
        propertyOptions1.Lllllllll(true);
        XMPNormalizer.bag.put("dc:creator", propertyOptions1);
        XMPNormalizer.bag.put("dc:date", propertyOptions1);
        PropertyOptions propertyOptions2 = new PropertyOptions();
        propertyOptions2.Llllllllll(true);
        propertyOptions2.Lllllllll(true);
        propertyOptions2.Llllllll(true);
        propertyOptions2.Lllllll(true);
        XMPNormalizer.bag.put("dc:description", propertyOptions2);
        XMPNormalizer.bag.put("dc:rights", propertyOptions2);
        XMPNormalizer.bag.put("dc:title", propertyOptions2);
    }
}

