package org.bouncycastle.crypto.tls;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.KeyUsage;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.MD5Digest;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.digests.SHA224Digest;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.digests.SHA384Digest;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.io.Streams;

public class TlsUtils {
    public static final byte[] EMPTY_BYTES;
    public static final int[] EMPTY_INTS;
    public static final long[] EMPTY_LONGS;
    public static final short[] EMPTY_SHORTS;
    public static final Integer EXT_signature_algorithms;
    static final byte[][] SSL3_CONST;
    static final byte[] SSL_CLIENT;
    static final byte[] SSL_SERVER;

    static {
    }

    public static byte[] PRF(TlsContext tlsContext0, byte[] arr_b, String s, byte[] arr_b1, int v) {
    }

    public static byte[] PRF_legacy(byte[] arr_b, String s, byte[] arr_b1, int v) {
    }

    static byte[] PRF_legacy(byte[] arr_b, byte[] arr_b1, byte[] arr_b2, int v) {
    }

    public static void addSignatureAlgorithmsExtension(Hashtable hashtable0, Vector vector0) throws IOException {
    }

    static byte[] calculateKeyBlock(TlsContext tlsContext0, int v) {
    }

    static byte[] calculateKeyBlock_SSL(byte[] arr_b, byte[] arr_b1, int v) {
    }

    static byte[] calculateMasterSecret(TlsContext tlsContext0, byte[] arr_b) {
        SecurityParameters securityParameters0 = tlsContext0.getSecurityParameters();
        byte[] arr_b1 = securityParameters0.extendedMasterSecret ? securityParameters0.getSessionHash() : TlsUtils.concat(securityParameters0.getClientRandom(), securityParameters0.getServerRandom());
        if(TlsUtils.isSSL(tlsContext0)) {
            return TlsUtils.calculateMasterSecret_SSL(arr_b, arr_b1);
        }
        return securityParameters0.extendedMasterSecret ? TlsUtils.PRF(tlsContext0, arr_b, "extended master secret", arr_b1, 0x30) : TlsUtils.PRF(tlsContext0, arr_b, "master secret", arr_b1, 0x30);
    }

    static byte[] calculateMasterSecret_SSL(byte[] arr_b, byte[] arr_b1) {
    }

    static byte[] calculateVerifyData(TlsContext tlsContext0, String s, byte[] arr_b) {
        if(TlsUtils.isSSL(tlsContext0)) {
            return arr_b;
        }
        SecurityParameters securityParameters0 = tlsContext0.getSecurityParameters();
        return TlsUtils.PRF(tlsContext0, securityParameters0.getMasterSecret(), s, arr_b, securityParameters0.getVerifyDataLength());
    }

    public static void checkUint16(int v) throws IOException {
    }

    public static void checkUint16(long v) throws IOException {
        if(TlsUtils.isValidUint16(v)) {
            return;
        }
        throw new TlsFatalAlert(80);
    }

    public static void checkUint24(int v) throws IOException {
    }

    public static void checkUint24(long v) throws IOException {
        if(TlsUtils.isValidUint24(v)) {
            return;
        }
        throw new TlsFatalAlert(80);
    }

    public static void checkUint32(long v) throws IOException {
    }

    public static void checkUint48(long v) throws IOException {
        if(TlsUtils.isValidUint48(v)) {
            return;
        }
        throw new TlsFatalAlert(80);
    }

    public static void checkUint64(long v) throws IOException {
    }

    public static void checkUint8(int v) throws IOException {
    }

    public static void checkUint8(long v) throws IOException {
        if(TlsUtils.isValidUint8(v)) {
            return;
        }
        throw new TlsFatalAlert(80);
    }

    public static void checkUint8(short v) throws IOException {
    }

