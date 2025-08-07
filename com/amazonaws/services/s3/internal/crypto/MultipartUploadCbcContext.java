package com.amazonaws.services.s3.internal.crypto;

final class MultipartUploadCbcContext extends MultipartUploadCryptoContext {
    private byte[] nextIV;

    MultipartUploadCbcContext(String s, String s1, ContentCryptoMaterial contentCryptoMaterial0) {
    }

    public byte[] getNextInitializationVector() {
    }

    public void setNextInitializationVector(byte[] arr_b) {
        this.nextIV = arr_b;
    }
}

