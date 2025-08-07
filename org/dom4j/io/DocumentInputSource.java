package org.dom4j.io;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import org.dom4j.Document;
import org.xml.sax.InputSource;

class DocumentInputSource extends InputSource {
    private Document document;

    public DocumentInputSource() {
    }

    public DocumentInputSource(Document document0) {
    }

    @Override  // org.xml.sax.InputSource
    public Reader getCharacterStream() {
        try {
            StringWriter stringWriter0 = new StringWriter();
            XMLWriter xMLWriter0 = new XMLWriter(stringWriter0);
            xMLWriter0.write(this.document);
            xMLWriter0.flush();
            return new StringReader(stringWriter0.toString());
        }
        catch(IOException iOException0) {
            return new Reader(iOException0) {
                final IOException val$e;

                @Override
                public void close() throws IOException {
                }

                @Override
                public int read(char[] arr_c, int v, int v1) throws IOException {
                }
            };
        }
    }

    public Document getDocument() {
        return this.document;
    }

    @Override  // org.xml.sax.InputSource
    public void setCharacterStream(Reader reader0) throws UnsupportedOperationException {
    }

    public void setDocument(Document document0) {
        this.document = document0;
        this.setSystemId(document0.getName());
    }
}

