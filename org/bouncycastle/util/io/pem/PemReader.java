package org.bouncycastle.util.io.pem;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

public class PemReader extends BufferedReader {
    private static final String BEGIN;
    private static final String END;

    public PemReader(Reader reader0) {
        super(reader0);
    }

    private PemObject loadObject(String s) throws IOException {
    }

    public PemObject readPemObject() throws IOException {
    }
}

