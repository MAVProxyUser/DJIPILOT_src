package org.dom4j.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.util.Map;
import org.dom4j.Attribute;
import org.dom4j.CDATA;
import org.dom4j.Comment;
import org.dom4j.Document;
import org.dom4j.DocumentType;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.dom4j.Text;
import org.dom4j.tree.NamespaceStack;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.XMLFilterImpl;

public class XMLWriter extends XMLFilterImpl implements LexicalHandler {
    static final boolean $assertionsDisabled;
    protected static final OutputFormat DEFAULT_FORMAT;
    protected static final String[] LEXICAL_HANDLER_NAMES;
    private static final String PAD_TEXT;
    private boolean autoFlush;
    private StringBuffer buffer;
    private boolean charsAdded;
    private boolean escapeText;
    private OutputFormat format;
    private boolean inDTD;
    private int indentLevel;
    private char lastChar;
    private boolean lastElementClosed;
    protected int lastOutputNodeType;
    private LexicalHandler lexicalHandler;
    private int maximumAllowedCharacter;
    private NamespaceStack namespaceStack;
    private Map namespacesMap;
    protected boolean preserve;
    private boolean resolveEntityRefs;
    private boolean showCommentsInDTDs;
    protected Writer writer;

    static {
    }

    public XMLWriter() {
    }

    public XMLWriter(OutputStream outputStream0) throws UnsupportedEncodingException {
    }

    public XMLWriter(OutputStream outputStream0, OutputFormat outputFormat0) throws UnsupportedEncodingException {
    }

    public XMLWriter(Writer writer0) {
    }

    public XMLWriter(Writer writer0, OutputFormat outputFormat0) {
    }

