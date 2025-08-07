package org.apache.commons.net.ntp;

import java.net.DatagramPacket;

public interface NtpV3Packet {
    public static final int LI_ALARM_CONDITION;
    public static final int LI_LAST_MINUTE_HAS_59_SECONDS;
    public static final int LI_LAST_MINUTE_HAS_61_SECONDS;
    public static final int LI_NO_WARNING;
    public static final int MODE_BROADCAST;
    public static final int MODE_CLIENT;
    public static final int MODE_CONTROL_MESSAGE;
    public static final int MODE_PRIVATE;
    public static final int MODE_RESERVED;
    public static final int MODE_SERVER;
    public static final int MODE_SYMMETRIC_ACTIVE;
    public static final int MODE_SYMMETRIC_PASSIVE;
    public static final int NTP_MAXCLOCK;
    public static final int NTP_MAXPOLL;
    public static final int NTP_MINCLOCK;
    public static final int NTP_MINPOLL;
    public static final int NTP_PORT;
    public static final String TYPE_DAYTIME;
    public static final String TYPE_ICMP;
    public static final String TYPE_NTP;
    public static final String TYPE_TIME;
    public static final int VERSION_3;
    public static final int VERSION_4;

    DatagramPacket getDatagramPacket();

    int getLeapIndicator();

    int getMode();

    String getModeName();

    TimeStamp getOriginateTimeStamp();

    int getPoll();

    int getPrecision();

    TimeStamp getReceiveTimeStamp();

    int getReferenceId();

    String getReferenceIdString();

    TimeStamp getReferenceTimeStamp();

    int getRootDelay();

    double getRootDelayInMillisDouble();

    int getRootDispersion();

    long getRootDispersionInMillis();

    double getRootDispersionInMillisDouble();

    int getStratum();

    TimeStamp getTransmitTimeStamp();

    String getType();

    int getVersion();

    void setDatagramPacket(DatagramPacket arg1);

    void setLeapIndicator(int arg1);

    void setMode(int arg1);

    void setOriginateTimeStamp(TimeStamp arg1);

    void setPoll(int arg1);

    void setPrecision(int arg1);

    void setReceiveTimeStamp(TimeStamp arg1);

    void setReferenceId(int arg1);

    void setReferenceTime(TimeStamp arg1);

    void setRootDelay(int arg1);

    void setRootDispersion(int arg1);

    void setStratum(int arg1);

    void setTransmitTime(TimeStamp arg1);

    void setVersion(int arg1);
}

