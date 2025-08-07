package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Hashtable;

public class TlsExtensionsUtils {
    public static final Integer EXT_encrypt_then_mac;
    public static final Integer EXT_extended_master_secret;
    public static final Integer EXT_heartbeat;
    public static final Integer EXT_max_fragment_length;
    public static final Integer EXT_padding;
    public static final Integer EXT_server_name;
    public static final Integer EXT_status_request;
    public static final Integer EXT_truncated_hmac;

    static {
    }

    public static void addEncryptThenMACExtension(Hashtable hashtable0) {
    }

    public static void addExtendedMasterSecretExtension(Hashtable hashtable0) {
    }

    public static void addHeartbeatExtension(Hashtable hashtable0, HeartbeatExtension heartbeatExtension0) throws IOException {
    }

    public static void addMaxFragmentLengthExtension(Hashtable hashtable0, short v) throws IOException {
    }

    public static void addPaddingExtension(Hashtable hashtable0, int v) throws IOException {
    }

    public static void addServerNameExtension(Hashtable hashtable0, ServerNameList serverNameList0) throws IOException {
    }

    public static void addStatusRequestExtension(Hashtable hashtable0, CertificateStatusRequest certificateStatusRequest0) throws IOException {
    }

    public static void addTruncatedHMacExtension(Hashtable hashtable0) {
    }

    public static byte[] createEmptyExtensionData() {
    }

    public static byte[] createEncryptThenMACExtension() {
    }

    public static byte[] createExtendedMasterSecretExtension() {
        return TlsExtensionsUtils.createEmptyExtensionData();
    }

    public static byte[] createHeartbeatExtension(HeartbeatExtension heartbeatExtension0) throws IOException {
        if(heartbeatExtension0 != null) {
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
            heartbeatExtension0.encode(byteArrayOutputStream0);
            return byteArrayOutputStream0.toByteArray();
        }
        throw new TlsFatalAlert(80);
    }

    public static byte[] createMaxFragmentLengthExtension(short v) throws IOException {
    }

    public static byte[] createPaddingExtension(int v) throws IOException {
    }

    public static byte[] createServerNameExtension(ServerNameList serverNameList0) throws IOException {
    }

    public static byte[] createStatusRequestExtension(CertificateStatusRequest certificateStatusRequest0) throws IOException {
    }

    public static byte[] createTruncatedHMacExtension() {
    }

    public static Hashtable ensureExtensionsInitialised(Hashtable hashtable0) {
    }

    public static HeartbeatExtension getHeartbeatExtension(Hashtable hashtable0) throws IOException {
    }

    public static short getMaxFragmentLengthExtension(Hashtable hashtable0) throws IOException {
    }

    public static int getPaddingExtension(Hashtable hashtable0) throws IOException {
    }

    public static ServerNameList getServerNameExtension(Hashtable hashtable0) throws IOException {
    }

    public static CertificateStatusRequest getStatusRequestExtension(Hashtable hashtable0) throws IOException {
    }

    public static boolean hasEncryptThenMACExtension(Hashtable hashtable0) throws IOException {
    }

    public static boolean hasExtendedMasterSecretExtension(Hashtable hashtable0) throws IOException {
    }

    public static boolean hasTruncatedHMacExtension(Hashtable hashtable0) throws IOException {
    }

    private static boolean readEmptyExtensionData(byte[] arr_b) throws IOException {
        if(arr_b != null) {
            if(arr_b.length == 0) {
                return true;
            }
            throw new TlsFatalAlert(0x2F);
        }
        throw new IllegalArgumentException("\'extensionData\' cannot be null");
    }

    public static boolean readEncryptThenMACExtension(byte[] arr_b) throws IOException {
    }

    public static boolean readExtendedMasterSecretExtension(byte[] arr_b) throws IOException {
        return TlsExtensionsUtils.readEmptyExtensionData(arr_b);
    }

    public static HeartbeatExtension readHeartbeatExtension(byte[] arr_b) throws IOException {
        if(arr_b != null) {
            ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
            HeartbeatExtension heartbeatExtension0 = HeartbeatExtension.parse(byteArrayInputStream0);
            TlsProtocol.assertEmpty(byteArrayInputStream0);
            return heartbeatExtension0;
        }
        throw new IllegalArgumentException("\'extensionData\' cannot be null");
    }

    public static short readMaxFragmentLengthExtension(byte[] arr_b) throws IOException {
    }

    public static int readPaddingExtension(byte[] arr_b) throws IOException {
        if(arr_b != null) {
            int v = 0;
            while(v < arr_b.length) {
                if(arr_b[v] == 0) {
                    ++v;
                    continue;
                }
                throw new TlsFatalAlert(0x2F);
            }
            return arr_b.length;
        }
        throw new IllegalArgumentException("\'extensionData\' cannot be null");
    }

    public static ServerNameList readServerNameExtension(byte[] arr_b) throws IOException {
        if(arr_b != null) {
            ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
            ServerNameList serverNameList0 = ServerNameList.parse(byteArrayInputStream0);
            TlsProtocol.assertEmpty(byteArrayInputStream0);
            return serverNameList0;
        }
        throw new IllegalArgumentException("\'extensionData\' cannot be null");
    }

    public static CertificateStatusRequest readStatusRequestExtension(byte[] arr_b) throws IOException {
    }

    public static boolean readTruncatedHMacExtension(byte[] arr_b) throws IOException {
    }
}

