package org.bouncycastle.jcajce;

import java.io.OutputStream;
import java.security.KeyStore.LoadStoreParameter;
import java.security.KeyStore.ProtectionParameter;

public class PKCS12StoreParameter implements KeyStore.LoadStoreParameter {
    private final boolean forDEREncoding;
    private final OutputStream out;
    private final KeyStore.ProtectionParameter protectionParameter;

    public PKCS12StoreParameter(OutputStream outputStream0, KeyStore.ProtectionParameter keyStore$ProtectionParameter0) {
    }

    public PKCS12StoreParameter(OutputStream outputStream0, KeyStore.ProtectionParameter keyStore$ProtectionParameter0, boolean z) {
    }

    public PKCS12StoreParameter(OutputStream outputStream0, char[] arr_c) {
        this(outputStream0, arr_c, false);
    }

    public PKCS12StoreParameter(OutputStream outputStream0, char[] arr_c, boolean z) {
    }

    public OutputStream getOutputStream() {
    }

    @Override
    public KeyStore.ProtectionParameter getProtectionParameter() {
    }

    public boolean isForDEREncoding() {
    }
}

