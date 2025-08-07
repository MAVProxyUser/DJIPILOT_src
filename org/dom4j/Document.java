package org.dom4j;

import java.util.Map;
import org.xml.sax.EntityResolver;

public interface Document extends Branch {
    Document addComment(String arg1);

    Document addDocType(String arg1, String arg2, String arg3);

    Document addProcessingInstruction(String arg1, String arg2);

    Document addProcessingInstruction(String arg1, Map arg2);

    DocumentType getDocType();

    EntityResolver getEntityResolver();

    Element getRootElement();

    String getXMLEncoding();

    void setDocType(DocumentType arg1);

    void setEntityResolver(EntityResolver arg1);

    void setRootElement(Element arg1);

    void setXMLEncoding(String arg1);
}

