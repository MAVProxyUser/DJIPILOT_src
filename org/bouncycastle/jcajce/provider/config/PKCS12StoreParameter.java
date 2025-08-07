package org.bouncycastle.jcajce.provider.config;

import java.io.OutputStream;
import java.security.KeyStore.ProtectionParameter;

public class PKCS12StoreParameter extends org.bouncycastle.jcajce.PKCS12StoreParameter {
    public PKCS12StoreParameter(OutputStream outputStream0, KeyStore.ProtectionParameter keyStore$ProtectionParameter0) {
        super(outputStream0, keyStore$ProtectionParameter0, false);
    }

    public PKCS12StoreParameter(OutputStream outputStream0, KeyStore.ProtectionParameter keyStore$ProtectionParameter0, boolean z) {
        super(outputStream0, keyStore$ProtectionParameter0, z);
    }

    public PKCS12StoreParameter(OutputStream outputStream0, char[] arr_c) {
    }

    public PKCS12StoreParameter(OutputStream outputStream0, char[] arr_c, boolean z) {
    }
}

