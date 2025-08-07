package com.drew.metadata;

public class Age {
    private final int hqL;
    private final int hqM;
    private final int hqN;
    private final int hqO;
    private final int hqP;
    private final int hqQ;

    public Age(int v, int v1, int v2, int v3, int v4, int v5) {
        this.hqL = v;
        this.hqM = v1;
        this.hqN = v2;
        this.hqO = v3;
        this.hqP = v4;
        this.hqQ = v5;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, int v, String s) {
        if(v == 0) {
            return;
        }
        if(stringBuilder0.length() != 0) {
            stringBuilder0.append(' ');
        }
        stringBuilder0.append(v);
        stringBuilder0.append(' ');
        stringBuilder0.append(s);
        if(v != 1) {
            stringBuilder0.append('s');
        }
    }

    public String cdc() {
        StringBuilder stringBuilder0 = new StringBuilder();
        Age.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, this.hqL, "year");
        Age.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, this.hqM, "month");
        Age.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, this.hqN, "day");
        Age.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, this.hqO, "hour");
        Age.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, this.hqP, "minute");
        Age.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, this.hqQ, "second");
        return stringBuilder0.toString();
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getDays() {
    }

    public int getHours() {
    }

    public int getMinutes() {
    }

    public int getMonths() {
    }

    public int getSeconds() {
    }

    public int getYears() {
    }

    @Override
    public int hashCode() {
    }

    public static Age pq(String s) {
    }

    @Override
    public String toString() {
    }
}

