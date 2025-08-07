package org.bouncycastle.openssl;

import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.RSAPrivateKey;
import org.bouncycastle.asn1.pkcs.RSAPublicKey;
import org.bouncycastle.asn1.sec.ECPrivateKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.util.encoders.Hex;
import org.bouncycastle.util.io.pem.PemHeader;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemObjectParser;
import org.bouncycastle.util.io.pem.PemReader;

public class PEMParser extends PemReader {
    class DSAKeyPairParser implements PEMKeyPairParser {
        private DSAKeyPairParser(PEMParser pEMParser0) {
        }

        DSAKeyPairParser(PEMParser pEMParser0, org.bouncycastle.openssl.PEMParser.1 pEMParser$10) {
        }

        @Override  // org.bouncycastle.openssl.PEMKeyPairParser
        public PEMKeyPair parse(byte[] arr_b) throws IOException {
        }
    }

    class ECCurveParamsParser implements PemObjectParser {
        private ECCurveParamsParser() {
        }

        ECCurveParamsParser(org.bouncycastle.openssl.PEMParser.1 pEMParser$10) {
        }

        @Override  // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject0) throws IOException {
        }
    }

    class ECDSAKeyPairParser implements PEMKeyPairParser {
        private ECDSAKeyPairParser(PEMParser pEMParser0) {
        }

        ECDSAKeyPairParser(PEMParser pEMParser0, org.bouncycastle.openssl.PEMParser.1 pEMParser$10) {
        }

        @Override  // org.bouncycastle.openssl.PEMKeyPairParser
        public PEMKeyPair parse(byte[] arr_b) throws IOException {
            try {
                ECPrivateKey eCPrivateKey0 = ECPrivateKey.getInstance(ASN1Sequence.getInstance(arr_b));
                ASN1Primitive aSN1Primitive0 = eCPrivateKey0.getParameters();
                AlgorithmIdentifier algorithmIdentifier0 = new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, aSN1Primitive0);
                PrivateKeyInfo privateKeyInfo0 = new PrivateKeyInfo(algorithmIdentifier0, eCPrivateKey0);
                return new PEMKeyPair(new SubjectPublicKeyInfo(algorithmIdentifier0, eCPrivateKey0.getPublicKey().getBytes()), privateKeyInfo0);
            }
            catch(IOException iOException0) {
                throw iOException0;
            }
            catch(Exception exception0) {
                throw new PEMException("problem creating EC private key: " + exception0.toString(), exception0);
            }
        }
    }

    class EncryptedPrivateKeyParser implements PemObjectParser {
        public EncryptedPrivateKeyParser(PEMParser pEMParser0) {
        }

        @Override  // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject0) throws IOException {
        }
    }

    class KeyPairParser implements PemObjectParser {
        private final PEMKeyPairParser pemKeyPairParser;

        public KeyPairParser(PEMParser pEMParser0, PEMKeyPairParser pEMKeyPairParser0) {
        }

        @Override  // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject0) throws IOException {
            Iterator iterator0 = pemObject0.getHeaders().iterator();
            int v = 0;
            String s = null;
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                PemHeader pemHeader0 = (PemHeader)object0;
                if((pemHeader0.getName().equals("Proc-Type")) && (pemHeader0.getValue().equals("4,ENCRYPTED"))) {
                    v = 1;
                    continue;
                }
                if(!pemHeader0.getName().equals("DEK-Info")) {
                    continue;
                }
                s = pemHeader0.getValue();
            }
            byte[] arr_b = pemObject0.getContent();
            if(v == 0) {
                return this.pemKeyPairParser.parse(arr_b);
            }
            try {
                StringTokenizer stringTokenizer0 = new StringTokenizer(s, ",");
                return new PEMEncryptedKeyPair(stringTokenizer0.nextToken(), Hex.decode(stringTokenizer0.nextToken()), arr_b, this.pemKeyPairParser);
            }
            catch(IOException iOException0) {
                throw v == 0 ? new PEMException(iOException0.getMessage(), iOException0) : new PEMException("exception decoding - please check password and data.", iOException0);
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                throw v == 0 ? new PEMException(illegalArgumentException0.getMessage(), illegalArgumentException0) : new PEMException("exception decoding - please check password and data.", illegalArgumentException0);
            }
        }
    }

    class PKCS10CertificationRequestParser implements PemObjectParser {
        private PKCS10CertificationRequestParser(PEMParser pEMParser0) {
        }

        PKCS10CertificationRequestParser(PEMParser pEMParser0, org.bouncycastle.openssl.PEMParser.1 pEMParser$10) {
        }

        @Override  // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject0) throws IOException {
        }
    }

    class PKCS7Parser implements PemObjectParser {
        private PKCS7Parser() {
        }

        PKCS7Parser(PEMParser pEMParser0, org.bouncycastle.openssl.PEMParser.1 pEMParser$10) {
        }

        @Override  // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject0) throws IOException {
        }
    }

    class PrivateKeyParser implements PemObjectParser {
        public PrivateKeyParser(PEMParser pEMParser0) {
        }

        @Override  // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject0) throws IOException {
        }
    }

    class PublicKeyParser implements PemObjectParser {
        public PublicKeyParser(PEMParser pEMParser0) {
        }

        @Override  // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject0) throws IOException {
        }
    }

    class RSAKeyPairParser implements PEMKeyPairParser {
        private RSAKeyPairParser(PEMParser pEMParser0) {
        }

        RSAKeyPairParser(PEMParser pEMParser0, org.bouncycastle.openssl.PEMParser.1 pEMParser$10) {
        }

        @Override  // org.bouncycastle.openssl.PEMKeyPairParser
        public PEMKeyPair parse(byte[] arr_b) throws IOException {
            try {
                ASN1Sequence aSN1Sequence0 = ASN1Sequence.getInstance(arr_b);
                if(aSN1Sequence0.size() == 9) {
                    RSAPrivateKey rSAPrivateKey0 = RSAPrivateKey.getInstance(aSN1Sequence0);
                    AlgorithmIdentifier algorithmIdentifier0 = new AlgorithmIdentifier(PKCSObjectIdentifiers.rsaEncryption, DERNull.INSTANCE);
                    return new PEMKeyPair(new SubjectPublicKeyInfo(algorithmIdentifier0, new RSAPublicKey(rSAPrivateKey0.getModulus(), rSAPrivateKey0.getPublicExponent())), new PrivateKeyInfo(algorithmIdentifier0, rSAPrivateKey0));
                }
                throw new PEMException("malformed sequence in RSA private key");
            }
            catch(IOException iOException0) {
                throw iOException0;
            }
            catch(Exception exception0) {
                throw new PEMException("problem creating RSA private key: " + exception0.toString(), exception0);
            }
        }
    }

    class RSAPublicKeyParser implements PemObjectParser {
        public RSAPublicKeyParser(PEMParser pEMParser0) {
        }

        @Override  // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject0) throws IOException {
        }
    }

    class X509AttributeCertificateParser implements PemObjectParser {
        private X509AttributeCertificateParser(PEMParser pEMParser0) {
        }

        X509AttributeCertificateParser(org.bouncycastle.openssl.PEMParser.1 pEMParser$10) {
        }

        @Override  // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject0) throws IOException {
        }
    }

    class X509CRLParser implements PemObjectParser {
        private X509CRLParser(PEMParser pEMParser0) {
        }

        X509CRLParser(PEMParser pEMParser0, org.bouncycastle.openssl.PEMParser.1 pEMParser$10) {
        }

        @Override  // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject0) throws IOException {
        }
    }

    class X509CertificateParser implements PemObjectParser {
        private X509CertificateParser(PEMParser pEMParser0) {
        }

        X509CertificateParser(PEMParser pEMParser0, org.bouncycastle.openssl.PEMParser.1 pEMParser$10) {
        }

        @Override  // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject0) throws IOException {
        }
    }

    class X509TrustedCertificateParser implements PemObjectParser {
        private X509TrustedCertificateParser(PEMParser pEMParser0) {
        }

        X509TrustedCertificateParser(PEMParser pEMParser0, org.bouncycastle.openssl.PEMParser.1 pEMParser$10) {
        }

        @Override  // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject0) throws IOException {
        }
    }

    private final Map parsers;

    public PEMParser(Reader reader0) {
    }

    public Object readObject() throws IOException {
    }

    class org.bouncycastle.openssl.PEMParser.1 {
    }

}

