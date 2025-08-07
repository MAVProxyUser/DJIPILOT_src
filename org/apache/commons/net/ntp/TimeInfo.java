package org.apache.commons.net.ntp;

import java.net.InetAddress;
import java.util.List;

public class TimeInfo {
    private List _comments;
    private Long _delay;
    private boolean _detailsComputed;
    private final NtpV3Packet _message;
    private Long _offset;
    private final long _returnTime;

    public TimeInfo(NtpV3Packet ntpV3Packet0, long v) {
        this(ntpV3Packet0, v, null, true);
    }

    public TimeInfo(NtpV3Packet ntpV3Packet0, long v, List list0) {
    }

    public TimeInfo(NtpV3Packet ntpV3Packet0, long v, List list0, boolean z) {
    }

    public TimeInfo(NtpV3Packet ntpV3Packet0, long v, boolean z) {
    }

    public void addComment(String s) {
    }

    public void computeDetails() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public InetAddress getAddress() {
    }

    public List getComments() {
    }

    public Long getDelay() {
    }

    public NtpV3Packet getMessage() {
    }

    public Long getOffset() {
    }

    public long getReturnTime() {
    }

    @Override
    public int hashCode() {
    }
}