    public XMLWriter(OutputFormat outputFormat0) throws UnsupportedEncodingException {
        this.resolveEntityRefs = true;
        this.lastElementClosed = false;
        this.preserve = false;
        this.namespaceStack = new NamespaceStack();
        this.escapeText = true;
        this.indentLevel = 0;
        this.buffer = new StringBuffer();
        this.charsAdded = false;
        this.format = outputFormat0;
        this.writer = this.createWriter(System.out, "UTF-8");
        this.autoFlush = true;
        this.namespaceStack.push(Namespace.NO_NAMESPACE);
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void characters(char[] arr_c, int v, int v1) throws SAXException {
    }

    public void close() throws IOException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void comment(char[] arr_c, int v, int v1) throws SAXException {
        if((this.showCommentsInDTDs) || !this.inDTD) {
            try {
                this.charsAdded = false;
                this.writeComment(new String(arr_c, v, v1));
            }
            catch(IOException iOException0) {
                this.handleException(iOException0);
            }
        }
        LexicalHandler lexicalHandler0 = this.lexicalHandler;
        if(lexicalHandler0 != null) {
            lexicalHandler0.comment(arr_c, v, v1);
        }
    }

    protected Writer createWriter(OutputStream outputStream0, String s) throws UnsupportedEncodingException {
    }

    protected int defaultMaximumAllowedCharacter() {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void endCDATA() throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void endDTD() throws SAXException {
        this.inDTD = false;
        LexicalHandler lexicalHandler0 = this.lexicalHandler;
        if(lexicalHandler0 != null) {
            lexicalHandler0.endDTD();
        }
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void endDocument() throws SAXException {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void endElement(String s, String s1, String s2) throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void endEntity(String s) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void endPrefixMapping(String s) throws SAXException {
    }

    protected String escapeAttributeEntities(String s) {
    }

    protected String escapeElementEntities(String s) {
    }

    public void flush() throws IOException {
    }

    public LexicalHandler getLexicalHandler() {
    }

    public int getMaximumAllowedCharacter() {
    }

    protected OutputFormat getOutputFormat() {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public Object getProperty(String s) throws SAXNotRecognizedException, SAXNotSupportedException {
    }

    protected void handleException(IOException iOException0) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void ignorableWhitespace(char[] arr_c, int v, int v1) throws SAXException {
    }

    protected void indent() throws IOException {
    }

    protected void installLexicalHandler() {
    }

    protected final boolean isElementSpacePreserved(Element element0) {
    }

    public boolean isEscapeText() {
    }

    protected boolean isExpandEmptyElements() {
    }

    protected boolean isNamespaceDeclaration(Namespace namespace0) {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void notationDecl(String s, String s1, String s2) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void parse(InputSource inputSource0) throws IOException, SAXException {
    }

    public void println() throws IOException {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void processingInstruction(String s, String s1) throws SAXException {
    }

    public boolean resolveEntityRefs() {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void setDocumentLocator(Locator locator0) {
    }

    public void setEscapeText(boolean z) {
    }

    public void setIndentLevel(int v) {
        this.indentLevel = v;
    }

    public void setLexicalHandler(LexicalHandler lexicalHandler0) {
    }

    public void setMaximumAllowedCharacter(int v) {
    }

    public void setOutputStream(OutputStream outputStream0) throws UnsupportedEncodingException {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void setProperty(String s, Object object0) throws SAXNotRecognizedException, SAXNotSupportedException {
    }

    public void setResolveEntityRefs(boolean z) {
    }

    public void setWriter(Writer writer0) {
        this.writer = writer0;
        this.autoFlush = false;
    }

    protected boolean shouldEncodeChar(int v) {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void startCDATA() throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void startDTD(String s, String s1, String s2) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void startDocument() throws SAXException {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void startElement(String s, String s1, String s2, Attributes attributes0) throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void startEntity(String s) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void startPrefixMapping(String s, String s1) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.XMLFilterImpl
    public void unparsedEntityDecl(String s, String s1, String s2, String s3) throws SAXException {
    }

    public void write(Object object0) throws IOException {
    }

    public void write(String s) throws IOException {
    }

    public void write(Attribute attribute0) throws IOException {
    }

    public void write(CDATA cDATA0) throws IOException {
    }

    public void write(Comment comment0) throws IOException {
    }

    public void write(Document document0) throws IOException {
        this.writeDeclaration();
        if(document0.getDocType() != null) {
            this.indent();
            this.writeDocType(document0.getDocType());
        }
        int v1 = document0.nodeCount();
        for(int v = 0; v < v1; ++v) {
            this.writeNode(document0.node(v));
        }
        this.writePrintln();
        if(this.autoFlush) {
            this.flush();
        }
    }

    public void write(DocumentType documentType0) throws IOException {
    }

    public void write(Element element0) throws IOException {
    }

    public void write(Entity entity0) throws IOException {
    }

    public void write(Namespace namespace0) throws IOException {
    }

    public void write(Node node0) throws IOException {
    }

    public void write(ProcessingInstruction processingInstruction0) throws IOException {
    }

    public void write(Text text0) throws IOException {
    }

    protected void writeAttribute(Attribute attribute0) throws IOException {
    }

    protected void writeAttribute(Attributes attributes0, int v) throws IOException {
    }

    protected void writeAttributes(Element element0) throws IOException {
    }

    protected void writeAttributes(Attributes attributes0) throws IOException {
    }

    protected void writeCDATA(String s) throws IOException {
    }

    protected void writeClose(String s) throws IOException {
    }

    public void writeClose(Element element0) throws IOException {
    }

    protected void writeComment(String s) throws IOException {
    }

    protected void writeDeclaration() throws IOException {
    }

    protected void writeDocType(String s, String s1, String s2) throws IOException {
    }

    protected void writeDocType(DocumentType documentType0) throws IOException {
    }

    protected void writeElement(Element element0) throws IOException {
    }

    protected void writeElementContent(Element element0) throws IOException {
    }

    protected void writeEmptyElementClose(String s) throws IOException {
    }

    protected void writeEntity(Entity entity0) throws IOException {
    }

    protected void writeEntityRef(String s) throws IOException {
    }

    protected void writeEscapeAttributeEntities(String s) throws IOException {
    }

    protected void writeNamespace(String s, String s1) throws IOException {
        if(s != null && s.length() > 0) {
            this.writer.write(" xmlns:");
            this.writer.write(s);
            this.writer.write("=\"");
        }
        else {
            this.writer.write(" xmlns=\"");
        }
        this.writer.write(s1);
        this.writer.write("\"");
    }

    protected void writeNamespace(Namespace namespace0) throws IOException {
    }

    protected void writeNamespaces() throws IOException {
    }

    protected void writeNamespaces(Element element0) throws IOException {
        for(Object object0: element0.declaredNamespaces()) {
            this.writeNamespace(((Namespace)object0));
            this.namespaceStack.push(((Namespace)object0));
        }
    }

    protected void writeNode(Node node0) throws IOException {
    }

    protected void writeNodeText(Node node0) throws IOException {
    }

    public void writeOpen(Element element0) throws IOException {
    }

    protected void writePrintln() throws IOException {
        if(this.format.isNewlines()) {
            this.writer.write("\n");
        }
    }

    protected void writeProcessingInstruction(ProcessingInstruction processingInstruction0) throws IOException {
        this.writer.write("<?");
        this.writer.write(processingInstruction0.getName());
        this.writer.write(" ");
        this.writer.write(processingInstruction0.getText());
        this.writer.write("?>");
        this.writePrintln();
        this.lastOutputNodeType = 7;
    }

    protected void writeString(String s) throws IOException {
    }
}

