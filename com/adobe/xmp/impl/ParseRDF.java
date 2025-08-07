package com.adobe.xmp.impl;

import com.adobe.xmp.XMPConst;
import com.adobe.xmp.XMPError;
import com.adobe.xmp.XMPException;
import org.w3c.dom.Node;

public class ParseRDF implements XMPConst, XMPError {
    static final boolean $assertionsDisabled;
    public static final int aYI;
    public static final int aYJ;
    public static final int aYK;
    public static final int aYL;
    public static final int aYM;
    public static final int aYN;
    public static final int aYO;
    public static final int aYP;
    public static final int aYQ;
    public static final int aYR;
    public static final int aYS;
    public static final int aYT;
    public static final int aYU;
    public static final int aYV;
    public static final int aYW;
    public static final int aYX;
    public static final int aYY;
    public static final int aYZ;
    public static final int aZa;
    public static final String aZb;

    static {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, XMPNode xMPNode0, Node node0, boolean z) throws XMPException {
        int v5;
        if(!node0.hasChildNodes()) {
            Node node1 = null;
            int v = 0;
            int v1 = 0;
            int v2 = 0;
            int v3 = 0;
            int v4 = 0;
            while(v < node0.getAttributes().getLength()) {
                Node node2 = node0.getAttributes().item(v);
                if(!"xmlns".equals(node2.getPrefix()) && (node2.getPrefix() != null || !"xmlns".equals(node2.getNodeName()))) {
                    switch(ParseRDF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(node2)) {
                        case 0: {
                            goto label_12;
                        }
                        case 2: {
                            goto label_32;
                        }
                        case 5: {
                            goto label_21;
                        }
                        case 6: {
                            goto label_28;
                        }
                    }
                    throw new XMPException("Unrecognized attribute of empty property element", 202);
                label_12:
                    if(("value".equals(node2.getLocalName())) && ("http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(node2.getNamespaceURI()))) {
                        if(v2 == 0) {
                            node1 = node2;
                            v1 = 1;
                            goto label_32;
                        }
                        throw new XMPException("Empty property element can\'t have both rdf:value and rdf:resource", 203);
                    }
                    if(!"xml:lang".equals(node2.getNodeName())) {
                        v3 = 1;
                        goto label_32;
                    label_21:
                        if(v4 == 0) {
                            if(v1 == 0) {
                                node1 = node2;
                                v2 = 1;
                                goto label_32;
                            }
                            throw new XMPException("Empty property element can\'t have both rdf:value and rdf:resource", 203);
                        }
                        throw new XMPException("Empty property element can\'t have both rdf:resource and rdf:nodeID", 202);
                    label_28:
                        if(v2 == 0) {
                            v4 = 1;
                            goto label_32;
                        }
                        throw new XMPException("Empty property element can\'t have both rdf:resource and rdf:nodeID", 202);
                    }
                }
            label_32:
                ++v;
            }
            String s = "";
            XMPNode xMPNode1 = ParseRDF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPMetaImpl0, xMPNode0, node0, "", z);
            if(v1 != 0 || v2 != 0) {
                if(node1 != null) {
                    s = node1.getNodeValue();
                }
                xMPNode1.setValue(s);
                if(v1 == 0) {
                    xMPNode1.sl().Oooooo(true);
                }
                v5 = 0;
            }
            else if(v3 != 0) {
                v5 = 1;
                xMPNode1.sl().Lllllllllll(true);
            }
            else {
                v5 = 0;
            }
            int v6 = 0;
            while(v6 < node0.getAttributes().getLength()) {
                Node node3 = node0.getAttributes().item(v6);
                if(node3 != node1 && !"xmlns".equals(node3.getPrefix()) && (node3.getPrefix() != null || !"xmlns".equals(node3.getNodeName()))) {
                    switch(ParseRDF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(node3)) {
                        case 0: {
                            goto label_58;
                        }
                        case 5: {
                            goto label_69;
                        }
                        case 2: 
                        case 6: {
                            goto label_73;
                        }
                    }
                    throw new XMPException("Unrecognized attribute of empty property element", 202);
                label_58:
                    String s1 = node3.getNodeName();
                    if(v5 == 0) {
                        ParseRDF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode1, s1, node3.getNodeValue());
                    }
                    else if("xml:lang".equals(s1)) {
                        ParseRDF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode1, "xml:lang", node3.getNodeValue());
                    }
                    else {
                        ParseRDF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPMetaImpl0, xMPNode1, node3, node3.getNodeValue(), false);
                        goto label_73;
                    label_69:
                        ParseRDF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode1, "rdf:resource", node3.getNodeValue());
                    }
                }
            label_73:
                ++v6;
            }
            return;
        }
        throw new XMPException("Nested content not allowed with rdf:resource or property attributes", 202);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, XMPNode xMPNode0, Node node0, boolean z) throws XMPException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, XMPNode xMPNode0, Node node0, boolean z) throws XMPException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, XMPNode xMPNode0, Node node0, boolean z) throws XMPException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, XMPNode xMPNode0, Node node0, boolean z) throws XMPException {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, XMPNode xMPNode0, Node node0, boolean z) throws XMPException {
        int v = 0;
        while(v < node0.getChildNodes().getLength()) {
            Node node1 = node0.getChildNodes().item(v);
            if(!ParseRDF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(node1)) {
                if(node1.getNodeType() == 1) {
                    ParseRDF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPMetaImpl0, xMPNode0, node1, z);
                    goto label_8;
                }
                throw new XMPException("Expected property element node not found", 202);
            }
        label_8:
            ++v;
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, XMPNode xMPNode0, Node node0, boolean z) throws XMPException {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    static XMPMetaImpl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) throws XMPException {
    }

    private static XMPNode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, XMPNode xMPNode0, Node node0, String s, boolean z) throws XMPException {
    }

    private static XMPNode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, String s, String s1) throws XMPException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, XMPNode xMPNode0, Node node0) throws XMPException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, XMPNode xMPNode0, Node node0, boolean z) throws XMPException {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, Node node0) throws XMPException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) throws XMPException {
    }

    private static boolean cF(int v) {
        return v != 8 && !ParseRDF.cG(v) ? ParseRDF.cH(v) ^ 1 : false;
    }

    private static boolean cG(int v) {
    }

    private static boolean cH(int v) {
    }

    private static void rY() throws XMPException {
    }

    private static void rZ() throws XMPException {
    }

    private static void sa() throws XMPException {
    }
}

