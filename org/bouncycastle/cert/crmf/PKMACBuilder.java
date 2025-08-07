package org.bouncycastle.cert.crmf;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import org.bouncycastle.asn1.cmp.PBMParameter;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.MacCalculator;
import org.bouncycastle.util.Strings;

public class PKMACBuilder {
    private PKMACValuesCalculator calculator;
    private int iterationCount;
    private AlgorithmIdentifier mac;
    private int maxIterations;
    private AlgorithmIdentifier owf;
    private PBMParameter parameters;
    private SecureRandom random;
    private int saltLength;

    private PKMACBuilder(AlgorithmIdentifier algorithmIdentifier0, int v, AlgorithmIdentifier algorithmIdentifier1, PKMACValuesCalculator pKMACValuesCalculator0) {
        this.saltLength = 20;
        this.owf = algorithmIdentifier0;
        this.iterationCount = v;
        this.mac = algorithmIdentifier1;
        this.calculator = pKMACValuesCalculator0;
    }

    public PKMACBuilder(PKMACValuesCalculator pKMACValuesCalculator0) {
    }

    public PKMACBuilder(PKMACValuesCalculator pKMACValuesCalculator0, int v) {
    }

    static PKMACValuesCalculator access$000(PKMACBuilder pKMACBuilder0) {
    }

    public MacCalculator build(char[] arr_c) throws CRMFException {
    }

    private void checkIterationCountCeiling(int v) {
    }

    private MacCalculator genCalculator(PBMParameter pBMParameter0, char[] arr_c) throws CRMFException {
        byte[] arr_b = Strings.toUTF8ByteArray(arr_c);
        byte[] arr_b1 = pBMParameter0.getSalt().getOctets();
        byte[] arr_b2 = new byte[arr_b.length + arr_b1.length];
        System.arraycopy(arr_b, 0, arr_b2, 0, arr_b.length);
        System.arraycopy(arr_b1, 0, arr_b2, arr_b.length, arr_b1.length);
        AlgorithmIdentifier algorithmIdentifier0 = pBMParameter0.getOwf();
        AlgorithmIdentifier algorithmIdentifier1 = pBMParameter0.getMac();
        this.calculator.setup(algorithmIdentifier0, algorithmIdentifier1);
        int v = pBMParameter0.getIterationCount().getValue().intValue();
        do {
            arr_b2 = this.calculator.calculateDigest(arr_b2);
            --v;
        }
        while(v > 0);
        return new MacCalculator(pBMParameter0, arr_b2) {
            ByteArrayOutputStream bOut;
            final byte[] val$key;
            final PBMParameter val$params;

            @Override  // org.bouncycastle.operator.MacCalculator
            public AlgorithmIdentifier getAlgorithmIdentifier() {
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public GenericKey getKey() {
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public byte[] getMac() {
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public OutputStream getOutputStream() {
            }
        };
    }

    public PKMACBuilder setIterationCount(int v) {
    }

    public PKMACBuilder setParameters(PBMParameter pBMParameter0) {
    }

    public PKMACBuilder setSaltLength(int v) {
    }

    public PKMACBuilder setSecureRandom(SecureRandom secureRandom0) {
    }
}

