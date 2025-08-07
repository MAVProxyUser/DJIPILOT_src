package org.bouncycastle.crypto.tls;

import java.io.IOException;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.engines.CamelliaEngine;
import org.bouncycastle.crypto.engines.SEEDEngine;
import org.bouncycastle.crypto.modes.AEADBlockCipher;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.crypto.modes.OCBBlockCipher;

public class DefaultTlsCipherFactory extends AbstractTlsCipherFactory {
    protected AEADBlockCipher createAEADBlockCipher_AES_CCM() {
    }

    protected AEADBlockCipher createAEADBlockCipher_AES_GCM() {
        return new GCMBlockCipher(this.createAESEngine());
    }

    protected AEADBlockCipher createAEADBlockCipher_AES_OCB() {
        return new OCBBlockCipher(this.createAESEngine(), this.createAESEngine());
    }

    protected AEADBlockCipher createAEADBlockCipher_Camellia_GCM() {
    }

    protected BlockCipher createAESBlockCipher() {
    }

    protected TlsBlockCipher createAESCipher(TlsContext tlsContext0, int v, int v1) throws IOException {
    }

    protected BlockCipher createAESEngine() {
    }

    protected BlockCipher createCamelliaBlockCipher() {
    }

    protected TlsBlockCipher createCamelliaCipher(TlsContext tlsContext0, int v, int v1) throws IOException {
    }

    protected BlockCipher createCamelliaEngine() {
        return new CamelliaEngine();
    }

    protected TlsCipher createChaCha20Poly1305(TlsContext tlsContext0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsCipherFactory
    public TlsCipher createCipher(TlsContext tlsContext0, int v, int v1) throws IOException {
    }

    protected TlsAEADCipher createCipher_AES_CCM(TlsContext tlsContext0, int v, int v1) throws IOException {
    }

    protected TlsAEADCipher createCipher_AES_GCM(TlsContext tlsContext0, int v, int v1) throws IOException {
        return new TlsAEADCipher(tlsContext0, this.createAEADBlockCipher_AES_GCM(), this.createAEADBlockCipher_AES_GCM(), v, v1);
    }

    protected TlsAEADCipher createCipher_AES_OCB(TlsContext tlsContext0, int v, int v1) throws IOException {
    }

    protected TlsAEADCipher createCipher_Camellia_GCM(TlsContext tlsContext0, int v, int v1) throws IOException {
    }

    protected BlockCipher createDESedeBlockCipher() {
    }

    protected TlsBlockCipher createDESedeCipher(TlsContext tlsContext0, int v) throws IOException {
    }

    protected Digest createHMACDigest(int v) throws IOException {
        switch(v) {
            case 0: {
                return null;
            }
            case 1: {
                return TlsUtils.createHash(((short)1));
            }
            case 2: {
                return TlsUtils.createHash(((short)2));
            }
            case 3: {
                return TlsUtils.createHash(((short)4));
            }
            case 4: {
                return TlsUtils.createHash(((short)5));
            }
            case 5: {
                return TlsUtils.createHash(((short)6));
            }
            default: {
                throw new TlsFatalAlert(80);
            }
        }
    }

    protected TlsNullCipher createNullCipher(TlsContext tlsContext0, int v) throws IOException {
    }

    protected TlsStreamCipher createRC4Cipher(TlsContext tlsContext0, int v, int v1) throws IOException {
    }

    protected StreamCipher createRC4StreamCipher() {
    }

    protected BlockCipher createSEEDBlockCipher() {
        return new CBCBlockCipher(new SEEDEngine());
    }

    protected TlsBlockCipher createSEEDCipher(TlsContext tlsContext0, int v) throws IOException {
        return new TlsBlockCipher(tlsContext0, this.createSEEDBlockCipher(), this.createSEEDBlockCipher(), this.createHMACDigest(v), this.createHMACDigest(v), 16);
    }
}

