package org.bouncycastle.est;

import java.io.IOException;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Set;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.DigestAlgorithmIdentifierFinder;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;

public class HttpAuth implements ESTAuth {
    private static final DigestAlgorithmIdentifierFinder digestAlgorithmIdentifierFinder;
    private final DigestCalculatorProvider digestCalculatorProvider;
    private final SecureRandom nonceGenerator;
    private final char[] password;
    private final String realm;
    private final String username;
    private static final Set validParts;

    static {
    }

    public HttpAuth(String s, String s1, char[] arr_c) {
    }

    public HttpAuth(String s, String s1, char[] arr_c, SecureRandom secureRandom0, DigestCalculatorProvider digestCalculatorProvider0) {
    }

    public HttpAuth(String s, char[] arr_c) {
    }

    public HttpAuth(String s, char[] arr_c, SecureRandom secureRandom0, DigestCalculatorProvider digestCalculatorProvider0) {
    }

    static ESTResponse access$000(HttpAuth httpAuth0, ESTResponse eSTResponse0) throws IOException {
        return httpAuth0.doDigestFunction(eSTResponse0);
    }

    static String access$100(HttpAuth httpAuth0) {
    }

    static String access$200(HttpAuth httpAuth0) {
    }

    static char[] access$300(HttpAuth httpAuth0) {
    }

    @Override  // org.bouncycastle.est.ESTAuth
    public void applyAuth(ESTRequestBuilder eSTRequestBuilder0) {

        class org.bouncycastle.est.HttpAuth.1 implements ESTHijacker {
            org.bouncycastle.est.HttpAuth.1() {
                HttpAuth.this = httpAuth0;
                super();
            }

            @Override  // org.bouncycastle.est.ESTHijacker
            public ESTResponse hijack(ESTRequest eSTRequest0, Source source0) throws IOException {
            }
        }

    }

    private ESTResponse doDigestFunction(ESTResponse eSTResponse0) throws IOException {
    }

    private DigestCalculator getDigestCalculator(String s, AlgorithmIdentifier algorithmIdentifier0) throws IOException {
    }

    private AlgorithmIdentifier lookupDigest(String s) {
    }

    private String makeNonce(int v) {
    }

    private void update(OutputStream outputStream0, String s) throws IOException {
    }

    private void update(OutputStream outputStream0, char[] arr_c) throws IOException {
    }
}

