package org.apache.commons.net.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

public final class CRLFLineReader extends BufferedReader {
    private static final char CR;
    private static final char LF;

    public CRLFLineReader(Reader reader0) {
        super(reader0);
    }

    @Override
    public String readLine() throws IOException {
    }
}

