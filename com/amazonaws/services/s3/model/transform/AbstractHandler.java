package com.amazonaws.services.s3.model.transform;

import java.util.Iterator;
import java.util.LinkedList;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

abstract class AbstractHandler extends DefaultHandler {
    private final LinkedList context;
    private final StringBuilder text;

    protected final boolean atTopLevel() {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public final void characters(char[] arr_c, int v, int v1) {
    }

    protected abstract void doEndElement(String arg1, String arg2, String arg3);

    protected abstract void doStartElement(String arg1, String arg2, String arg3, Attributes arg4);

    @Override  // org.xml.sax.helpers.DefaultHandler
    public final void endElement(String s, String s1, String s2) {
    }

    protected final String getText() {
        return this.text.toString();
    }

    protected final boolean in(String[] arr_s) {
        if(arr_s.length != this.context.size()) {
            return false;
        }
        Iterator iterator0 = this.context.iterator();
        for(int v = 0; iterator0.hasNext(); ++v) {
            Object object0 = iterator0.next();
            String s = arr_s[v];
            if(!s.equals("*") && !s.equals(((String)object0))) {
                return false;
            }
        }
        return true;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public final void startElement(String s, String s1, String s2, Attributes attributes0) {
    }
}

