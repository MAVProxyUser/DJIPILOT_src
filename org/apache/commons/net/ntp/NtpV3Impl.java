package org.apache.commons.net.ntp;

import java.net.DatagramPacket;
import java.util.Arrays;

public class NtpV3Impl implements NtpV3Packet {
    private static final int LI_INDEX;
    private static final int LI_SHIFT;
    private static final int MODE_INDEX;
    private static final int MODE_SHIFT;
    private static final int ORIGINATE_TIMESTAMP_INDEX;
    private static final int POLL_INDEX;
    private static final int PRECISION_INDEX;
    private static final int RECEIVE_TIMESTAMP_INDEX;
    private static final int REFERENCE_ID_INDEX;
    private static final int REFERENCE_TIMESTAMP_INDEX;
    private static final int ROOT_DELAY_INDEX;
    private static final int ROOT_DISPERSION_INDEX;
    private static final int STRATUM_INDEX;
    private static final int TRANSMIT_TIMESTAMP_INDEX;
    private static final int VERSION_INDEX;
    private static final int VERSION_SHIFT;
    private final byte[] buf;
    private volatile DatagramPacket dp;

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public DatagramPacket getDatagramPacket() {
    }

    private int getInt(int v) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public int getLeapIndicator() {
    }

    private long getLong(int v) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public int getMode() {
        return NtpV3Impl.ui(this.buf[0]) & 7;
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public String getModeName() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public TimeStamp getOriginateTimeStamp() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public int getPoll() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public int getPrecision() {
        return this.buf[3];
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public TimeStamp getReceiveTimeStamp() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public int getReferenceId() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public String getReferenceIdString() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public TimeStamp getReferenceTimeStamp() {
        return this.getTimestamp(16);
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public int getRootDelay() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public double getRootDelayInMillisDouble() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public int getRootDispersion() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public long getRootDispersionInMillis() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public double getRootDispersionInMillisDouble() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public int getStratum() {
    }

    private TimeStamp getTimestamp(int v) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public TimeStamp getTransmitTimeStamp() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public String getType() {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public int getVersion() {
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.buf);
    }

    private String idAsHex() {
    }

    private String idAsIPAddress() {
    }

    private String idAsString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v = 0; v <= 3; ++v) {
            int v1 = (char)this.buf[v + 12];
            if(v1 == 0) {
                break;
            }
            stringBuilder0.append(((char)v1));
        }
        return stringBuilder0.toString();
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setDatagramPacket(DatagramPacket datagramPacket0) {
    }

    private void setInt(int v, int v1) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setLeapIndicator(int v) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setMode(int v) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setOriginateTimeStamp(TimeStamp timeStamp0) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setPoll(int v) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setPrecision(int v) {
        this.buf[3] = (byte)(v & 0xFF);
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setReceiveTimeStamp(TimeStamp timeStamp0) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setReferenceId(int v) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setReferenceTime(TimeStamp timeStamp0) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setRootDelay(int v) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setRootDispersion(int v) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setStratum(int v) {
    }

    private void setTimestamp(int v, TimeStamp timeStamp0) {
        long v1 = timeStamp0 == null ? 0L : timeStamp0.ntpValue();
        for(int v2 = 7; v2 >= 0; --v2) {
            this.buf[v + v2] = (byte)(((int)(0xFFL & v1)));
            v1 >>>= 8;
        }
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setTransmitTime(TimeStamp timeStamp0) {
    }

    @Override  // org.apache.commons.net.ntp.NtpV3Packet
    public void setVersion(int v) {
    }

    @Override
    public String toString() {
    }

    protected static final int ui(byte b) {
    }

    protected static final long ul(byte b) {
    }
}

