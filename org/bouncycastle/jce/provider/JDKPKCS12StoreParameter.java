package org.bouncycastle.jce.provider;

import java.io.OutputStream;
import java.security.KeyStore.LoadStoreParameter;
import java.security.KeyStore.ProtectionParameter;

public class JDKPKCS12StoreParameter implements KeyStore.LoadStoreParameter {
    private OutputStream outputStream;
    private KeyStore.ProtectionParameter protectionParameter;
    private boolean useDEREncoding;

    public OutputStream getOutputStream() {
    }

    @Override
    public KeyStore.ProtectionParameter getProtectionParameter() {
    }

    public boolean isUseDEREncoding() {
    }

    public void setOutputStream(OutputStream outputStream0) {
    }

    public void setPassword(char[] arr_c) {
    }

    public void setProtectionParameter(KeyStore.ProtectionParameter keyStore$ProtectionParameter0) {
    }

    public void setUseDEREncoding(boolean z) {
    }
}

