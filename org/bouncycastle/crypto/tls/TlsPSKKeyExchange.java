package org.bouncycastle.crypto.tls;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPrivateKeyParameters;
import org.bouncycastle.crypto.params.DHPublicKeyParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.util.PublicKeyFactory;
import org.bouncycastle.util.Arrays;

public class TlsPSKKeyExchange extends AbstractTlsKeyExchange {
    protected short[] clientECPointFormats;
    protected DHPrivateKeyParameters dhAgreePrivateKey;
    protected DHPublicKeyParameters dhAgreePublicKey;
    protected DHParameters dhParameters;
    protected ECPrivateKeyParameters ecAgreePrivateKey;
    protected ECPublicKeyParameters ecAgreePublicKey;
    protected int[] namedCurves;
    protected byte[] premasterSecret;
    protected byte[] psk;
    protected TlsPSKIdentity pskIdentity;
    protected TlsPSKIdentityManager pskIdentityManager;
    protected byte[] psk_identity_hint;
    protected RSAKeyParameters rsaServerPublicKey;
    protected TlsEncryptionCredentials serverCredentials;
    protected short[] serverECPointFormats;
    protected AsymmetricKeyParameter serverPublicKey;

    public TlsPSKKeyExchange(int v, Vector vector0, TlsPSKIdentity tlsPSKIdentity0, TlsPSKIdentityManager tlsPSKIdentityManager0, DHParameters dHParameters0, int[] arr_v, short[] arr_v1, short[] arr_v2) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void generateClientKeyExchange(OutputStream outputStream0) throws IOException {
    }

    protected byte[] generateOtherSecret(int v) throws IOException {
        switch(this.keyExchange) {
            case 14: {
                DHPrivateKeyParameters dHPrivateKeyParameters0 = this.dhAgreePrivateKey;
                if(dHPrivateKeyParameters0 != null) {
                    return TlsDHUtils.calculateDHBasicAgreement(this.dhAgreePublicKey, dHPrivateKeyParameters0);
                }
                throw new TlsFatalAlert(80);
            }
            case 15: {
                return this.premasterSecret;
            }
            case 24: {
                break;
            }
            default: {
                return new byte[v];
            }
        }
        ECPrivateKeyParameters eCPrivateKeyParameters0 = this.ecAgreePrivateKey;
        if(eCPrivateKeyParameters0 != null) {
            return TlsECCUtils.calculateECDHBasicAgreement(this.ecAgreePublicKey, eCPrivateKeyParameters0);
        }
        throw new TlsFatalAlert(80);
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public byte[] generatePremasterSecret() throws IOException {
        byte[] arr_b = this.generateOtherSecret(this.psk.length);
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream(arr_b.length + 4 + this.psk.length);
        TlsUtils.writeOpaque16(arr_b, byteArrayOutputStream0);
        TlsUtils.writeOpaque16(this.psk, byteArrayOutputStream0);
        Arrays.fill(this.psk, 0);
        this.psk = null;
        return byteArrayOutputStream0.toByteArray();
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public byte[] generateServerKeyExchange() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void processClientCredentials(TlsCredentials tlsCredentials0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processClientKeyExchange(InputStream inputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processServerCertificate(Certificate certificate0) throws IOException {
        if(this.keyExchange == 15) {
            if(!certificate0.isEmpty()) {
                org.bouncycastle.asn1.x509.Certificate certificate1 = certificate0.getCertificateAt(0);
                try {
                    this.serverPublicKey = PublicKeyFactory.createKey(certificate1.getSubjectPublicKeyInfo());
                }
                catch(RuntimeException runtimeException0) {
                    throw new TlsFatalAlert(43, runtimeException0);
                }
                if(!this.serverPublicKey.isPrivate()) {
                    this.rsaServerPublicKey = this.validateRSAPublicKey(((RSAKeyParameters)this.serverPublicKey));
                    TlsUtils.validateKeyUsage(certificate1, 0x20);
                    super.processServerCertificate(certificate0);
                    return;
                }
                throw new TlsFatalAlert(80);
            }
            throw new TlsFatalAlert(42);
        }
        throw new TlsFatalAlert(10);
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processServerCredentials(TlsCredentials tlsCredentials0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processServerKeyExchange(InputStream inputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public boolean requiresServerKeyExchange() {
        switch(this.keyExchange) {
            case 14: 
            case 24: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void skipServerCredentials() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void validateCertificateRequest(CertificateRequest certificateRequest0) throws IOException {
    }

    protected RSAKeyParameters validateRSAPublicKey(RSAKeyParameters rSAKeyParameters0) throws IOException {
        if(rSAKeyParameters0.getExponent().isProbablePrime(2)) {
            return rSAKeyParameters0;
        }
        throw new TlsFatalAlert(0x2F);
    }
}