    public static Digest cloneHash(short v, Digest digest0) {
        switch(v) {
            case 1: {
                return new MD5Digest(((MD5Digest)digest0));
            }
            case 2: {
                return new SHA1Digest(((SHA1Digest)digest0));
            }
            case 3: {
                return new SHA224Digest(((SHA224Digest)digest0));
            }
            case 4: {
                return new SHA256Digest(((SHA256Digest)digest0));
            }
            case 5: {
                return new SHA384Digest(((SHA384Digest)digest0));
            }
            case 6: {
                return new SHA512Digest(((SHA512Digest)digest0));
            }
            default: {
                throw new IllegalArgumentException("unknown HashAlgorithm");
            }
        }
    }

    public static Digest clonePRFHash(int v, Digest digest0) {
    }

    static byte[] concat(byte[] arr_b, byte[] arr_b1) {
    }

    public static Digest createHash(SignatureAndHashAlgorithm signatureAndHashAlgorithm0) {
        return signatureAndHashAlgorithm0 == null ? new CombinedHash() : TlsUtils.createHash(signatureAndHashAlgorithm0.getHash());
    }

    public static Digest createHash(short v) {
    }

    public static Digest createPRFHash(int v) {
    }

    public static byte[] createSignatureAlgorithmsExtension(Vector vector0) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        TlsUtils.encodeSupportedSignatureAlgorithms(vector0, false, byteArrayOutputStream0);
        return byteArrayOutputStream0.toByteArray();
    }

    public static TlsSigner createTlsSigner(short v) {
    }

    public static byte[] encodeOpaque8(byte[] arr_b) throws IOException {
        TlsUtils.checkUint8(arr_b.length);
        return Arrays.prepend(arr_b, ((byte)arr_b.length));
    }

    public static void encodeSupportedSignatureAlgorithms(Vector vector0, boolean z, OutputStream outputStream0) throws IOException {
    }

    public static byte[] encodeUint16ArrayWithUint16Length(int[] arr_v) throws IOException {
    }

    public static byte[] encodeUint8ArrayWithUint8Length(short[] arr_v) throws IOException {
        byte[] arr_b = new byte[arr_v.length + 1];
        TlsUtils.writeUint8ArrayWithUint8Length(arr_v, arr_b, 0);
        return arr_b;
    }

    private static byte[][] genSSL3Const() {
    }

    public static Vector getAllSignatureAlgorithms() {
    }

    public static int getCipherType(int v) throws IOException {
    }

    static short getClientCertificateType(Certificate certificate0, Certificate certificate1) throws IOException {
    }

    public static Vector getDefaultDSSSignatureAlgorithms() {
    }

    public static Vector getDefaultECDSASignatureAlgorithms() {
    }

    public static Vector getDefaultRSASignatureAlgorithms() {
    }

    public static Vector getDefaultSupportedSignatureAlgorithms() {
    }

    public static int getEncryptionAlgorithm(int v) throws IOException {
        switch(v) {
            case 150: 
            case 0x97: 
            case 0x98: 
            case 0x99: 
            case 0x9A: 
            case 0x9B: {
                return 14;
            }
            case 0x9C: 
            case 0x9E: 
            case 0xA0: 
            case 0xA2: 
            case 0xA4: 
            case 0xA6: 
            case 0xA8: 
            case 170: 
            case 0xAC: 
            case 0xC02B: 
            case 0xC02D: 
            case 0xC02F: 
            case 0xC031: {
                return 10;
            }
            case 0x9D: 
            case 0x9F: 
            case 0xA1: 
            case 0xA3: 
            case 0xA5: 
            case 0xA7: 
            case 0xA9: 
            case 0xAB: 
            case 0xAD: 
            case 0xC02C: 
            case 0xC02E: 
            case 0xC030: 
            case 0xC032: {
                return 11;
            }
            case 4: 
            case 5: 
            case 24: 
            case 0x8A: 
            case 0x8E: 
            case 0x92: 
            case 0xC002: 
            case 0xC007: 
            case 0xC00C: 
            case 0xC011: 
            case 0xC016: 
            case 0xC033: {
                return 2;
            }
            case 10: 
            case 13: 
            case 16: 
            case 19: 
            case 22: 
            case 27: 
            case 0x8B: 
            case 0x8F: 
            case 0x93: 
            case 0xC003: 
            case 0xC008: 
            case 0xC00D: 
            case 0xC012: 
            case 0xC017: 
            case 0xC01A: 
            case 0xC01B: 
            case 0xC01C: 
            case 0xC034: {
                return 7;
            }
            case 0x2F: 
            case 0x30: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 60: 
            case 62: 
            case 0x3F: 
            case 0x40: 
            case 103: 
            case 108: 
            case 140: 
            case 0x90: 
            case 0x94: 
            case 0xAE: 
            case 0xB2: 
            case 0xB6: 
            case 0xC004: 
            case 0xC009: 
            case 0xC00E: 
            case 0xC013: 
            case 0xC018: 
            case 0xC01D: 
            case 0xC01E: 
            case 0xC01F: 
            case 0xC023: 
            case 0xC025: 
            case 0xC027: 
            case 0xC029: 
            case 0xC035: 
            case 0xC037: {
                return 8;
            }
            case 53: 
            case 54: 
            case 55: 
            case 56: 
            case 57: 
            case 58: 
            case 61: 
            case 104: 
            case 105: 
            case 106: 
            case 107: 
            case 109: 
            case 0x8D: 
            case 0x91: 
            case 0x95: 
            case 0xAF: 
            case 0xB3: 
            case 0xB7: 
            case 0xC005: 
            case 0xC00A: 
            case 0xC00F: 
            case 0xC014: 
            case 0xC019: 
            case 0xC020: 
            case 0xC021: 
            case 0xC022: 
            case 0xC024: 
            case 0xC026: 
            case 0xC028: 
            case 0xC02A: 
            case 0xC036: 
            case 0xC038: {
                return 9;
            }
            case 1: 
            case 2: 
            case 44: 
            case 45: 
            case 46: 
            case 0xC001: 
            case 0xC006: 
            case 0xC00B: 
            case 0xC010: 
            case 0xC015: 
            case 0xC039: {
                return 0;
            }
            case 59: 
            case 0xB0: 
            case 0xB1: 
            case 180: 
            case 0xB5: 
            case 0xB8: 
            case 0xB9: 
            case 0xC03A: 
            case 0xC03B: {
                return 0;
            }
            case 0xC07A: 
            case 0xC07C: 
            case 0xC07E: 
            case 0xC080: 
            case 0xC082: 
            case 0xC084: 
            case 0xC086: 
            case 0xC088: 
            case 0xC08A: 
            case 0xC08C: 
            case 0xC08E: 
            case 0xC090: 
            case 0xC092: {
                return 19;
            }
            case 0xC07B: 
            case 0xC07D: 
            case 0xC07F: 
            case 0xC081: 
            case 0xC083: 
            case 0xC085: 
            case 0xC087: 
            case 0xC089: 
            case 0xC08B: 
            case 0xC08D: 
            case 0xC08F: 
            case 0xC091: 
            case 0xC093: {
                return 20;
            }
            case 65: 
            case 66: 
            case 67: 
            case 68: 
            case 69: 
            case 70: 
            case 0xBA: 
            case 0xBB: 
            case 0xBC: 
            case 0xBD: 
            case 190: 
            case 0xBF: 
            case 0xC072: 
            case 0xC074: 
            case 0xC076: 
            case 0xC078: 
            case 49300: 
            case 0xC096: 
            case 0xC098: 
            case 0xC09A: {
                return 12;
            }
            case 0x84: 
            case 0x85: 
            case 0x86: 
            case 0x87: 
            case 0x88: 
            case 0x89: 
            case 0xC0: 
            case 0xC1: 
            case 0xC2: 
            case 0xC3: 
            case 0xC4: 
            case 0xC5: 
            case 0xC073: 
            case 0xC075: 
            case 0xC077: 
            case 0xC079: 
            case 0xC095: 
            case 0xC097: 
            case 0xC099: 
            case 0xC09B: {
                return 13;
            }
            case 0xC09C: 
            case 0xC09E: 
            case 0xC0A4: 
            case 0xC0A6: 
            case 0xC0AC: {
                return 15;
            }
            case 0xC09D: 
            case 0xC09F: 
            case 0xC0A5: 
            case 0xC0A7: 
            case 0xC0AD: {
                return 17;
            }
            case 0xC0A0: 
            case 0xC0A2: 
            case 0xC0A8: 
            case 0xC0AA: 
            case 0xC0AE: {
                return 16;
            }
            case 0xC0A1: 
            case 0xC0A3: 
            case 0xC0A9: 
            case 0xC0AB: 
            case 0xC0AF: {
                return 18;
            }
            case 0xCCA8: 
            case 0xCCA9: 
            case 0xCCAA: 
            case 0xCCAB: 
            case 0xCCAC: 
            case 0xCCAD: 
            case 0xCCAE: {
                return 102;
            }
            case 0xFF00: 
            case 0xFF02: 
            case 0xFF04: 
            case 0xFF10: 
            case 0xFF12: 
            case 0xFF14: {
                return 103;
            }
            case 0xFF01: 
            case 0xFF03: 
            case 0xFF05: 
            case 0xFF11: 
            case 0xFF13: 
            case 0xFF15: {
                return 104;
            }
            default: {
                throw new TlsFatalAlert(80);
            }
        }
    }

    public static byte[] getExtensionData(Hashtable hashtable0, Integer integer0) {
    }

    public static short getHashAlgorithmForPRFAlgorithm(int v) {
    }

    public static int getKeyExchangeAlgorithm(int v) throws IOException {
    }

    public static int getMACAlgorithm(int v) throws IOException {
        switch(v) {
            case 1: 
            case 4: 
            case 24: {
                return 1;
            }
            case 2: 
            case 5: 
            case 10: 
            case 13: 
            case 16: 
            case 19: 
            case 22: 
            case 27: 
            case 44: 
            case 45: 
            case 46: 
            case 0x2F: 
            case 0x30: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: 
            case 57: 
            case 58: 
            case 65: 
            case 66: 
            case 67: 
            case 68: 
            case 69: 
            case 70: 
            case 0x84: 
            case 0x85: 
            case 0x86: 
            case 0x87: 
            case 0x88: 
            case 0x89: 
            case 0x8A: 
            case 0x8B: 
            case 140: 
            case 0x8D: 
            case 0x8E: 
            case 0x8F: 
            case 0x90: 
            case 0x91: 
            case 0x92: 
            case 0x93: 
            case 0x94: 
            case 0x95: 
            case 150: 
            case 0x97: 
            case 0x98: 
            case 0x99: 
            case 0x9A: 
            case 0x9B: 
            case 0xC001: 
            case 0xC002: 
            case 0xC003: 
            case 0xC004: 
            case 0xC005: 
            case 0xC006: 
            case 0xC007: 
            case 0xC008: 
            case 0xC009: 
            case 0xC00A: 
            case 0xC00B: 
            case 0xC00C: 
            case 0xC00D: 
            case 0xC00E: 
            case 0xC00F: 
            case 0xC010: 
            case 0xC011: 
            case 0xC012: 
            case 0xC013: 
            case 0xC014: 
            case 0xC015: 
            case 0xC016: 
            case 0xC017: 
            case 0xC018: 
            case 0xC019: 
            case 0xC01A: 
            case 0xC01B: 
            case 0xC01C: 
            case 0xC01D: 
            case 0xC01E: 
            case 0xC01F: 
            case 0xC020: 
            case 0xC021: 
            case 0xC022: 
            case 0xC033: 
            case 0xC034: 
            case 0xC035: 
            case 0xC036: 
            case 0xC039: {
                return 2;
            }
            case 59: 
            case 60: 
            case 61: 
            case 62: 
            case 0x3F: 
            case 0x40: 
            case 103: 
            case 104: 
            case 105: 
            case 106: 
            case 107: 
            case 108: 
            case 109: 
            case 0xAE: 
            case 0xB0: 
            case 0xB2: 
            case 180: 
            case 0xB6: 
            case 0xB8: 
            case 0xBA: 
            case 0xBB: 
            case 0xBC: 
            case 0xBD: 
            case 190: 
            case 0xBF: 
            case 0xC0: 
            case 0xC1: 
            case 0xC2: 
            case 0xC3: 
            case 0xC4: 
            case 0xC5: 
            case 0xC023: 
            case 0xC025: 
            case 0xC027: 
            case 0xC029: 
            case 0xC037: 
            case 0xC03A: 
            case 0xC072: 
            case 0xC074: 
            case 0xC076: 
            case 0xC078: 
            case 49300: 
            case 0xC096: 
            case 0xC098: 
            case 0xC09A: {
                return 3;
            }
            case 0xAF: 
            case 0xB1: 
            case 0xB3: 
            case 0xB5: 
            case 0xB7: 
            case 0xB9: 
            case 0xC024: 
            case 0xC026: 
            case 0xC028: 
            case 0xC02A: 
            case 0xC038: 
            case 0xC03B: 
            case 0xC073: 
            case 0xC075: 
            case 0xC077: 
            case 0xC079: 
            case 0xC095: 
            case 0xC097: 
            case 0xC099: 
            case 0xC09B: {
                return 4;
            }
            case 0x9C: 
            case 0x9D: 
            case 0x9E: 
            case 0x9F: 
            case 0xA0: 
            case 0xA1: 
            case 0xA2: 
            case 0xA3: 
            case 0xA4: 
            case 0xA5: 
            case 0xA6: 
            case 0xA7: 
            case 0xA8: 
            case 0xA9: 
            case 170: 
            case 0xAB: 
            case 0xAC: 
            case 0xAD: 
            case 0xC02B: 
            case 0xC02C: 
            case 0xC02D: 
            case 0xC02E: 
            case 0xC02F: 
            case 0xC030: 
            case 0xC031: 
            case 0xC032: 
            case 0xC07A: 
            case 0xC07B: 
            case 0xC07C: 
            case 0xC07D: 
            case 0xC07E: 
            case 0xC07F: 
            case 0xC080: 
            case 0xC081: 
            case 0xC082: 
            case 0xC083: 
            case 0xC084: 
            case 0xC085: 
            case 0xC086: 
            case 0xC087: 
            case 0xC088: 
            case 0xC089: 
            case 0xC08A: 
            case 0xC08B: 
            case 0xC08C: 
            case 0xC08D: 
            case 0xC08E: 
            case 0xC08F: 
            case 0xC090: 
            case 0xC091: 
            case 0xC092: 
            case 0xC093: 
            case 0xC09C: 
            case 0xC09D: 
            case 0xC09E: 
            case 0xC09F: 
            case 0xC0A0: 
            case 0xC0A1: 
            case 0xC0A2: 
            case 0xC0A3: 
            case 0xC0A4: 
            case 0xC0A5: 
            case 0xC0A6: 
            case 0xC0A7: 
            case 0xC0A8: 
            case 0xC0A9: 
            case 0xC0AA: 
            case 0xC0AB: 
            case 0xC0AC: 
            case 0xC0AD: 
            case 0xC0AE: 
            case 0xC0AF: 
            case 0xCCA8: 
            case 0xCCA9: 
            case 0xCCAA: 
            case 0xCCAB: 
            case 0xCCAC: 
            case 0xCCAD: 
            case 0xCCAE: 
            case 0xFF00: 
            case 0xFF01: 
            case 0xFF02: 
            case 0xFF03: 
            case 0xFF04: 
            case 0xFF05: 
            case 0xFF10: 
            case 0xFF11: 
            case 0xFF12: 
            case 0xFF13: 
            case 0xFF14: 
            case 0xFF15: {
                return 0;
            }
            default: {
                throw new TlsFatalAlert(80);
            }
        }
    }

    public static ProtocolVersion getMinimumVersion(int v) {
    }

    public static ASN1ObjectIdentifier getOIDForHashAlgorithm(short v) {
    }

    public static Vector getSignatureAlgorithmsExtension(Hashtable hashtable0) throws IOException {
    }

    public static SignatureAndHashAlgorithm getSignatureAndHashAlgorithm(TlsContext tlsContext0, TlsSignerCredentials tlsSignerCredentials0) throws IOException {
        if(TlsUtils.isTLSv12(tlsContext0)) {
            SignatureAndHashAlgorithm signatureAndHashAlgorithm0 = tlsSignerCredentials0.getSignatureAndHashAlgorithm();
            if(signatureAndHashAlgorithm0 == null) {
                throw new TlsFatalAlert(80);
            }
            return signatureAndHashAlgorithm0;
        }
        return null;
    }

    public static Vector getUsableSignatureAlgorithms(Vector vector0) {
    }

    public static boolean hasExpectedEmptyExtensionData(Hashtable hashtable0, Integer integer0, short v) throws IOException {
    }

    public static boolean hasSigningCapability(short v) {
    }

    static void hmac_hash(Digest digest0, byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    public static TlsSession importSession(byte[] arr_b, SessionParameters sessionParameters0) {
        return new TlsSessionImpl(arr_b, sessionParameters0);
    }

    public static boolean isAEADCipherSuite(int v) throws IOException {
    }

    public static boolean isBlockCipherSuite(int v) throws IOException {
        return 1 == TlsUtils.getCipherType(v);
    }

    public static boolean isSSL(TlsContext tlsContext0) {
    }

    public static boolean isSignatureAlgorithmsExtensionAllowed(ProtocolVersion protocolVersion0) {
    }

    public static boolean isStreamCipherSuite(int v) throws IOException {
    }

    public static boolean isTLSv11(ProtocolVersion protocolVersion0) {
    }

    public static boolean isTLSv11(TlsContext tlsContext0) {
    }

    public static boolean isTLSv12(ProtocolVersion protocolVersion0) {
    }

    public static boolean isTLSv12(TlsContext tlsContext0) {
    }

    public static boolean isValidCipherSuiteForSignatureAlgorithms(int v, Vector vector0) {
    }

    public static boolean isValidCipherSuiteForVersion(int v, ProtocolVersion protocolVersion0) {
    }

    public static boolean isValidUint16(int v) {
    }

    public static boolean isValidUint16(long v) {
    }

    public static boolean isValidUint24(int v) {
    }

    public static boolean isValidUint24(long v) {
    }

    public static boolean isValidUint32(long v) {
    }

    public static boolean isValidUint48(long v) {
        return (0xFFFFFFFFFFFFL & v) == v;
    }

    public static boolean isValidUint64(long v) {
    }

    public static boolean isValidUint8(int v) {
    }

    public static boolean isValidUint8(long v) {
        return (0xFFL & v) == v;
    }

    public static boolean isValidUint8(short v) {
    }

    public static Vector parseSupportedSignatureAlgorithms(boolean z, InputStream inputStream0) throws IOException {
        int v = TlsUtils.readUint16(inputStream0);
        if(v >= 2 && (v & 1) == 0) {
            Vector vector0 = new Vector(v / 2);
            for(int v1 = 0; v1 < v / 2; ++v1) {
                SignatureAndHashAlgorithm signatureAndHashAlgorithm0 = SignatureAndHashAlgorithm.parse(inputStream0);
                if(!z && signatureAndHashAlgorithm0.getSignature() == 0) {
                    throw new TlsFatalAlert(0x2F);
                }
                vector0.addElement(signatureAndHashAlgorithm0);
            }
            return vector0;
        }
        throw new TlsFatalAlert(50);
    }

    public static ASN1Primitive readASN1Object(byte[] arr_b) throws IOException {
    }

    public static byte[] readAllOrNothing(int v, InputStream inputStream0) throws IOException {
        if(v < 1) {
            return TlsUtils.EMPTY_BYTES;
        }
        byte[] arr_b = new byte[v];
        int v1 = Streams.readFully(inputStream0, arr_b);
        if(v1 == 0) {
            return null;
        }
        if(v1 == v) {
            return arr_b;
        }
        throw new EOFException();
    }

    public static ASN1Primitive readDERObject(byte[] arr_b) throws IOException {
    }

    public static void readFully(byte[] arr_b, InputStream inputStream0) throws IOException {
    }

    public static byte[] readFully(int v, InputStream inputStream0) throws IOException {
        if(v < 1) {
            return TlsUtils.EMPTY_BYTES;
        }
        byte[] arr_b = new byte[v];
        if(v == Streams.readFully(inputStream0, arr_b)) {
            return arr_b;
        }
        throw new EOFException();
    }

    public static byte[] readOpaque16(InputStream inputStream0) throws IOException {
        return TlsUtils.readFully(TlsUtils.readUint16(inputStream0), inputStream0);
    }

    public static byte[] readOpaque24(InputStream inputStream0) throws IOException {
    }

    public static byte[] readOpaque8(InputStream inputStream0) throws IOException {
        return TlsUtils.readFully(TlsUtils.readUint8(inputStream0), inputStream0);
    }

    public static Vector readSignatureAlgorithmsExtension(byte[] arr_b) throws IOException {
    }

    public static int readUint16(InputStream inputStream0) throws IOException {
    }

    public static int readUint16(byte[] arr_b, int v) {
    }

    public static int[] readUint16Array(int v, InputStream inputStream0) throws IOException {
    }

    public static int readUint24(InputStream inputStream0) throws IOException {
    }

    public static int readUint24(byte[] arr_b, int v) {
        int v1 = v + 1;
        return arr_b[v1 + 1] & 0xFF | ((arr_b[v] & 0xFF) << 16 | (arr_b[v1] & 0xFF) << 8);
    }

    public static long readUint32(InputStream inputStream0) throws IOException {
        int v = inputStream0.read();
        int v1 = inputStream0.read();
        int v2 = inputStream0.read();
        int v3 = inputStream0.read();
        if(v3 >= 0) {
            return ((long)(v3 | (v << 24 | v1 << 16 | v2 << 8))) & 0xFFFFFFFFL;
        }
        throw new EOFException();
    }

    public static long readUint32(byte[] arr_b, int v) {
        int v1 = v + 1;
        int v2 = v1 + 1;
        return ((long)(arr_b[v2 + 1] & 0xFF | ((arr_b[v] & 0xFF) << 24 | (arr_b[v1] & 0xFF) << 16 | (arr_b[v2] & 0xFF) << 8))) & 0xFFFFFFFFL;
    }

    public static long readUint48(InputStream inputStream0) throws IOException {
    }

    public static long readUint48(byte[] arr_b, int v) {
    }

    public static short readUint8(InputStream inputStream0) throws IOException {
    }

    public static short readUint8(byte[] arr_b, int v) {
    }

    public static short[] readUint8Array(int v, InputStream inputStream0) throws IOException {
    }

    public static ProtocolVersion readVersion(InputStream inputStream0) throws IOException {
    }

    public static ProtocolVersion readVersion(byte[] arr_b, int v) throws IOException {
    }

    public static int readVersionRaw(InputStream inputStream0) throws IOException {
    }

    public static int readVersionRaw(byte[] arr_b, int v) throws IOException {
    }

    static void trackHashAlgorithms(TlsHandshakeHash tlsHandshakeHash0, Vector vector0) {
    }

    static void validateKeyUsage(org.bouncycastle.asn1.x509.Certificate certificate0, int v) throws IOException {
        Extensions extensions0 = certificate0.getTBSCertificate().getExtensions();
        if(extensions0 != null) {
            KeyUsage keyUsage0 = KeyUsage.fromExtensions(extensions0);
            if(keyUsage0 != null && (keyUsage0.getBytes()[0] & 0xFF & v) != v) {
                throw new TlsFatalAlert(46);
            }
        }
    }

    private static Vector vectorOfOne(Object object0) {
    }

    public static void verifySupportedSignatureAlgorithm(Vector vector0, SignatureAndHashAlgorithm signatureAndHashAlgorithm0) throws IOException {
    }

    public static void writeGMTUnixTime(byte[] arr_b, int v) {
        int v1 = (int)(System.currentTimeMillis() / 1000L);
        arr_b[v] = (byte)(v1 >>> 24);
        arr_b[v + 1] = (byte)(v1 >>> 16);
        arr_b[v + 2] = (byte)(v1 >>> 8);
        arr_b[v + 3] = (byte)v1;
    }

    public static void writeOpaque16(byte[] arr_b, OutputStream outputStream0) throws IOException {
    }

    public static void writeOpaque24(byte[] arr_b, OutputStream outputStream0) throws IOException {
    }

    public static void writeOpaque8(byte[] arr_b, OutputStream outputStream0) throws IOException {
    }

    public static void writeUint16(int v, OutputStream outputStream0) throws IOException {
    }

    public static void writeUint16(int v, byte[] arr_b, int v1) {
    }

    public static void writeUint16Array(int[] arr_v, OutputStream outputStream0) throws IOException {
        for(int v = 0; v < arr_v.length; ++v) {
            TlsUtils.writeUint16(arr_v[v], outputStream0);
        }
    }

    public static void writeUint16Array(int[] arr_v, byte[] arr_b, int v) throws IOException {
    }

    public static void writeUint16ArrayWithUint16Length(int[] arr_v, OutputStream outputStream0) throws IOException {
        int v = arr_v.length * 2;
        TlsUtils.checkUint16(v);
        TlsUtils.writeUint16(v, outputStream0);
        TlsUtils.writeUint16Array(arr_v, outputStream0);
    }

    public static void writeUint16ArrayWithUint16Length(int[] arr_v, byte[] arr_b, int v) throws IOException {
    }

    public static void writeUint24(int v, OutputStream outputStream0) throws IOException {
    }

    public static void writeUint24(int v, byte[] arr_b, int v1) {
    }

    public static void writeUint32(long v, OutputStream outputStream0) throws IOException {
    }

    public static void writeUint32(long v, byte[] arr_b, int v1) {
    }

    public static void writeUint48(long v, OutputStream outputStream0) throws IOException {
    }

    public static void writeUint48(long v, byte[] arr_b, int v1) {
    }

    public static void writeUint64(long v, OutputStream outputStream0) throws IOException {
        outputStream0.write(((int)(((byte)(((int)(v >>> 56)))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 0x30)))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 40)))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 0x20)))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 24)))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 16)))))));
        outputStream0.write(((int)(((byte)(((int)(v >>> 8)))))));
        outputStream0.write(((int)(((byte)(((int)v))))));
    }

    public static void writeUint64(long v, byte[] arr_b, int v1) {
    }

    public static void writeUint8(int v, OutputStream outputStream0) throws IOException {
    }

    public static void writeUint8(int v, byte[] arr_b, int v1) {
        arr_b[v1] = (byte)v;
    }

    public static void writeUint8(short v, OutputStream outputStream0) throws IOException {
    }

    public static void writeUint8(short v, byte[] arr_b, int v1) {
    }

    public static void writeUint8Array(short[] arr_v, OutputStream outputStream0) throws IOException {
    }

    public static void writeUint8Array(short[] arr_v, byte[] arr_b, int v) throws IOException {
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            TlsUtils.writeUint8(arr_v[v1], arr_b, v);
            ++v;
        }
    }

    public static void writeUint8ArrayWithUint8Length(short[] arr_v, OutputStream outputStream0) throws IOException {
    }

    public static void writeUint8ArrayWithUint8Length(short[] arr_v, byte[] arr_b, int v) throws IOException {
    }

    public static void writeVersion(ProtocolVersion protocolVersion0, OutputStream outputStream0) throws IOException {
    }

    public static void writeVersion(ProtocolVersion protocolVersion0, byte[] arr_b, int v) {
    }
}

