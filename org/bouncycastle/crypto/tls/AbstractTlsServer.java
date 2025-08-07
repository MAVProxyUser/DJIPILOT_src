package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;

public abstract class AbstractTlsServer extends AbstractTlsPeer implements TlsServer {
    protected TlsCipherFactory cipherFactory;
    protected short[] clientECPointFormats;
    protected Hashtable clientExtensions;
    protected ProtocolVersion clientVersion;
    protected TlsServerContext context;
    protected boolean eccCipherSuitesOffered;
    protected boolean encryptThenMACOffered;
    protected short maxFragmentLengthOffered;
    protected int[] namedCurves;
    protected int[] offeredCipherSuites;
    protected short[] offeredCompressionMethods;
    protected int selectedCipherSuite;
    protected short selectedCompressionMethod;
    protected short[] serverECPointFormats;
    protected Hashtable serverExtensions;
    protected ProtocolVersion serverVersion;
    protected Vector supportedSignatureAlgorithms;
    protected boolean truncatedHMacOffered;

    public AbstractTlsServer() {
    }

    public AbstractTlsServer(TlsCipherFactory tlsCipherFactory0) {
    }

    protected boolean allowEncryptThenMAC() {
        return true;
    }

    protected boolean allowTruncatedHMac() {
    }

    protected Hashtable checkServerExtensions() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public CertificateRequest getCertificateRequest() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public CertificateStatus getCertificateStatus() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsPeer
    public TlsCipher getCipher() throws IOException {
    }

    protected abstract int[] getCipherSuites();

    @Override  // org.bouncycastle.crypto.tls.TlsPeer
    public TlsCompression getCompression() throws IOException {
        if(this.selectedCompressionMethod == 0) {
            return new TlsNullCompression();
        }
        throw new TlsFatalAlert(80);
    }

    protected short[] getCompressionMethods() {
    }

    protected ProtocolVersion getMaximumVersion() {
    }

    protected ProtocolVersion getMinimumVersion() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public NewSessionTicket getNewSessionTicket() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public int getSelectedCipherSuite() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public short getSelectedCompressionMethod() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public Hashtable getServerExtensions() throws IOException {
        if((this.encryptThenMACOffered) && (TlsUtils.isBlockCipherSuite(this.selectedCipherSuite))) {
            TlsExtensionsUtils.addEncryptThenMACExtension(this.checkServerExtensions());
        }
        if(this.maxFragmentLengthOffered >= 0 && (MaxFragmentLength.isValid(this.maxFragmentLengthOffered))) {
            TlsExtensionsUtils.addMaxFragmentLengthExtension(this.checkServerExtensions(), this.maxFragmentLengthOffered);
        }
        if(this.clientECPointFormats != null && (TlsECCUtils.isECCCipherSuite(this.selectedCipherSuite))) {
            this.serverECPointFormats = new short[]{0, 1, 2};
            TlsECCUtils.addSupportedPointFormatsExtension(this.checkServerExtensions(), this.serverECPointFormats);
        }
        return this.serverExtensions;
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public Vector getServerSupplementalData() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public ProtocolVersion getServerVersion() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public void init(TlsServerContext tlsServerContext0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public void notifyClientCertificate(Certificate certificate0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public void notifyClientVersion(ProtocolVersion protocolVersion0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public void notifyFallback(boolean z) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public void notifyOfferedCipherSuites(int[] arr_v) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public void notifyOfferedCompressionMethods(short[] arr_v) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public void processClientExtensions(Hashtable hashtable0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public void processClientSupplementalData(Vector vector0) throws IOException {
    }

    protected boolean supportsClientECCCapabilities(int[] arr_v, short[] arr_v1) {
    }
}

