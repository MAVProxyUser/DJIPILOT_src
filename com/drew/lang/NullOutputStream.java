package com.drew.lang;

import java.io.IOException;
import java.io.OutputStream;

public class NullOutputStream extends OutputStream {
    @Override
    public void write(int v) throws IOException {
    }
}

