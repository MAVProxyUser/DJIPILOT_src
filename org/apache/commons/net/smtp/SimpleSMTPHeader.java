package org.apache.commons.net.smtp;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SimpleSMTPHeader {
    private StringBuffer __cc;
    private final String __from;
    private final StringBuffer __headerFields;
    private final String __subject;
    private final String __to;
    private boolean hasHeaderDate;

    public SimpleSMTPHeader(String s, String s1, String s2) {
    }

    public void addCC(String s) {
    }

    public void addHeaderField(String s, String s1) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss Z", Locale.ENGLISH);
        if(!this.hasHeaderDate) {
            this.addHeaderField("Date", simpleDateFormat0.format(new Date()));
        }
        if(this.__headerFields.length() > 0) {
            stringBuilder0.append(this.__headerFields.toString());
        }
        stringBuilder0.append("From: ");
        stringBuilder0.append(this.__from);
        stringBuilder0.append("\n");
        if(this.__to != null) {
            stringBuilder0.append("To: ");
            stringBuilder0.append(this.__to);
            stringBuilder0.append("\n");
        }
        if(this.__cc != null) {
            stringBuilder0.append("Cc: ");
            stringBuilder0.append(this.__cc.toString());
            stringBuilder0.append("\n");
        }
        if(this.__subject != null) {
            stringBuilder0.append("Subject: ");
            stringBuilder0.append(this.__subject);
            stringBuilder0.append("\n");
        }
        stringBuilder0.append('\n');
        return stringBuilder0.toString();
    }
}

