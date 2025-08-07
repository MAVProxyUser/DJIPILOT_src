package org.dom4j.io;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.List;
import java.util.Map;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.DTDHandler;
import org.xml.sax.SAXException;
import org.xml.sax.ext.DeclHandler;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.DefaultHandler;

public class SAXEventRecorder extends DefaultHandler implements Externalizable, DTDHandler, DeclHandler, LexicalHandler {
    static class SAXEvent implements Externalizable {
        static final byte ATTRIBUTE_DECL;
        static final byte CHARACTERS;
        static final byte COMMENT;
        static final byte ELEMENT_DECL;
        static final byte END_CDATA;
        static final byte END_DOCUMENT;
        static final byte END_DTD;
        static final byte END_ELEMENT;
        static final byte END_ENTITY;
        static final byte END_PREFIX_MAPPING;
        static final byte EXTERNAL_ENTITY_DECL;
        static final byte INTERNAL_ENTITY_DECL;
        static final byte PROCESSING_INSTRUCTION;
        static final byte START_CDATA;
        static final byte START_DOCUMENT;
        static final byte START_DTD;
        static final byte START_ELEMENT;
        static final byte START_ENTITY;
        static final byte START_PREFIX_MAPPING;
        protected byte event;
        protected List parms;
        public static final long serialVersionUID;

        public SAXEvent() {
        }

        SAXEvent(byte b) {
        }

        void addParm(Object object0) {
        }

        Object getParm(int v) {
        }

        @Override
        public void readExternal(ObjectInput objectInput0) throws ClassNotFoundException, IOException {
            this.event = objectInput0.readByte();
            if(objectInput0.readByte() != 2) {
                this.parms = (List)objectInput0.readObject();
            }
        }

        @Override
        public void writeExternal(ObjectOutput objectOutput0) throws IOException {
            objectOutput0.writeByte(((int)this.event));
            if(this.parms == null) {
                objectOutput0.writeByte(2);
                return;
            }
            objectOutput0.writeByte(1);
            objectOutput0.writeObject(this.parms);
        }
    }

    private static final String EMPTY_STRING;
    private static final byte NULL;
    private static final byte OBJECT;
    private static final byte STRING;
    private static final String XMLNS;
    private List events;
    private Map prefixMappings;
    public static final long serialVersionUID;

    @Override  // org.xml.sax.ext.DeclHandler
    public void attributeDecl(String s, String s1, String s2, String s3, String s4) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void characters(char[] arr_c, int v, int v1) throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void comment(char[] arr_c, int v, int v1) throws SAXException {
    }

    @Override  // org.xml.sax.ext.DeclHandler
    public void elementDecl(String s, String s1) throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void endCDATA() throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void endDTD() throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endDocument() throws SAXException {
        SAXEvent sAXEventRecorder$SAXEvent0 = new SAXEvent(5);
        this.events.add(sAXEventRecorder$SAXEvent0);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endElement(String s, String s1, String s2) throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void endEntity(String s) throws SAXException {
        SAXEvent sAXEventRecorder$SAXEvent0 = new SAXEvent(12);
        sAXEventRecorder$SAXEvent0.addParm(s);
        this.events.add(sAXEventRecorder$SAXEvent0);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endPrefixMapping(String s) throws SAXException {
        SAXEvent sAXEventRecorder$SAXEvent0 = new SAXEvent(3);
        sAXEventRecorder$SAXEvent0.addParm(s);
        this.events.add(sAXEventRecorder$SAXEvent0);
    }

    @Override  // org.xml.sax.ext.DeclHandler
    public void externalEntityDecl(String s, String s1, String s2) throws SAXException {
    }

    @Override  // org.xml.sax.ext.DeclHandler
    public void internalEntityDecl(String s, String s1) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void processingInstruction(String s, String s1) throws SAXException {
    }

    @Override
    public void readExternal(ObjectInput objectInput0) throws ClassNotFoundException, IOException {
    }

    public void replay(ContentHandler contentHandler0) throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void startCDATA() throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void startDTD(String s, String s1, String s2) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startDocument() throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void startEntity(String s) throws SAXException {
        SAXEvent sAXEventRecorder$SAXEvent0 = new SAXEvent(11);
        sAXEventRecorder$SAXEvent0.addParm(s);
        this.events.add(sAXEventRecorder$SAXEvent0);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startPrefixMapping(String s, String s1) throws SAXException {
    }

    @Override
    public void writeExternal(ObjectOutput objectOutput0) throws IOException {
    }
}

