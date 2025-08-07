package com.google.android.gms.common.server.response;

import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Stack;

public class FastParser {
    public static class ParseException extends Exception {
        public ParseException(String s) {
        }

        public ParseException(String s, Throwable throwable0) {
        }

        public ParseException(Throwable throwable0) {
        }
    }

    interface zaa {
        Object zah(FastParser arg1, BufferedReader arg2) throws ParseException, IOException;
    }

    private final char[] zaqb;
    private final char[] zaqc;
    private final char[] zaqd;
    private final StringBuilder zaqe;
    private final StringBuilder zaqf;
    private static final char[] zaqg;
    private static final char[] zaqh;
    private static final char[] zaqi;
    private static final char[] zaqj;
    private static final char[] zaqk;
    private static final char[] zaql;
    private final Stack zaqm;
    private static final zaa zaqn;
    private static final zaa zaqo;
    private static final zaa zaqp;
    private static final zaa zaqq;
    private static final zaa zaqr;
    private static final zaa zaqs;
    private static final zaa zaqt;
    private static final zaa zaqu;

    static {
    }

    public void parse(InputStream inputStream0, FastJsonResponse fastJsonResponse0) throws ParseException {
        BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0), 0x400);
        try {
            this.zaqm.push(Integer.valueOf(0));
            int v = this.zaj(bufferedReader0);
            switch(v) {
                case 0: {
                    throw new ParseException("No data to parse");
                }
                case 91: {
                    this.zaqm.push(Integer.valueOf(5));
                    Map map0 = fastJsonResponse0.getFieldMappings();
                    if(map0.size() == 1) {
                        Object object0 = map0.entrySet().iterator().next();
                        Field fastJsonResponse$Field0 = (Field)((Map.Entry)object0).getValue();
                        ArrayList arrayList0 = this.zaa(bufferedReader0, fastJsonResponse$Field0);
                        fastJsonResponse0.addConcreteTypeArrayInternal(fastJsonResponse$Field0, fastJsonResponse$Field0.zapv, arrayList0);
                        goto label_18;
                    }
                    throw new ParseException("Object array response class must have a single Field");
                }
                case 0x7B: {
                    break;
                }
                default: {
                    throw new ParseException("Unexpected token: " + ((char)v));
                }
            }
            this.zaqm.push(Integer.valueOf(1));
            this.zaa(bufferedReader0, fastJsonResponse0);
        label_18:
            this.zak(0);
        }
        catch(IOException iOException0) {
            try {
                throw new ParseException(iOException0);
            }
            catch(Throwable throwable0) {
                try {
                label_24:
                    bufferedReader0.close();
                }
                catch(IOException unused_ex) {
                    Log.w("FastParser", "Failed to close reader while parsing.");
                }
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            goto label_24;
        }
        try {
            bufferedReader0.close();
        }
        catch(IOException unused_ex) {
            Log.w("FastParser", "Failed to close reader while parsing.");
        }
    }

    static int zaa(FastParser fastParser0, BufferedReader bufferedReader0) throws ParseException, IOException {
        return fastParser0.zad(bufferedReader0);
    }

    private final int zaa(BufferedReader bufferedReader0, char[] arr_c) throws ParseException, IOException {
        char c = this.zaj(bufferedReader0);
        switch(c) {
            case 0: {
                throw new ParseException("Unexpected EOF");
            }
            case 44: {
                throw new ParseException("Missing value");
            }
            case 110: {
                this.zab(bufferedReader0, FastParser.zaqg);
                return 0;
            }
            default: {
                bufferedReader0.mark(0x400);
                if(c != 34) {
                    goto label_18;
                }
                int v = 0;
                int v1 = 0;
                while(v < arr_c.length && bufferedReader0.read(arr_c, v, 1) != -1) {
                    int v2 = arr_c[v];
                    if(!Character.isISOControl(((char)v2))) {
                        if(v2 == 34 && v1 == 0) {
                            bufferedReader0.reset();
                            bufferedReader0.skip(((long)(v + 1)));
                            return v;
                        }
                        v1 = v2 == 92 ? v1 ^ 1 : 0;
                        ++v;
                        continue;
                    }
                    throw new ParseException("Unexpected control character while reading string");
                label_18:
                    arr_c[0] = c;
                    v = 1;
                    while(true) {
                    label_20:
                        if(v >= arr_c.length || bufferedReader0.read(arr_c, v, 1) == -1) {
                            throw v == arr_c.length ? new ParseException("Absurdly long value") : new ParseException("Unexpected EOF");
                        }
                        switch(arr_c[v]) {
                            case 44: 
                            case 0x7D: {
                                bufferedReader0.reset();
                                bufferedReader0.skip(((long)(v - 1)));
                                arr_c[v] = '\u0000';
                                return v;
                            }
                        }
                        if(!Character.isWhitespace(arr_c[v]) && arr_c[v] != 93) {
                            ++v;
                            goto label_20;
                        }
                        bufferedReader0.reset();
                        bufferedReader0.skip(((long)(v - 1)));
                        arr_c[v] = '\u0000';
                        return v;
                    }
                }
                throw v == arr_c.length ? new ParseException("Absurdly long value") : new ParseException("Unexpected EOF");
            }
        }
    }

    private final String zaa(BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    private final String zaa(BufferedReader bufferedReader0, char[] arr_c, StringBuilder stringBuilder0, char[] arr_c1) throws ParseException, IOException {
    }

    private final ArrayList zaa(BufferedReader bufferedReader0, Field fastJsonResponse$Field0) throws ParseException, IOException {
    }

    private final ArrayList zaa(BufferedReader bufferedReader0, zaa fastParser$zaa0) throws ParseException, IOException {
    }

    static boolean zaa(FastParser fastParser0, BufferedReader bufferedReader0, boolean z) throws ParseException, IOException {
    }

    private final boolean zaa(BufferedReader bufferedReader0, FastJsonResponse fastJsonResponse0) throws ParseException, IOException {
    }

    private final boolean zaa(BufferedReader bufferedReader0, boolean z) throws ParseException, IOException {
    }

    static long zab(FastParser fastParser0, BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    private final String zab(BufferedReader bufferedReader0) throws ParseException, IOException {
        bufferedReader0.mark(0x400);
        int v = this.zaj(bufferedReader0);
        switch(v) {
            case 34: {
                if(bufferedReader0.read(this.zaqb) != -1) {
                    int v6 = this.zaqb[0];
                    int v7 = 0;
                    do {
                        if(v6 == 34 && v7 == 0) {
                        label_52:
                            int v8 = this.zaj(bufferedReader0);
                            switch(v8) {
                                case 44: {
                                    this.zak(2);
                                    return this.zaa(bufferedReader0);
                                }
                                case 0x7D: {
                                    break;
                                }
                                default: {
                                    throw new ParseException("Unexpected token " + ((char)v8));
                                }
                            }
                            this.zak(2);
                            return null;
                        }
                        v7 = v6 == 92 ? v7 ^ 1 : 0;
                        if(bufferedReader0.read(this.zaqb) == -1) {
                            throw new ParseException("Unexpected EOF while parsing string");
                        }
                        v6 = this.zaqb[0];
                    }
                    while(!Character.isISOControl(((char)v6)));
                    throw new ParseException("Unexpected control character while reading string");
                }
                throw new ParseException("Unexpected EOF while parsing string");
            }
            case 44: {
                throw new ParseException("Missing value");
            }
            default: {
                int v1 = 1;
                switch(v) {
                    case 91: {
                        goto label_8;
                    }
                    case 0x7B: {
                        goto label_35;
                    }
                }
                bufferedReader0.reset();
                this.zaa(bufferedReader0, this.zaqd);
                goto label_52;
            label_8:
                this.zaqm.push(Integer.valueOf(5));
                bufferedReader0.mark(0x20);
                if(this.zaj(bufferedReader0) == 93) {
                    this.zak(5);
                    goto label_52;
                }
                bufferedReader0.reset();
                int v2 = 0;
                int v3 = 0;
                while(v1 > 0) {
                    int v4 = this.zaj(bufferedReader0);
                    if(v4 != 0) {
                        if(!Character.isISOControl(((char)v4))) {
                            if(v4 == 34 && v2 == 0) {
                                v3 ^= 1;
                            }
                            if(v4 == 91 && v3 == 0) {
                                ++v1;
                            }
                            if(v4 == 93 && v3 == 0) {
                                --v1;
                            }
                            if(v4 == 92 && v3 != 0) {
                                v2 ^= 1;
                                continue;
                            }
                            v2 = 0;
                            continue;
                        }
                        throw new ParseException("Unexpected control character while reading array");
                    }
                    throw new ParseException("Unexpected EOF while parsing array");
                }
                this.zak(5);
                goto label_52;
            label_35:
                this.zaqm.push(Integer.valueOf(1));
                bufferedReader0.mark(0x20);
                int v5 = this.zaj(bufferedReader0);
                if(v5 == 0x7D) {
                    this.zak(1);
                    goto label_52;
                }
                if(v5 == 34) {
                    bufferedReader0.reset();
                    this.zaa(bufferedReader0);
                    while(this.zab(bufferedReader0) != null) {
                    }
                    this.zak(1);
                    goto label_52;
                }
                throw new ParseException("Unexpected token " + ((char)v5));
            }
        }
    }

    private static String zab(BufferedReader bufferedReader0, char[] arr_c, StringBuilder stringBuilder0, char[] arr_c1) throws ParseException, IOException {
    }

    private final void zab(BufferedReader bufferedReader0, char[] arr_c) throws ParseException, IOException {
    }

    static float zac(FastParser fastParser0, BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    private final String zac(BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    static double zad(FastParser fastParser0, BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    private final int zad(BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    private final long zae(BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    static String zae(FastParser fastParser0, BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    static BigInteger zaf(FastParser fastParser0, BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    private final BigInteger zaf(BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    private final float zag(BufferedReader bufferedReader0) throws ParseException, IOException {
        int v = this.zaa(bufferedReader0, this.zaqd);
        return v == 0 ? 0.0f : Float.parseFloat(new String(this.zaqd, 0, v));
    }

    static BigDecimal zag(FastParser fastParser0, BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    private final double zah(BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    private final BigDecimal zai(BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    private final char zaj(BufferedReader bufferedReader0) throws ParseException, IOException {
    }

    private final void zak(int v) throws ParseException {
    }
}

