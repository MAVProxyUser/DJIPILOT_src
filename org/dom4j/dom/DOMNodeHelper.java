package org.dom4j.dom;

import java.util.List;
import org.dom4j.Branch;
import org.dom4j.CharacterData;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

public class DOMNodeHelper {
    public static class EmptyNodeList implements NodeList {
        @Override  // org.w3c.dom.NodeList
        public int getLength() {
        }

        @Override  // org.w3c.dom.NodeList
        public Node item(int v) {
        }
    }

    static final boolean $assertionsDisabled;
    public static final NodeList EMPTY_NODE_LIST;

    static {
    }

    public static Node appendChild(org.dom4j.Node node0, Node node1) throws DOMException {
    }

    public static void appendData(CharacterData characterData0, String s) throws DOMException {
        if(!characterData0.isReadOnly()) {
            String s1 = characterData0.getText();
            if(s1 == null) {
                characterData0.setText(s);
                return;
            }
            characterData0.setText(s1 + s);
            return;
        }
        throw new DOMException(7, "CharacterData node is read only: " + characterData0);
    }

    public static void appendElementsByTagName(List list0, Branch branch0, String s) {
    }

    public static void appendElementsByTagNameNS(List list0, Branch branch0, String s, String s1) {
    }

    public static Attr asDOMAttr(org.dom4j.Node node0) {
    }

    public static Document asDOMDocument(org.dom4j.Document document0) {
    }

    public static DocumentType asDOMDocumentType(org.dom4j.DocumentType documentType0) {
        if(documentType0 == null) {
            return null;
        }
        if((documentType0 instanceof DocumentType)) {
            return (DocumentType)documentType0;
        }
        DOMNodeHelper.notSupported();
        return null;
    }

    public static Element asDOMElement(org.dom4j.Node node0) {
        if(node0 == null) {
            return null;
        }
        if((node0 instanceof Element)) {
            return (Element)node0;
        }
        DOMNodeHelper.notSupported();
        return null;
    }

    public static Node asDOMNode(org.dom4j.Node node0) {
    }

    public static Text asDOMText(CharacterData characterData0) {
    }

    public static Node cloneNode(org.dom4j.Node node0, boolean z) {
    }

    public static NodeList createNodeList(List list0) {

        class org.dom4j.dom.DOMNodeHelper.1 implements NodeList {
            final List val$list;

            org.dom4j.dom.DOMNodeHelper.1(List list0) {
            }

            @Override  // org.w3c.dom.NodeList
            public int getLength() {
            }

            @Override  // org.w3c.dom.NodeList
            public Node item(int v) {
            }
        }

    }

    public static void deleteData(CharacterData characterData0, int v, int v1) throws DOMException {
    }

    public static NamedNodeMap getAttributes(org.dom4j.Node node0) {
    }

    public static NodeList getChildNodes(org.dom4j.Node node0) {
    }

    public static String getData(CharacterData characterData0) throws DOMException {
    }

    public static Node getFirstChild(org.dom4j.Node node0) {
    }

    public static Node getLastChild(org.dom4j.Node node0) {
    }

    public static int getLength(CharacterData characterData0) {
    }

    public static String getLocalName(org.dom4j.Node node0) {
    }

    public static String getNamespaceURI(org.dom4j.Node node0) {
    }

    public static Node getNextSibling(org.dom4j.Node node0) {
    }

    public static String getNodeValue(org.dom4j.Node node0) throws DOMException {
    }

    public static Document getOwnerDocument(org.dom4j.Node node0) {
    }

    public static Node getParentNode(org.dom4j.Node node0) {
    }

    public static String getPrefix(org.dom4j.Node node0) {
    }

    public static Node getPreviousSibling(org.dom4j.Node node0) {
    }

    public static boolean hasAttributes(org.dom4j.Node node0) {
    }

    public static boolean hasChildNodes(org.dom4j.Node node0) {
    }

    public static Node insertBefore(org.dom4j.Node node0, Node node1, Node node2) throws DOMException {
        if((node0 instanceof Branch)) {
            List list0 = ((Branch)node0).content();
            int v = list0.indexOf(node2);
            if(v < 0) {
                ((Branch)node0).add(((org.dom4j.Node)node1));
                return node1;
            }
            list0.add(v, ((org.dom4j.Node)node1));
            return node1;
        }
        throw new DOMException(3, "Children not allowed for this node: " + node0);
    }

    public static void insertData(CharacterData characterData0, int v, String s) throws DOMException {
    }

    public static boolean isNodeEquals(Node node0, Node node1) {
    }

    public static boolean isNodeSame(Node node0, Node node1) {
    }

    public static boolean isStringEquals(String s, String s1) {
    }

    public static boolean isSupported(org.dom4j.Node node0, String s, String s1) {
    }

    public static void normalize(org.dom4j.Node node0) {
    }

    public static void notSupported() {
    }

    public static Node removeChild(org.dom4j.Node node0, Node node1) throws DOMException {
    }

    public static Node replaceChild(org.dom4j.Node node0, Node node1, Node node2) throws DOMException {
    }

    public static void replaceData(CharacterData characterData0, int v, int v1, String s) throws DOMException {
    }

    public static void setData(CharacterData characterData0, String s) throws DOMException {
    }

    public static void setNodeValue(org.dom4j.Node node0, String s) throws DOMException {
    }

    public static void setPrefix(org.dom4j.Node node0, String s) throws DOMException {
    }

    public static String substringData(CharacterData characterData0, int v, int v1) throws DOMException {
    }

    public static boolean supports(org.dom4j.Node node0, String s, String s1) {
    }
}

