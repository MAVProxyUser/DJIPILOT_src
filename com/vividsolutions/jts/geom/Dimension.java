package com.vividsolutions.jts.geom;

public class Dimension {
    public static final int A;
    public static final int L;
    public static final int P;
    public static final int TRUE;
    public static final int iCm;
    public static final int iCn;

    public static char Dj(int v) {
        switch(v) {
            case -3: {
                return '*';
            }
            case -2: {
                return 'T';
            }
            case -1: {
                return 'F';
            }
            case 0: {
                return '0';
            }
            case 1: {
                return '1';
            }
            case 2: {
                return '2';
            }
            default: {
                throw new IllegalArgumentException("Unknown dimension value: " + v);
            }
        }
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwww(char c) {
    }
}

