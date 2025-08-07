package org.bouncycastle.crypto;

public interface CharToByteConverter {
    byte[] convert(char[] arg1);

    String getType();
}

