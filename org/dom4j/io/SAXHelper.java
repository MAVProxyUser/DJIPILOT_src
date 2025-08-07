package org.dom4j.io;

import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.XMLReader;

class SAXHelper {
    private static boolean loggedWarning;

    static {
    }

    public static XMLReader createXMLReader(boolean z) throws SAXException {
    }

    protected static XMLReader createXMLReaderViaJAXP(boolean z, boolean z1) {
    }

    protected static boolean isVerboseErrorReporting() {
    }

    public static boolean setParserFeature(XMLReader xMLReader0, String s, boolean z) {
        try {
            xMLReader0.setFeature(s, z);
            return true;
        }
        catch(SAXNotSupportedException | SAXNotRecognizedException unused_ex) {
            return false;
        }
    }

    public static boolean setParserProperty(XMLReader xMLReader0, String s, Object object0) {
    }
}

