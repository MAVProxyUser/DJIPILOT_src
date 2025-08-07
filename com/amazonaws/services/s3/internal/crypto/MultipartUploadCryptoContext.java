package com.amazonaws.services.s3.internal.crypto;

class MultipartUploadCryptoContext extends MultipartUploadContext {
    private final ContentCryptoMaterial cekMaterial;
    private int partNumber;
    private volatile boolean partUploadInProgress;

    MultipartUploadCryptoContext(String s, String s1, ContentCryptoMaterial contentCryptoMaterial0) {
        super(s, s1);
        this.cekMaterial = contentCryptoMaterial0;
    }

    void beginPartUpload(int v) {
    }

    void endPartUpload() {
    }

    CipherLite getCipherLite() {
    }

    ContentCryptoMaterial getContentCryptoMaterial() {
    }
}

