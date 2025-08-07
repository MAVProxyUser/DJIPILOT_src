package org.bouncycastle.eac.operator.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Signature;
import java.security.SignatureException;
import java.util.Arrays;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.eac.EACObjectIdentifiers;
import org.bouncycastle.eac.operator.EACSigner;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.RuntimeOperatorException;

public class JcaEACSignerBuilder {
    class SignatureOutputStream extends OutputStream {
        private Signature sig;

        SignatureOutputStream(JcaEACSignerBuilder jcaEACSignerBuilder0, Signature signature0) {
        }

        byte[] getSignature() throws SignatureException {
        }

        @Override
        public void write(int v) throws IOException {
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    private EACHelper helper;
    private static final Hashtable sigNames;

    static {
        JcaEACSignerBuilder.sigNames = new Hashtable();
        JcaEACSignerBuilder.sigNames.put("SHA1withRSA", EACObjectIdentifiers.id_TA_RSA_v1_5_SHA_1);
        JcaEACSignerBuilder.sigNames.put("SHA256withRSA", EACObjectIdentifiers.id_TA_RSA_v1_5_SHA_256);
        JcaEACSignerBuilder.sigNames.put("SHA1withRSAandMGF1", EACObjectIdentifiers.id_TA_RSA_PSS_SHA_1);
        JcaEACSignerBuilder.sigNames.put("SHA256withRSAandMGF1", EACObjectIdentifiers.id_TA_RSA_PSS_SHA_256);
        JcaEACSignerBuilder.sigNames.put("SHA512withRSA", EACObjectIdentifiers.id_TA_RSA_v1_5_SHA_512);
        JcaEACSignerBuilder.sigNames.put("SHA512withRSAandMGF1", EACObjectIdentifiers.id_TA_RSA_PSS_SHA_512);
        JcaEACSignerBuilder.sigNames.put("SHA1withECDSA", EACObjectIdentifiers.id_TA_ECDSA_SHA_1);
        JcaEACSignerBuilder.sigNames.put("SHA224withECDSA", EACObjectIdentifiers.id_TA_ECDSA_SHA_224);
        JcaEACSignerBuilder.sigNames.put("SHA256withECDSA", EACObjectIdentifiers.id_TA_ECDSA_SHA_256);
        JcaEACSignerBuilder.sigNames.put("SHA384withECDSA", EACObjectIdentifiers.id_TA_ECDSA_SHA_384);
        JcaEACSignerBuilder.sigNames.put("SHA512withECDSA", EACObjectIdentifiers.id_TA_ECDSA_SHA_512);
    }

    static byte[] access$000(byte[] arr_b) {
    }

    public EACSigner build(String s, PrivateKey privateKey0) throws OperatorCreationException {
        return this.build(((ASN1ObjectIdentifier)JcaEACSignerBuilder.sigNames.get(s)), privateKey0);
    }

    public EACSigner build(ASN1ObjectIdentifier aSN1ObjectIdentifier0, PrivateKey privateKey0) throws OperatorCreationException {

        class org.bouncycastle.eac.operator.jcajce.JcaEACSignerBuilder.1 implements EACSigner {
            final SignatureOutputStream val$sigStream;
            final ASN1ObjectIdentifier val$usageOid;

            org.bouncycastle.eac.operator.jcajce.JcaEACSignerBuilder.1(JcaEACSignerBuilder jcaEACSignerBuilder0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, SignatureOutputStream jcaEACSignerBuilder$SignatureOutputStream0) {
            }

            @Override  // org.bouncycastle.eac.operator.EACSigner
            public OutputStream getOutputStream() {
                return this.val$sigStream;
            }

            @Override  // org.bouncycastle.eac.operator.EACSigner
            public byte[] getSignature() {
                byte[] arr_b;
                try {
                    arr_b = this.val$sigStream.getSignature();
                    if(this.val$usageOid.on(EACObjectIdentifiers.id_TA_ECDSA)) {
                        return JcaEACSignerBuilder.access$000(arr_b);
                    }
                }
                catch(SignatureException signatureException0) {
                    throw new RuntimeOperatorException("exception obtaining signature: " + signatureException0.getMessage(), signatureException0);
                }
                return arr_b;
            }

            @Override  // org.bouncycastle.eac.operator.EACSigner
            public ASN1ObjectIdentifier getUsageIdentifier() {
            }
        }

    }

    private static void copyUnsignedInt(byte[] arr_b, byte[] arr_b1, int v) {
    }

    public static int max(int v, int v1) {
        return v > v1 ? v : v1;
    }

    private static byte[] reencode(byte[] arr_b) {
        ASN1Sequence aSN1Sequence0 = ASN1Sequence.getInstance(arr_b);
        BigInteger bigInteger0 = ASN1Integer.getInstance(aSN1Sequence0.getObjectAt(0)).getValue();
        BigInteger bigInteger1 = ASN1Integer.getInstance(aSN1Sequence0.getObjectAt(1)).getValue();
        byte[] arr_b1 = bigInteger0.toByteArray();
        byte[] arr_b2 = bigInteger1.toByteArray();
        int v = JcaEACSignerBuilder.unsignedIntLength(arr_b1);
        int v1 = JcaEACSignerBuilder.unsignedIntLength(arr_b2);
        int v2 = JcaEACSignerBuilder.max(v, v1);
        int v3 = v2 * 2;
        byte[] arr_b3 = new byte[v3];
        Arrays.fill(arr_b3, 0);
        JcaEACSignerBuilder.copyUnsignedInt(arr_b1, arr_b3, v2 - v);
        JcaEACSignerBuilder.copyUnsignedInt(arr_b2, arr_b3, v3 - v1);
        return arr_b3;
    }

    public JcaEACSignerBuilder setProvider(String s) {
    }

    public JcaEACSignerBuilder setProvider(Provider provider0) {
    }

    private static int unsignedIntLength(byte[] arr_b) {
    }
}

