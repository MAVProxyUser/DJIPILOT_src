package org.bouncycastle.util.io.pem;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import org.bouncycastle.util.Strings;

public class PemWriter extends BufferedWriter {
    private static final int LINE_LENGTH;
    private char[] buf;
    private final int nlLength;

    public PemWriter(Writer writer0) {
        super(writer0);
        this.buf = new char[0x40];
        String s = Strings.lineSeparator();
        this.nlLength = s == null ? 2 : s.length();
    }

    public int getOutputSize(PemObject pemObject0) {
    }

    private void writeEncoded(byte[] arr_b) throws IOException {
    }

    public void writeObject(PemObjectGenerator pemObjectGenerator0) throws IOException {
        PemObject pemObject0 = pemObjectGenerator0.generate();
        this.writePreEncapsulationBoundary(pemObject0.getType());
        if(!pemObject0.getHeaders().isEmpty()) {
            for(Object object0: pemObject0.getHeaders()) {
                this.write(((PemHeader)object0).getName());
                this.write(": ");
                this.write(((PemHeader)object0).getValue());
                this.newLine();
            }
            this.newLine();
        }
        this.writeEncoded(pemObject0.getContent());
        this.writePostEncapsulationBoundary(pemObject0.getType());
    }

    private void writePostEncapsulationBoundary(String s) throws IOException {
        this.write("-----END " + s + "-----");
        this.newLine();
    }

    private void writePreEncapsulationBoundary(String s) throws IOException {
    }
}

