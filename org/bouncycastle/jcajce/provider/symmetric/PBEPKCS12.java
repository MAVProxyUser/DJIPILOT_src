package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

public class PBEPKCS12 {
    public static class AlgParams extends BaseAlgorithmParameters {
        PKCS12PBEParams params;

        @Override
        protected byte[] engineGetEncoded() {
        }

        @Override
        protected byte[] engineGetEncoded(String s) {
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidParameterSpecException {
        }

        @Override
        protected void engineInit(byte[] arr_b) throws IOException {
            this.params = PKCS12PBEParams.getInstance(ASN1Primitive.fromByteArray(arr_b));
        }

        @Override
        protected void engineInit(byte[] arr_b, String s) throws IOException {
        }

        @Override
        protected String engineToString() {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        public AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
        }
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX;

        static {
            Mappings.PREFIX = PBEPKCS12.class.getName();
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

}

