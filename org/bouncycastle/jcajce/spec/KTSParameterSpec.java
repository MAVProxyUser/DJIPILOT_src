package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class KTSParameterSpec implements AlgorithmParameterSpec {
    public static final class Builder {
        private final String algorithmName;
        private AlgorithmIdentifier kdfAlgorithm;
        private final int keySizeInBits;
        private byte[] otherInfo;
        private AlgorithmParameterSpec parameterSpec;

        public Builder(String s, int v) {
        }

        public Builder(String s, int v, byte[] arr_b) {
        }

        public KTSParameterSpec build() {
        }

        public Builder withKdfAlgorithm(AlgorithmIdentifier algorithmIdentifier0) {
        }

        public Builder withParameterSpec(AlgorithmParameterSpec algorithmParameterSpec0) {
        }
    }

    private final AlgorithmIdentifier kdfAlgorithm;
    private final int keySizeInBits;
    private byte[] otherInfo;
    private final AlgorithmParameterSpec parameterSpec;
    private final String wrappingKeyAlgorithm;

    private KTSParameterSpec(String s, int v, AlgorithmParameterSpec algorithmParameterSpec0, AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
        this.wrappingKeyAlgorithm = s;
        this.keySizeInBits = v;
        this.parameterSpec = algorithmParameterSpec0;
        this.kdfAlgorithm = algorithmIdentifier0;
        this.otherInfo = arr_b;
    }

    KTSParameterSpec(String s, int v, AlgorithmParameterSpec algorithmParameterSpec0, AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b, org.bouncycastle.jcajce.spec.KTSParameterSpec.1 kTSParameterSpec$10) {
        this(s, v, algorithmParameterSpec0, algorithmIdentifier0, arr_b);
    }

    public AlgorithmIdentifier getKdfAlgorithm() {
    }

    public String getKeyAlgorithmName() {
    }

    public int getKeySize() {
    }

    public byte[] getOtherInfo() {
    }

    public AlgorithmParameterSpec getParameterSpec() {
    }

    class org.bouncycastle.jcajce.spec.KTSParameterSpec.1 {
    }

}

