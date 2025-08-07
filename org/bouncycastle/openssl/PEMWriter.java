package org.bouncycastle.openssl;

import java.io.IOException;
import java.io.Writer;
import org.bouncycastle.util.io.pem.PemObjectGenerator;
import org.bouncycastle.util.io.pem.PemWriter;

public class PEMWriter extends PemWriter {
    public PEMWriter(Writer writer0) {
        super(writer0);
    }

    public void writeObject(Object object0) throws IOException {
    }

    public void writeObject(Object object0, PEMEncryptor pEMEncryptor0) throws IOException {
    }

    @Override  // org.bouncycastle.util.io.pem.PemWriter
    public void writeObject(PemObjectGenerator pemObjectGenerator0) throws IOException {
        super.writeObject(pemObjectGenerator0);
    }
}

