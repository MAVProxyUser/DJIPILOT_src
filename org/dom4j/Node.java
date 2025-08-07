package org.dom4j;

import java.io.IOException;
import java.io.Writer;
import java.util.List;

public interface Node extends Cloneable {
    public static final short ANY_NODE;
    public static final short ATTRIBUTE_NODE;
    public static final short CDATA_SECTION_NODE;
    public static final short COMMENT_NODE;
    public static final short DOCUMENT_NODE;
    public static final short DOCUMENT_TYPE_NODE;
    public static final short ELEMENT_NODE;
    public static final short ENTITY_REFERENCE_NODE;
    public static final short MAX_NODE_TYPE;
    public static final short NAMESPACE_NODE;
    public static final short PROCESSING_INSTRUCTION_NODE;
    public static final short TEXT_NODE;
    public static final short UNKNOWN_NODE;

    void accept(Visitor arg1);

    String asXML();

    Node asXPathResult(Element arg1);

    @Override
    Object clone();

    XPath createXPath(String arg1) throws InvalidXPathException;

    Node detach();

    Document getDocument();

    String getName();

    short getNodeType();

    String getNodeTypeName();

    Element getParent();

    String getPath();

    String getPath(Element arg1);

    String getStringValue();

    String getText();

    String getUniquePath();

    String getUniquePath(Element arg1);

    boolean hasContent();

    boolean isReadOnly();

    boolean matches(String arg1);

    Number numberValueOf(String arg1);

    List selectNodes(String arg1);

    List selectNodes(String arg1, String arg2);

    List selectNodes(String arg1, String arg2, boolean arg3);

    Object selectObject(String arg1);

    Node selectSingleNode(String arg1);

    void setDocument(Document arg1);

    void setName(String arg1);

    void setParent(Element arg1);

    void setText(String arg1);

    boolean supportsParent();

    String valueOf(String arg1);

    void write(Writer arg1) throws IOException;
}

