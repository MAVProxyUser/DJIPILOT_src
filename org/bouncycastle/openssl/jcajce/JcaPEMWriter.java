package org.bouncycastle.openssl.jcajce;

import java.io.IOException;
import java.io.Writer;
import org.bouncycastle.openssl.PEMEncryptor;
import org.bouncycastle.util.io.pem.PemGenerationException;
import org.bouncycastle.util.io.pem.PemObjectGenerator;
import org.bouncycastle.util.io.pem.PemWriter;

public class JcaPEMWriter extends PemWriter {
    public JcaPEMWriter(Writer writer0) {
    }

    public void writeObject(Object object0) throws IOException {
        this.writeObject(object0, null);
    }

    public void writeObject(Object object0, PEMEncryptor pEMEncryptor0) throws IOException {
        try {
            super.writeObject(new JcaMiscPEMGenerator(object0, pEMEncryptor0));
            return;
        }
        catch(PemGenerationException pemGenerationException0) {
            if((pemGenerationException0.getCause() instanceof IOException)) {
                throw (IOException)pemGenerationException0.getCause();
            }
            throw pemGenerationException0;
        }
    }

    @Override  // org.bouncycastle.util.io.pem.PemWriter
    public void writeObject(PemObjectGenerator pemObjectGenerator0) throws IOException {
    }
}

