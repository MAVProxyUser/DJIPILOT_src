package org.dom4j.jaxb;

import java.io.File;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.Charset;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.ElementHandler;
import org.dom4j.ElementPath;
import org.dom4j.io.SAXReader;
import org.xml.sax.InputSource;

public class JAXBReader extends JAXBSupport {
    class PruningElementHandler implements ElementHandler {
        @Override  // org.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath0) {
        }

        @Override  // org.dom4j.ElementHandler
        public void onStart(ElementPath elementPath0) {
        }
    }

    class UnmarshalElementHandler implements ElementHandler {
        private JAXBObjectHandler handler;
        private JAXBReader jaxbReader;

        public UnmarshalElementHandler(JAXBReader jAXBReader0, JAXBReader jAXBReader1, JAXBObjectHandler jAXBObjectHandler0) {
        }

        @Override  // org.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath0) {
        }

        @Override  // org.dom4j.ElementHandler
        public void onStart(ElementPath elementPath0) {
        }
    }

    private boolean pruneElements;
    private SAXReader reader;

    public JAXBReader(String s) {
    }

    public JAXBReader(String s, ClassLoader classLoader0) {
    }

    public void addHandler(String s, ElementHandler elementHandler0) {
    }

    public void addObjectHandler(String s, JAXBObjectHandler jAXBObjectHandler0) {
    }

    private SAXReader getReader() {
    }

    public boolean isPruneElements() {
        return this.pruneElements;
    }

    public Document read(File file0) throws DocumentException {
    }

    public Document read(File file0, Charset charset0) throws DocumentException {
    }

    public Document read(InputStream inputStream0) throws DocumentException {
        try {
            return this.getReader().read(inputStream0);
        }
        catch(JAXBRuntimeException jAXBRuntimeException0) {
            Throwable throwable0 = jAXBRuntimeException0.getCause();
            throw new DocumentException(throwable0.getMessage(), throwable0);
        }
    }

    public Document read(InputStream inputStream0, String s) throws DocumentException {
    }

    public Document read(Reader reader0) throws DocumentException {
    }

    public Document read(Reader reader0, String s) throws DocumentException {
        try {
            return this.getReader().read(reader0);
        }
        catch(JAXBRuntimeException jAXBRuntimeException0) {
            Throwable throwable0 = jAXBRuntimeException0.getCause();
            throw new DocumentException(throwable0.getMessage(), throwable0);
        }
    }

    public Document read(String s) throws DocumentException {
    }

    public Document read(URL uRL0) throws DocumentException {
        try {
            return this.getReader().read(uRL0);
        }
        catch(JAXBRuntimeException jAXBRuntimeException0) {
            Throwable throwable0 = jAXBRuntimeException0.getCause();
            throw new DocumentException(throwable0.getMessage(), throwable0);
        }
    }

    public Document read(InputSource inputSource0) throws DocumentException {
    }

    public void removeHandler(String s) {
    }

    public void removeObjectHandler(String s) {
    }

    public void resetHandlers() {
    }

    public void setPruneElements(boolean z) {
        this.pruneElements = z;
        if(z) {
            this.getReader().setDefaultHandler(new PruningElementHandler(this));
        }
    }
}

