package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;

public class ServerSRPParams {
    protected BigInteger B;
    protected BigInteger N;
    protected BigInteger g;
    protected byte[] s;

    public ServerSRPParams(BigInteger bigInteger0, BigInteger bigInteger1, byte[] arr_b, BigInteger bigInteger2) {
    }

    public void encode(OutputStream outputStream0) throws IOException {
    }

    public BigInteger getB() {
        return this.B;
    }

    public BigInteger getG() {
    }

    public BigInteger getN() {
    }

    public byte[] getS() {
        return this.s;
    }

    public static ServerSRPParams parse(InputStream inputStream0) throws IOException {
    }
}

