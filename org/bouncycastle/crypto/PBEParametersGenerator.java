package org.bouncycastle.crypto;

public abstract class PBEParametersGenerator {
    protected int iterationCount;
    protected byte[] password;
    protected byte[] salt;

    public static byte[] PKCS12PasswordToBytes(char[] arr_c) {
    }

    public static byte[] PKCS5PasswordToBytes(char[] arr_c) {
    }

    public static byte[] PKCS5PasswordToUTF8Bytes(char[] arr_c) {
    }

    public abstract CipherParameters generateDerivedMacParameters(int arg1);

    public abstract CipherParameters generateDerivedParameters(int arg1);

    public abstract CipherParameters generateDerivedParameters(int arg1, int arg2);

    public int getIterationCount() {
    }

    public byte[] getPassword() {
    }

    public byte[] getSalt() {
    }

    public void init(byte[] arr_b, byte[] arr_b1, int v) {
    }
}

