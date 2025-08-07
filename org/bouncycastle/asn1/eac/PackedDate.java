package org.bouncycastle.asn1.eac;

import java.text.ParseException;
import java.util.Date;
import java.util.Locale;
import org.bouncycastle.util.Arrays;

public class PackedDate {
    private byte[] time;

    public PackedDate(String s) {
    }

    public PackedDate(Date date0) {
    }

    public PackedDate(Date date0, Locale locale0) {
    }

    PackedDate(byte[] arr_b) {
        this.time = arr_b;
    }

    private byte[] convert(String s) {
        char[] arr_c = s.toCharArray();
        byte[] arr_b = new byte[6];
        for(int v = 0; v != 6; ++v) {
            arr_b[v] = (byte)(arr_c[v] - 0x30);
        }
        return arr_b;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Date getDate() throws ParseException {
    }

    public byte[] getEncoding() {
        return Arrays.clone(this.time);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.time);
    }

    @Override
    public String toString() {
    }
}

