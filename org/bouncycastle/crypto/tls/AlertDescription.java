package org.bouncycastle.crypto.tls;

public class AlertDescription {
    public static final short access_denied;
    public static final short bad_certificate;
    public static final short bad_certificate_hash_value;
    public static final short bad_certificate_status_response;
    public static final short bad_record_mac;
    public static final short certificate_expired;
    public static final short certificate_revoked;
    public static final short certificate_unknown;
    public static final short certificate_unobtainable;
    public static final short close_notify;
    public static final short decode_error;
    public static final short decompression_failure;
    public static final short decrypt_error;
    public static final short decryption_failed;
    public static final short export_restriction;
    public static final short handshake_failure;
    public static final short illegal_parameter;
    public static final short inappropriate_fallback;
    public static final short insufficient_security;
    public static final short internal_error;
    public static final short no_certificate;
    public static final short no_renegotiation;
    public static final short protocol_version;
    public static final short record_overflow;
    public static final short unexpected_message;
    public static final short unknown_ca;
    public static final short unknown_psk_identity;
    public static final short unrecognized_name;
    public static final short unsupported_certificate;
    public static final short unsupported_extension;
    public static final short user_canceled;

    public static String getName(short v) {
    }

    public static String getText(short v) {
    }
}

