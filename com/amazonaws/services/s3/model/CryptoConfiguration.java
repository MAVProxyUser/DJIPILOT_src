package com.amazonaws.services.s3.model;

import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import java.io.Serializable;
import java.security.Provider;

public class CryptoConfiguration implements Serializable, Cloneable {
    static final class ReadOnly extends CryptoConfiguration {
        private ReadOnly() {
        }

        ReadOnly(com.amazonaws.services.s3.model.CryptoConfiguration.1 cryptoConfiguration$10) {
        }

        @Override  // com.amazonaws.services.s3.model.CryptoConfiguration
        public Object clone() throws CloneNotSupportedException {
            return super.clone();
        }

        @Override  // com.amazonaws.services.s3.model.CryptoConfiguration
        public boolean isReadOnly() {
        }

        @Override  // com.amazonaws.services.s3.model.CryptoConfiguration
        public void setCryptoMode(CryptoMode cryptoMode0) {
            throw new UnsupportedOperationException();
        }

        @Override  // com.amazonaws.services.s3.model.CryptoConfiguration
        public void setCryptoProvider(Provider provider0) {
        }

        @Override  // com.amazonaws.services.s3.model.CryptoConfiguration
        public void setIgnoreMissingInstructionFile(boolean z) {
        }

        @Override  // com.amazonaws.services.s3.model.CryptoConfiguration
        public void setKmsRegion(Regions regions0) {
        }

        @Override  // com.amazonaws.services.s3.model.CryptoConfiguration
        public void setStorageMode(CryptoStorageMode cryptoStorageMode0) {
        }

        @Override  // com.amazonaws.services.s3.model.CryptoConfiguration
        public CryptoConfiguration withCryptoMode(CryptoMode cryptoMode0) {
        }

        @Override  // com.amazonaws.services.s3.model.CryptoConfiguration
        public CryptoConfiguration withCryptoProvider(Provider provider0) {
        }

        @Override  // com.amazonaws.services.s3.model.CryptoConfiguration
        public CryptoConfiguration withIgnoreMissingInstructionFile(boolean z) {
        }

        @Override  // com.amazonaws.services.s3.model.CryptoConfiguration
        public CryptoConfiguration withKmsRegion(Regions regions0) {
        }

        @Override  // com.amazonaws.services.s3.model.CryptoConfiguration
        public CryptoConfiguration withStorageMode(CryptoStorageMode cryptoStorageMode0) {
            throw new UnsupportedOperationException();
        }
    }

    private transient Region awskmsRegion;
    private CryptoMode cryptoMode;
    private Provider cryptoProvider;
    private boolean ignoreMissingInstructionFile;
    private static final long serialVersionUID;
    private CryptoStorageMode storageMode;

    public CryptoConfiguration() {
    }

    public CryptoConfiguration(CryptoMode cryptoMode0) {
    }

    private void check(CryptoMode cryptoMode0) {
    }

    public CryptoConfiguration clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    private CryptoConfiguration copyTo(CryptoConfiguration cryptoConfiguration0) {
    }

    public Region getAwsKmsRegion() {
        return this.awskmsRegion;
    }

    public CryptoMode getCryptoMode() {
    }

    public Provider getCryptoProvider() {
    }

    public Regions getKmsRegion() {
    }

    public CryptoStorageMode getStorageMode() {
    }

    public boolean isIgnoreMissingInstructionFile() {
    }

    public boolean isReadOnly() {
    }

    public CryptoConfiguration readOnly() {
    }

    public void setAwsKmsRegion(Region region0) {
    }

    public void setCryptoMode(CryptoMode cryptoMode0) throws UnsupportedOperationException {
        this.cryptoMode = cryptoMode0;
    }

    public void setCryptoProvider(Provider provider0) {
    }

    public void setIgnoreMissingInstructionFile(boolean z) {
    }

    public void setKmsRegion(Regions regions0) {
    }

    public void setStorageMode(CryptoStorageMode cryptoStorageMode0) {
    }

    public CryptoConfiguration withAwsKmsRegion(Region region0) {
        this.awskmsRegion = region0;
        return this;
    }

    public CryptoConfiguration withCryptoMode(CryptoMode cryptoMode0) {
    }

    public CryptoConfiguration withCryptoProvider(Provider provider0) {
    }

    public CryptoConfiguration withIgnoreMissingInstructionFile(boolean z) {
    }

    public CryptoConfiguration withKmsRegion(Regions regions0) {
    }

    public CryptoConfiguration withStorageMode(CryptoStorageMode cryptoStorageMode0) {
    }

    class com.amazonaws.services.s3.model.CryptoConfiguration.1 {
    }

}

