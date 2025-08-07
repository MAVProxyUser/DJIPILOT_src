package org.bouncycastle.jcajce;

import org.bouncycastle.crypto.PBEParametersGenerator;

public class PKCS12Key implements PBKDFKey {
    private final char[] password;
    private final boolean useWrongZeroLengthConversion;

    public PKCS12Key(char[] arr_c) {
    }

    public PKCS12Key(char[] arr_c, boolean z) {
    }

    @Override
    public String getAlgorithm() {
    }

    @Override
    public byte[] getEncoded() {
        return !this.useWrongZeroLengthConversion || this.password.length != 0 ? PBEParametersGenerator.PKCS12PasswordToBytes(this.password) : new byte[2];
    }

    @Override
    public String getFormat() {
    }

    public char[] getPassword() {
    }
}

