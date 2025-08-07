package com.adobe.xmp.impl;

import java.io.IOException;
import java.io.PushbackReader;
import java.io.Reader;

public class FixASCIIControlsReader extends PushbackReader {
    private static final int BUFFER_SIZE;
    private static final int STATE_ERROR;
    private static final int aYB;
    private static final int aYC;
    private static final int aYD;
    private static final int aYE;
    private static final int aYF;
    private int aYG;
    private int digits;
    private int state;

    public FixASCIIControlsReader(Reader reader0) {
    }

    private char Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char c) {
    }

    @Override
    public int read(char[] arr_c, int v, int v1) throws IOException {
    }
}

