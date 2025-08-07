package com.adobe.xmp.impl;

import com.adobe.xmp.XMPDateTime;
import com.adobe.xmp.XMPException;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class XMPDateTimeImpl implements XMPDateTime {
    private TimeZone aZh;
    private int aZi;
    private boolean aZj;
    private boolean aZk;
    private boolean aZl;
    private int day;
    private int hour;
    private int minute;
    private int month;
    private int second;
    private int year;

    public XMPDateTimeImpl() {
        this.year = 0;
        this.month = 0;
        this.day = 0;
        this.hour = 0;
        this.minute = 0;
        this.second = 0;
        this.aZh = null;
        this.aZj = false;
        this.aZk = false;
        this.aZl = false;
    }

    public XMPDateTimeImpl(String s) throws XMPException {
    }

    public XMPDateTimeImpl(Calendar calendar0) {
    }

    public XMPDateTimeImpl(Date date0, TimeZone timeZone0) {
        this.year = 0;
        this.month = 0;
        this.day = 0;
        this.hour = 0;
        this.minute = 0;
        this.second = 0;
        this.aZh = null;
        this.aZj = false;
        this.aZk = false;
        this.aZl = false;
        GregorianCalendar gregorianCalendar0 = new GregorianCalendar(timeZone0);
        gregorianCalendar0.setTime(date0);
        this.year = gregorianCalendar0.get(1);
        this.month = gregorianCalendar0.get(2) + 1;
        this.day = gregorianCalendar0.get(5);
        this.hour = gregorianCalendar0.get(11);
        this.minute = gregorianCalendar0.get(12);
        this.second = gregorianCalendar0.get(13);
        this.aZi = gregorianCalendar0.get(14) * 1000000;
        this.aZh = timeZone0;
        this.aZl = true;
        this.aZk = true;
        this.aZj = true;
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public void cD(int v) {
    }

    @Override
    public int compareTo(Object object0) {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public Calendar getCalendar() {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public int getDay() {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public int getHour() {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public int getMinute() {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public int getMonth() {
        return this.month;
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public int getSecond() {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public TimeZone getTimeZone() {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public int getYear() {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public int rE() {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public boolean rF() {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public boolean rG() {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public boolean rH() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override  // com.adobe.xmp.XMPDateTime
    public String rI() {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public void setDay(int v) {
        if(v < 1) {
            this.day = 1;
        }
        else if(v > 0x1F) {
            this.day = 0x1F;
        }
        else {
            this.day = v;
        }
        this.aZj = true;
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public void setHour(int v) {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public void setMinute(int v) {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public void setMonth(int v) {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public void setSecond(int v) {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public void setTimeZone(TimeZone timeZone0) {
    }

    @Override  // com.adobe.xmp.XMPDateTime
    public void setYear(int v) {
    }

    @Override
    public String toString() {
        return "";
    }
}

