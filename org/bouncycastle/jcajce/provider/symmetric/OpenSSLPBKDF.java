package org.bouncycastle.jcajce.provider.symmetric;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.crypto.generators.OpenSSLPBEParametersGenerator;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import org.bouncycastle.util.Strings;

public final class OpenSSLPBKDF {
    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX;

        static {
        }

        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

    public static class PBKDF extends BaseSecretKeyFactory {
        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory
        public SecretKey engineGenerateSecret(KeySpec keySpec0) throws InvalidKeySpecException {
            if((keySpec0 instanceof PBEKeySpec)) {
                if(((PBEKeySpec)keySpec0).getSalt() != null) {
                    if(((PBEKeySpec)keySpec0).getIterationCount() > 0) {
                        if(((PBEKeySpec)keySpec0).getKeyLength() > 0) {
                            if(((PBEKeySpec)keySpec0).getPassword().length != 0) {
                                OpenSSLPBEParametersGenerator openSSLPBEParametersGenerator0 = new OpenSSLPBEParametersGenerator();
                                openSSLPBEParametersGenerator0.init(Strings.toByteArray(((PBEKeySpec)keySpec0).getPassword()), ((PBEKeySpec)keySpec0).getSalt());
                                return new SecretKeySpec(((KeyParameter)openSSLPBEParametersGenerator0.generateDerivedParameters(((PBEKeySpec)keySpec0).getKeyLength())).getKey(), "OpenSSLPBKDF");
                            }
                            throw new IllegalArgumentException("password empty");
                        }
                        throw new InvalidKeySpecException("positive key length required: " + ((PBEKeySpec)keySpec0).getKeyLength());
                    }
                    throw new InvalidKeySpecException("positive iteration count required: " + ((PBEKeySpec)keySpec0).getIterationCount());
                }
                throw new InvalidKeySpecException("missing required salt");
            }
            throw new InvalidKeySpecException("Invalid KeySpec");
        }
    }

}

