package com.amazonaws.util;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Date;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class XpathUtils {
    private static DocumentBuilderFactory factory;
    private static Log log;

    static {
        XpathUtils.log = LogFactory.getLog(XpathUtils.class);
        XpathUtils.factory = DocumentBuilderFactory.newInstance();
    }

    public static Boolean asBoolean(String s, Node node0) throws XPathExpressionException {
    }

    public static Byte asByte(String s, Node node0) throws XPathExpressionException {
    }

    public static ByteBuffer asByteBuffer(String s, Node node0) throws XPathExpressionException {
    }

    public static Date asDate(String s, Node node0) throws XPathExpressionException {
    }

    public static Double asDouble(String s, Node node0) throws XPathExpressionException {
    }

    public static Float asFloat(String s, Node node0) throws XPathExpressionException {
    }

    public static Integer asInteger(String s, Node node0) throws XPathExpressionException {
        String s1 = XpathUtils.evaluateAsString(s, node0);
        return XpathUtils.isEmptyString(s1) ? null : Integer.valueOf(s1);
    }

    public static Long asLong(String s, Node node0) throws XPathExpressionException {
    }

    public static Node asNode(String s, Node node0) throws XPathExpressionException {
    }

    public static String asString(String s, Node node0) throws XPathExpressionException {
        return XpathUtils.evaluateAsString(s, node0);
    }

    public static Document documentFrom(InputStream inputStream0) throws SAXException, IOException, ParserConfigurationException {
    }

    public static Document documentFrom(String s) throws SAXException, IOException, ParserConfigurationException {
    }

    public static Document documentFrom(URL uRL0) throws SAXException, IOException, ParserConfigurationException {
    }

    private static String evaluateAsString(String s, Node node0) throws XPathExpressionException {
    }

    public static boolean isEmpty(Node node0) {
    }

    private static boolean isEmptyString(String s) {
    }

    public static int nodeLength(NodeList nodeList0) {
    }

    public static XPath xpath() {
        return XPathFactory.newInstance().newXPath();
    }
}

