package org.bouncycastle.jce;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;

public class ECKeyUtil {
    static class UnexpectedException extends RuntimeException {
        private Throwable cause;

        UnexpectedException(Throwable throwable0) {
        }

        @Override
        public Throwable getCause() {
            return this.cause;
        }
    }

    public static PrivateKey privateToExplicitParameters(PrivateKey privateKey0, String s) throws IllegalArgumentException, NoSuchAlgorithmException, NoSuchProviderException {
    }

    public static PrivateKey privateToExplicitParameters(PrivateKey privateKey0, Provider provider0) throws IllegalArgumentException, NoSuchAlgorithmException {
    }

    public static PublicKey publicToExplicitParameters(PublicKey publicKey0, String s) throws IllegalArgumentException, NoSuchAlgorithmException, NoSuchProviderException {
    }

    public static PublicKey publicToExplicitParameters(PublicKey publicKey0, Provider provider0) throws IllegalArgumentException, NoSuchAlgorithmException {
    }
}

