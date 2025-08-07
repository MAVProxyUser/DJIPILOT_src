package it.sauronsoftware.ftp4j;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;

class NVTASCIIWriter extends Writer {
    private static final String LINE_SEPARATOR;
    private OutputStream nuN;
    private Writer writer;

    public NVTASCIIWriter(OutputStream outputStream0, String s) throws IOException {
        this.nuN = outputStream0;
        this.writer = new OutputStreamWriter(outputStream0, s);
    }

    public void CZ(String s) throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    public void flush() throws IOException {
    }

    @Override
    public void write(char[] arr_c, int v, int v1) throws IOException {
    }

    public void writeLine(String s) throws IOException {
    }
}

