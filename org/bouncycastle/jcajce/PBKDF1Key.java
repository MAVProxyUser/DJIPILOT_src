package org.bouncycastle.jcajce;

import org.bouncycastle.crypto.CharToByteConverter;

public class PBKDF1Key implements PBKDFKey {
    private final CharToByteConverter converter;
    private final char[] password;

    public PBKDF1Key(char[] arr_c, CharToByteConverter charToByteConverter0) {
    }

    @Override
    public String getAlgorithm() {
        return "PBKDF1";
    }

    @Override
    public byte[] getEncoded() {
        return this.converter.convert(this.password);
    }

    @Override
    public String getFormat() {
    }

    public char[] getPassword() {
    }
}

