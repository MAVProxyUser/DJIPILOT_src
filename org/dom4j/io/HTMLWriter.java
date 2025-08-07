package org.dom4j.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.util.HashSet;
import java.util.Set;
import java.util.Stack;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.xml.sax.SAXException;

public class HTMLWriter extends XMLWriter {
    class FormatState {
        private String indent;
        private boolean newlines;
        private boolean trimText;

        public FormatState(HTMLWriter hTMLWriter0, boolean z, boolean z1, String s) {
        }

        public String getIndent() {
        }

        public boolean isNewlines() {
        }

        public boolean isTrimText() {
        }
    }

    protected static final OutputFormat DEFAULT_HTML_FORMAT;
    protected static final HashSet DEFAULT_PREFORMATTED_TAGS;
    private Stack formatStack;
    private String lastText;
    private static String lineSeparator;
    private int newLineAfterNTags;
    private HashSet omitElementCloseSet;
    private HashSet preformattedTags;
    private int tagsOuput;

    static {
    }

    public HTMLWriter() throws UnsupportedEncodingException {
    }

    public HTMLWriter(OutputStream outputStream0) throws UnsupportedEncodingException {
    }

    public HTMLWriter(OutputStream outputStream0, OutputFormat outputFormat0) throws UnsupportedEncodingException {
    }

    public HTMLWriter(Writer writer0) {
    }

    public HTMLWriter(Writer writer0, OutputFormat outputFormat0) {
    }

    public HTMLWriter(OutputFormat outputFormat0) throws UnsupportedEncodingException {
    }

    @Override  // org.dom4j.io.XMLWriter
    public void endCDATA() throws SAXException {
    }

    public Set getOmitElementCloseSet() {
    }

    public Set getPreformattedTags() {
    }

    private HashSet internalGetOmitElementCloseSet() {
    }

    public boolean isPreformattedTag(String s) {
    }

    private String justSpaces(String s) {
    }

    private void lazyInitNewLinesAfterNTags() {
    }

    protected void loadOmitElementCloseSet(Set set0) {
    }

    protected boolean omitElementClose(String s) {
    }

    public static String prettyPrintHTML(String s) throws IOException, UnsupportedEncodingException, DocumentException {
    }

    public static String prettyPrintHTML(String s, boolean z, boolean z1, boolean z2, boolean z3) throws IOException, UnsupportedEncodingException, DocumentException {
    }

    public static String prettyPrintXHTML(String s) throws IOException, UnsupportedEncodingException, DocumentException {
    }

    public void setOmitElementCloseSet(Set set0) {
    }

    public void setPreformattedTags(Set set0) {
    }

    @Override  // org.dom4j.io.XMLWriter
    public void startCDATA() throws SAXException {
    }

    @Override  // org.dom4j.io.XMLWriter
    protected void writeCDATA(String s) throws IOException {
    }

    @Override  // org.dom4j.io.XMLWriter
    protected void writeClose(String s) throws IOException {
    }

    @Override  // org.dom4j.io.XMLWriter
    protected void writeDeclaration() throws IOException {
    }

    @Override  // org.dom4j.io.XMLWriter
    protected void writeElement(Element element0) throws IOException {
    }

    @Override  // org.dom4j.io.XMLWriter
    protected void writeEmptyElementClose(String s) throws IOException {
    }

    @Override  // org.dom4j.io.XMLWriter
    protected void writeEntity(Entity entity0) throws IOException {
    }

    @Override  // org.dom4j.io.XMLWriter
    protected void writeString(String s) throws IOException {
        if(s.equals("\n")) {
            if(!this.formatStack.empty()) {
                super.writeString("\n");
            }
            return;
        }
        this.lastText = s;
        if(this.formatStack.empty()) {
            super.writeString(s.trim());
            return;
        }
        super.writeString(s);
    }
}

