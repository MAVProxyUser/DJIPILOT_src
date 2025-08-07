package org.dom4j.io;

public class OutputFormat implements Cloneable {
    protected static final String STANDARD_INDENT;
    private char attributeQuoteChar;
    private boolean doXHTML;
    private String encoding;
    private boolean expandEmptyElements;
    private String indent;
    private String lineSeparator;
    private boolean newLineAfterDeclaration;
    private int newLineAfterNTags;
    private boolean newlines;
    private boolean omitEncoding;
    private boolean padText;
    private boolean suppressDeclaration;
    private boolean trimText;

    public OutputFormat() {
        this.suppressDeclaration = false;
        this.newLineAfterDeclaration = true;
        this.encoding = "UTF-8";
        this.omitEncoding = false;
        this.indent = null;
        this.expandEmptyElements = false;
        this.newlines = false;
        this.lineSeparator = "\n";
        this.trimText = false;
        this.padText = false;
        this.doXHTML = false;
        this.newLineAfterNTags = 0;
        this.attributeQuoteChar = '\"';
    }

    public OutputFormat(String s) {
    }

    public OutputFormat(String s, boolean z) {
    }

    public OutputFormat(String s, boolean z, String s1) {
    }

    public static OutputFormat createCompactFormat() {
    }

    public static OutputFormat createPrettyPrint() {
    }

    public char getAttributeQuoteCharacter() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public String getEncoding() {
        return this.encoding;
    }

    public String getIndent() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public String getLineSeparator() {
        return this.lineSeparator;
    }

    public int getNewLineAfterNTags() {
        return this.newLineAfterNTags;
    }

    public boolean isExpandEmptyElements() {
    }

    public boolean isNewLineAfterDeclaration() {
    }

    public boolean isNewlines() {
        return this.newlines;
    }

    public boolean isOmitEncoding() {
    }

    public boolean isPadText() {
    }

    public boolean isSuppressDeclaration() {
        return this.suppressDeclaration;
    }

    public boolean isTrimText() {
    }

    public boolean isXHTML() {
        return this.doXHTML;
    }

    public int parseOptions(String[] arr_s, int v) {
    }

    public void setAttributeQuoteCharacter(char c) {
    }

    public void setEncoding(String s) {
        if(s != null) {
            this.encoding = s;
        }
    }

    public void setExpandEmptyElements(boolean z) {
    }

    public void setIndent(String s) {
    }

    public void setIndent(boolean z) {
        if(z) {
            this.indent = "  ";
            return;
        }
        this.indent = null;
    }

    public void setIndentSize(int v) {
    }

    public void setLineSeparator(String s) {
    }

    public void setNewLineAfterDeclaration(boolean z) {
    }

    public void setNewLineAfterNTags(int v) {
        this.newLineAfterNTags = v;
    }

    public void setNewlines(boolean z) {
    }

    public void setOmitEncoding(boolean z) {
    }

    public void setPadText(boolean z) {
        this.padText = z;
    }

    public void setSuppressDeclaration(boolean z) {
    }

    public void setTrimText(boolean z) {
        this.trimText = z;
    }

    public void setXHTML(boolean z) {
    }
}

