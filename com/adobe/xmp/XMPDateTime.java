package com.adobe.xmp;

import java.util.Calendar;
import java.util.TimeZone;

public interface XMPDateTime extends Comparable {
    void cD(int arg1);

    Calendar getCalendar();

    int getDay();

    int getHour();

    int getMinute();

    int getMonth();

    int getSecond();

    TimeZone getTimeZone();

    int getYear();

    int rE();

    boolean rF();

    boolean rG();

    boolean rH();

    String rI();

    void setDay(int arg1);

    void setHour(int arg1);

    void setMinute(int arg1);

    void setMonth(int arg1);

    void setSecond(int arg1);

    void setTimeZone(TimeZone arg1);

    void setYear(int arg1);
}

