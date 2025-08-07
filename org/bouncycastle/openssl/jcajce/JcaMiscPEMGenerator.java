package org.bouncycastle.openssl.jcajce;

import java.io.IOException;
import java.security.Provider;
import java.security.SecureRandom;
import org.bouncycastle.openssl.MiscPEMGenerator;
import org.bouncycastle.openssl.PEMEncryptor;

public class JcaMiscPEMGenerator extends MiscPEMGenerator {
    private String algorithm;
    private Object obj;
    private char[] password;
    private Provider provider;
    private SecureRandom random;

    public JcaMiscPEMGenerator(Object object0) throws IOException {
        super(JcaMiscPEMGenerator.convertObject(object0));
    }

    public JcaMiscPEMGenerator(Object object0, PEMEncryptor pEMEncryptor0) throws IOException {
    }

    private static Object convertObject(Object object0) throws IOException {
    }
}

