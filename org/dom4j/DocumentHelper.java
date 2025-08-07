package org.dom4j;

import java.util.List;
import java.util.Map;
import org.dom4j.rule.Pattern;
import org.jaxen.VariableContext;

public final class DocumentHelper {
    public static Attribute createAttribute(Element element0, String s, String s1) {
    }

    public static Attribute createAttribute(Element element0, QName qName0, String s) {
    }

    public static CDATA createCDATA(String s) {
    }

    public static Comment createComment(String s) {
    }

    public static Document createDocument() {
    }

    public static Document createDocument(Element element0) {
    }

    public static Element createElement(String s) {
    }

    public static Element createElement(QName qName0) {
    }

    public static Entity createEntity(String s, String s1) {
        return DocumentFactory.getInstance().createEntity(s, s1);
    }

    public static Namespace createNamespace(String s, String s1) {
    }

    public static Pattern createPattern(String s) {
        return DocumentHelper.getDocumentFactory().createPattern(s);
    }

    public static ProcessingInstruction createProcessingInstruction(String s, String s1) {
    }

    public static ProcessingInstruction createProcessingInstruction(String s, Map map0) {
    }

    public static QName createQName(String s) {
    }

    public static QName createQName(String s, Namespace namespace0) {
        return DocumentHelper.getDocumentFactory().createQName(s, namespace0);
    }

    public static Text createText(String s) {
    }

    public static XPath createXPath(String s) throws InvalidXPathException {
    }

    public static XPath createXPath(String s, VariableContext variableContext0) throws InvalidXPathException {
    }

    public static NodeFilter createXPathFilter(String s) {
    }

    private static DocumentFactory getDocumentFactory() {
    }

    private static String getEncoding(String s) {
    }

    public static Element makeElement(Branch branch0, String s) {
    }

    public static Document parseText(String s) throws DocumentException {
    }

    public static List selectNodes(String s, List list0) {
    }

    public static List selectNodes(String s, Node node0) {
    }

    public static void sort(List list0, String s) {
    }

    public static void sort(List list0, String s, boolean z) {
        DocumentHelper.createXPath(s).sort(list0, z);
    }
}

