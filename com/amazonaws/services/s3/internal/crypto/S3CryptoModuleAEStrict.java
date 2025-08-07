package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.s3.internal.S3Direct;
import com.amazonaws.services.s3.model.CryptoConfiguration;
import com.amazonaws.services.s3.model.EncryptionMaterialsProvider;

class S3CryptoModuleAEStrict extends S3CryptoModuleAE {
    S3CryptoModuleAEStrict(AWSKMSClient aWSKMSClient0, S3Direct s3Direct0, AWSCredentialsProvider aWSCredentialsProvider0, EncryptionMaterialsProvider encryptionMaterialsProvider0, CryptoConfiguration cryptoConfiguration0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleAE
    protected final boolean isStrict() {
        return true;
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    protected void securityCheck(ContentCryptoMaterial contentCryptoMaterial0, S3ObjectWrapper s3ObjectWrapper0) {
        if(ContentCryptoScheme.AES_GCM.equals(contentCryptoMaterial0.getContentCryptoScheme())) {
            return;
        }
        throw new SecurityException("S3 object [bucket: " + s3ObjectWrapper0.getBucketName() + ", key: " + s3ObjectWrapper0.getKey() + "] not encrypted using authenticated encryption");
    }
}

