package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;

public abstract class AbstractTlsClient extends AbstractTlsPeer implements TlsClient {
    protected TlsCipherFactory cipherFactory;
    protected short[] clientECPointFormats;
    protected TlsClientContext context;
    protected int[] namedCurves;
    protected int selectedCipherSuite;
    protected short selectedCompressionMethod;
    protected short[] serverECPointFormats;
    protected Vector supportedSignatureAlgorithms;

    public AbstractTlsClient() {
    }

    public AbstractTlsClient(TlsCipherFactory tlsCipherFactory0) {
    }

    protected boolean allowUnexpectedServerExtension(Integer integer0, byte[] arr_b) throws IOException {
        if(((int)integer0) != 10) {
            return false;
        }
        TlsECCUtils.readSupportedEllipticCurvesExtension(arr_b);
        return true;
    }

    protected void checkForUnexpectedServerExtension(Hashtable hashtable0, Integer integer0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsPeer
    public TlsCipher getCipher() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public Hashtable getClientExtensions() throws IOException {
        Hashtable hashtable0 = null;
        if(TlsUtils.isSignatureAlgorithmsExtensionAllowed(this.context.getClientVersion())) {
            this.supportedSignatureAlgorithms = TlsUtils.getDefaultSupportedSignatureAlgorithms();
            hashtable0 = TlsExtensionsUtils.ensureExtensionsInitialised(null);
            TlsUtils.addSignatureAlgorithmsExtension(hashtable0, this.supportedSignatureAlgorithms);
        }
        if(TlsECCUtils.containsECCCipherSuites(this.getCipherSuites())) {
            this.namedCurves = new int[]{23, 24};
            this.clientECPointFormats = new short[]{0, 1, 2};
            hashtable0 = TlsExtensionsUtils.ensureExtensionsInitialised(hashtable0);
            TlsECCUtils.addSupportedEllipticCurvesExtension(hashtable0, this.namedCurves);
            TlsECCUtils.addSupportedPointFormatsExtension(hashtable0, this.clientECPointFormats);
        }
        return hashtable0;
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public ProtocolVersion getClientHelloRecordLayerVersion() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public Vector getClientSupplementalData() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public ProtocolVersion getClientVersion() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsPeer
    public TlsCompression getCompression() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public short[] getCompressionMethods() {
    }

    public ProtocolVersion getMinimumVersion() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public TlsSession getSessionToResume() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public void init(TlsClientContext tlsClientContext0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public boolean isFallback() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public void notifyNewSessionTicket(NewSessionTicket newSessionTicket0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public void notifySelectedCipherSuite(int v) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public void notifySelectedCompressionMethod(short v) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public void notifyServerVersion(ProtocolVersion protocolVersion0) throws IOException {
        if(this.getMinimumVersion().isEqualOrEarlierVersionOf(protocolVersion0)) {
            return;
        }
        throw new TlsFatalAlert(70);
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public void notifySessionID(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public void processServerExtensions(Hashtable hashtable0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public void processServerSupplementalData(Vector vector0) throws IOException {
    }
}

