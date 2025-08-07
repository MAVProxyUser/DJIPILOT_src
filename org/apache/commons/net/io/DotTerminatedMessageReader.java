package org.apache.commons.net.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

public final class DotTerminatedMessageReader extends BufferedReader {
    private static final char CR;
    private static final int DOT;
    private static final char LF;
    private boolean atBeginning;
    private boolean eof;
    private boolean seenCR;

    public DotTerminatedMessageReader(Reader reader0) {
        super(reader0);
        this.atBeginning = true;
        this.eof = false;
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(char[] arr_c) throws IOException {
    }

    @Override
    public int read(char[] arr_c, int v, int v1) throws IOException {
    }

    @Override
    public String readLine() throws IOException {
    }
}

