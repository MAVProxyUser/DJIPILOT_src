package org.dom4j.jaxb;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.ElementModifier;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.SAXModifier;
import org.dom4j.io.XMLWriter;
import org.xml.sax.InputSource;

public class JAXBModifier extends JAXBSupport {
    class JAXBElementModifier implements ElementModifier {
        private JAXBModifier jaxbModifier;
        private JAXBObjectModifier objectModifier;

        public JAXBElementModifier(JAXBModifier jAXBModifier1, JAXBObjectModifier jAXBObjectModifier0) {
            this.jaxbModifier = jAXBModifier1;
            this.objectModifier = jAXBObjectModifier0;
        }

        @Override  // org.dom4j.io.ElementModifier
        public Element modifyElement(Element element0) throws Exception {
        }
    }

    private SAXModifier modifier;
    private HashMap modifiers;
    private OutputFormat outputFormat;
    private boolean pruneElements;
    private XMLWriter xmlWriter;

    public JAXBModifier(String s) {
    }

    public JAXBModifier(String s, ClassLoader classLoader0) {
    }

    public JAXBModifier(String s, ClassLoader classLoader0, OutputFormat outputFormat0) {
    }

    public JAXBModifier(String s, OutputFormat outputFormat0) {
    }

    public void addObjectModifier(String s, JAXBObjectModifier jAXBObjectModifier0) {
    }

    private XMLWriter createXMLWriter() throws IOException {
    }

    private SAXModifier getModifier() {
        if(this.modifier == null) {
            this.modifier = new SAXModifier(this.isPruneElements());
        }
        return this.modifier;
    }

    private XMLWriter getXMLWriter() {
    }

    private SAXModifier installModifier() throws IOException {
    }

    public boolean isPruneElements() {
    }

    public Document modify(File file0) throws DocumentException, IOException {
    }

    public Document modify(File file0, Charset charset0) throws DocumentException, IOException {
    }

    public Document modify(InputStream inputStream0) throws DocumentException, IOException {
    }

    public Document modify(InputStream inputStream0, String s) throws DocumentException, IOException {
    }

    public Document modify(Reader reader0) throws DocumentException, IOException {
    }

    public Document modify(Reader reader0, String s) throws DocumentException, IOException {
        try {
            return this.installModifier().modify(reader0);
        }
        catch(JAXBRuntimeException jAXBRuntimeException0) {
            Throwable throwable0 = jAXBRuntimeException0.getCause();
            throw new DocumentException(throwable0.getMessage(), throwable0);
        }
    }

    public Document modify(String s) throws DocumentException, IOException {
    }

    public Document modify(URL uRL0) throws DocumentException, IOException {
    }

    public Document modify(InputSource inputSource0) throws DocumentException, IOException {
        try {
            return this.installModifier().modify(inputSource0);
        }
        catch(JAXBRuntimeException jAXBRuntimeException0) {
            Throwable throwable0 = jAXBRuntimeException0.getCause();
            throw new DocumentException(throwable0.getMessage(), throwable0);
        }
    }

    public void removeObjectModifier(String s) {
    }

    public void resetObjectModifiers() {
    }

    public void setOutput(File file0) throws IOException {
    }

    public void setOutput(OutputStream outputStream0) throws IOException {
        this.createXMLWriter().setOutputStream(outputStream0);
    }

    public void setOutput(Writer writer0) throws IOException {
        this.createXMLWriter().setWriter(writer0);
    }

    public void setPruneElements(boolean z) {
    }
}

