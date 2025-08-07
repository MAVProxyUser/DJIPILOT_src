package com.adobe.xmp.impl;

import com.adobe.xmp.XMPException;
import com.adobe.xmp.XMPMeta;
import com.adobe.xmp.options.SerializeOptions;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.Iterator;
import java.util.Set;

public class XMPSerializerRDF {
    private static final String baA;
    private static final String baB;
    private static final String baC;
    static final Set baD;
    private XMPMetaImpl baE;
    private CountOutputStream baF;
    private OutputStreamWriter baG;
    private SerializeOptions baH;
    private int baI;
    private static final int baq;
    private static final String bar;
    private static final String bas;
    private static final String bat;
    private static final String bau;
    private static final String bav;
    private static final String baw;
    private static final String bax;
    private static final String bay;
    private static final String baz;
    private int padding;

    static {
    }

    private boolean Wwwwwwwwwwwwwwwwww(XMPNode xMPNode0) {
        return !xMPNode0.sv() && !xMPNode0.sl().tg() && !xMPNode0.sl().tn() && !"[]".equals(xMPNode0.getName());
    }

    private Object[] Wwwwwwwwwwwwwwwwwww(XMPNode xMPNode0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, int v) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, XMPNode xMPNode0) throws IOException, XMPException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, int v) throws IOException, XMPException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, int v) throws IOException, XMPException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, int v) throws IOException, XMPException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, char c) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, Set set0, int v) throws IOException {
        if(xMPNode0.sl().tm()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPNode0.getValue().substring(0, xMPNode0.getValue().length() - 1), xMPNode0.getName(), set0, v);
        }
        else if(xMPNode0.sl().tl()) {
            Iterator iterator0 = xMPNode0.su();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((XMPNode)object0).getName(), null, set0, v);
            }
        }
        Iterator iterator1 = xMPNode0.su();
        while(iterator1.hasNext()) {
            Object object1 = iterator1.next();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((XMPNode)object1), set0, v);
        }
        Iterator iterator2 = xMPNode0.sw();
        while(iterator2.hasNext()) {
            Object object2 = iterator2.next();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((XMPNode)object2).getName(), null, set0, v);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((XMPNode)object2), set0, v);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, boolean z, int v) throws IOException {
        String s;
        if((z) || (xMPNode0.hasChildren())) {
            this.cQ(v);
            this.write((z ? "<rdf:" : "</rdf:"));
            if(xMPNode0.sl().sP()) {
                s = "Alt";
            }
            else {
                s = xMPNode0.sl().sO() ? "Seq" : "Bag";
            }
            this.write(s);
            this.write((!z || (xMPNode0.hasChildren()) ? ">" : "/>"));
            this.sL();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, boolean z, boolean z1, int v) throws IOException, XMPException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Set set0, int v) throws IOException {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, int v) throws IOException {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPNode xMPNode0, int v, boolean z) throws XMPException, IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0, OutputStream outputStream0, SerializeOptions serializeOptions0) throws XMPException {
    }

    private void cM(int v) throws XMPException, IOException {
    }

    private void cN(int v) throws IOException, XMPException {
        if(this.baE.sm().sr() > 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.baE.sm(), v);
            Iterator iterator0 = this.baE.sm().su();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((XMPNode)object0), v);
            }
            this.cP(v);
            return;
        }
        this.cQ(v + 1);
        this.write("<rdf:Description rdf:about=");
        this.sK();
        this.write("/>");
        this.sL();
    }

    private void cO(int v) throws IOException, XMPException {
    }

    private void cP(int v) throws IOException {
    }

    private void cQ(int v) throws IOException {
        for(int v1 = this.baH.tA() + v; v1 > 0; --v1) {
            this.baG.write("  ");
        }
    }

    protected void sI() throws XMPException {
    }

    private String sJ() throws IOException, XMPException {
        int v = 0;
        if(!this.baH.tq()) {
            this.cQ(0);
            this.write("<?xpacket begin=\"﻿\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?>");
            this.sL();
        }
        if(!this.baH.tr()) {
            this.cQ(0);
            this.write("<x:xmpmeta xmlns:x=\"adobe:ns:meta/\" x:xmptk=\"");
            if(!this.baH.tC()) {
                this.write("Adobe XMP Core 5.1.0-jc003");
            }
            this.write("\">");
            this.sL();
            v = 1;
        }
        this.cQ(v);
        this.write("<rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\">");
        this.sL();
        if(this.baH.tu()) {
            this.cN(v);
        }
        else {
            this.cO(v);
        }
        this.cQ(v);
        this.write("</rdf:RDF>");
        this.sL();
        if(!this.baH.tr()) {
            this.cQ(v - 1);
            this.write("</x:xmpmeta>");
            this.sL();
        }
        String s = "";
        if(!this.baH.tq()) {
            for(int v1 = this.baH.tA(); v1 > 0; --v1) {
                s = s + "  ";
            }
            return s + "<?xpacket end=\"" + ((char)(this.baH.ts() ? 0x72 : 0x77)) + "\"?>";
        }
        return "";
    }

    private void sK() throws IOException {
        this.write(34);
        String s = this.baE.sm().getName();
        if(s != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, true);
        }
        this.write(34);
    }

    private void sL() throws IOException {
    }

    private void write(int v) throws IOException {
    }

    private void write(String s) throws IOException {
    }
}

