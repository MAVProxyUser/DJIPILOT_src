package org.bouncycastle.crypto.tls;

import java.io.IOException;

public final class ProtocolVersion {
    public static final ProtocolVersion DTLSv10;
    public static final ProtocolVersion DTLSv12;
    public static final ProtocolVersion SSLv3;
    public static final ProtocolVersion TLSv10;
    public static final ProtocolVersion TLSv11;
    public static final ProtocolVersion TLSv12;
    private String name;
    private int version;

    static {
    }

    private ProtocolVersion(int v, String s) {
        this.version = v & 0xFFFF;
        this.name = s;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public boolean equals(ProtocolVersion protocolVersion0) {
    }

    public static ProtocolVersion get(int v, int v1) throws IOException {
    }

    public ProtocolVersion getEquivalentTLSVersion() {
    }

    public int getFullVersion() {
    }

    public int getMajorVersion() {
    }

    public int getMinorVersion() {
    }

    private static ProtocolVersion getUnknownVersion(int v, int v1, String s) throws IOException {
    }

    @Override
    public int hashCode() {
        return this.version;
    }

    public boolean isDTLS() {
    }

    public boolean isEqualOrEarlierVersionOf(ProtocolVersion protocolVersion0) {
        if(this.getMajorVersion() != protocolVersion0.getMajorVersion()) {
            return false;
        }
        int v = protocolVersion0.getMinorVersion() - this.getMinorVersion();
        return this.isDTLS() ? v <= 0 : v >= 0;
    }

    public boolean isLaterVersionOf(ProtocolVersion protocolVersion0) {
        if(this.getMajorVersion() != protocolVersion0.getMajorVersion()) {
            return false;
        }
        int v = protocolVersion0.getMinorVersion() - this.getMinorVersion();
        return this.isDTLS() ? v > 0 : v < 0;
    }

    public boolean isSSL() {
    }

    public boolean isTLS() {
        return this.getMajorVersion() == 3;
    }

    @Override
    public String toString() {
        return this.name;
    }
}

