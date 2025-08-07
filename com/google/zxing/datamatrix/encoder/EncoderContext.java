package com.google.zxing.datamatrix.encoder;

import com.google.zxing.Dimension;

final class EncoderContext {
    private final StringBuilder codewords;
    private Dimension maxSize;
    private Dimension minSize;
    private final String msg;
    private int newEncoding;
    int pos;
    private SymbolShapeHint shape;
    private int skipAtEnd;
    private SymbolInfo symbolInfo;

    EncoderContext(String s) {
    }

    public int getCodewordCount() {
    }

    public StringBuilder getCodewords() {
    }

    public char getCurrent() {
        return this.msg.charAt(this.pos);
    }

    public char getCurrentChar() {
    }

    public String getMessage() {
    }

    public int getNewEncoding() {
    }

    public int getRemainingCharacters() {
    }

    public SymbolInfo getSymbolInfo() {
    }

    private int getTotalMessageCharCount() {
    }

    public boolean hasMoreCharacters() {
        return this.pos < this.getTotalMessageCharCount();
    }

    public void resetEncoderSignal() {
        this.newEncoding = -1;
    }

    public void resetSymbolInfo() {
    }

    public void setSizeConstraints(Dimension dimension0, Dimension dimension1) {
        this.minSize = dimension0;
        this.maxSize = dimension1;
    }

    public void setSkipAtEnd(int v) {
        this.skipAtEnd = v;
    }

    public void setSymbolShape(SymbolShapeHint symbolShapeHint0) {
    }

    public void signalEncoderChange(int v) {
    }

    public void updateSymbolInfo() {
        this.updateSymbolInfo(this.getCodewordCount());
    }

    public void updateSymbolInfo(int v) {
    }

    public void writeCodeword(char c) {
    }

    public void writeCodewords(String s) {
    }
}

