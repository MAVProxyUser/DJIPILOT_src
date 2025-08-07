package org.bouncycastle.est.jcajce;

import java.security.Provider;
import java.security.SecureRandom;
import org.bouncycastle.est.HttpAuth;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.jcajce.JcaDigestCalculatorProviderBuilder;

public class JcaHttpAuthBuilder {
    private final char[] password;
    private JcaDigestCalculatorProviderBuilder providerBuilder;
    private SecureRandom random;
    private final String realm;
    private final String username;

    public JcaHttpAuthBuilder(String s, String s1, char[] arr_c) {
    }

    public JcaHttpAuthBuilder(String s, char[] arr_c) {
    }

    public HttpAuth build() throws OperatorCreationException {
    }

    public JcaHttpAuthBuilder setNonceGenerator(SecureRandom secureRandom0) {
    }

    public JcaHttpAuthBuilder setProvider(String s) {
    }

    public JcaHttpAuthBuilder setProvider(Provider provider0) {
    }
}

