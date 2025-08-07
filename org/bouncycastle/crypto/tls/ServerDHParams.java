package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPublicKeyParameters;

public class ServerDHParams {
    protected DHPublicKeyParameters publicKey;

    public ServerDHParams(DHPublicKeyParameters dHPublicKeyParameters0) {
    }

    public void encode(OutputStream outputStream0) throws IOException {
        DHParameters dHParameters0 = this.publicKey.getParameters();
        BigInteger bigInteger0 = this.publicKey.getY();
        TlsDHUtils.writeDHParameter(dHParameters0.getP(), outputStream0);
        TlsDHUtils.writeDHParameter(dHParameters0.getG(), outputStream0);
        TlsDHUtils.writeDHParameter(bigInteger0, outputStream0);
    }

    public DHPublicKeyParameters getPublicKey() {
    }

    public static ServerDHParams parse(InputStream inputStream0) throws IOException {
    }
}

