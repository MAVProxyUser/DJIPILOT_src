package dji.internal.rtk.GNSS;

import java.text.ParseException;
import java.util.Arrays;

public final class Datetime {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Field extends Enum {
        public static final enum Field DAY_OF_MONTH;
        public static final enum Field HOUR_OF_DAY;
        public static final enum Field MILLISECOND;
        public static final enum Field MINUTE;
        public static final enum Field MONTH;
        public static final enum Field SECOND;
        public static final enum Field YEAR;
        private static final Field[] jHU;

        static {
        }

        private Field(String s, int v) {
        }

        public static Field valueOf(String s) {
        }

        public static Field[] values() {
        }
    }

    public static final Field DAY_OF_MONTH;
    public static final Field HOUR_OF_DAY;
    public static final Field MILLISECOND;
    public static final Field MINUTE;
    public static final Field MONTH;
    public static final Field SECOND;
    public static final Field YEAR;
    private final int[] fields;
    public static final int jHA;
    private boolean jHB;
    private boolean jHC;
    public static final String[] jHD;
    public static final String[] jHE;
    public static final String[] jHF;
    public static final String[] jHG;
    public static final int[] jHH;
    public static final int[] jHI;
    public static final int jHJ;
    public static final int jHK;
    public static final int jHL;
    public static final int jHM;
    public static final int jHN;
    public static final int jHO;
    public static final int jHP;
    public static final int jHQ;
    public static final int jHR;
    public static final int jHS;
    public static final int jHT;
    public static final String jHw;
    public static final String jHx;
    public static final String jHy;
    public static final String jHz;
    private long time;

    static {
    }

    public Datetime() {
    }

    public Datetime(int v, int v1, int v2) {
    }

    public Datetime(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    public Datetime(int v, int v1, int v2, int v3, int v4, int v5, int v6) {
        this.jHB = false;
        this.jHC = false;
        this.fields = new int[Datetime.jHA];
        this.fields[Datetime.YEAR.ordinal()] = v;
        this.fields[Datetime.MONTH.ordinal()] = v1;
        this.fields[Datetime.DAY_OF_MONTH.ordinal()] = v2;
        this.fields[Datetime.HOUR_OF_DAY.ordinal()] = v3;
        this.fields[Datetime.MINUTE.ordinal()] = v4;
        this.fields[Datetime.SECOND.ordinal()] = v5;
        this.fields[Datetime.MILLISECOND.ordinal()] = v6;
        this.jHC = true;
    }

    public Datetime(long v) {
    }

    public static int Hq(int v) {
    }

    public String Illllllllllllllllllllllllll(String s, int v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwww(s, v, 0);
    }

    protected String Illlllllllllllllllllllllllll(String s, int v) {
    }

    public int TT() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Datetime.MONTH);
    }

    public int TW() {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Datetime datetime0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, boolean z) {
    }

    public Datetime Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field datetime$Field0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Datetime datetime0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, boolean z, char c, String s, String s1, String s2, String s3) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field datetime$Field0) {
    }

    public Datetime Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field datetime$Field0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Datetime datetime0) {
    }

    public static Datetime c(String s, String s1) throws ParseException {
        int v18;
        int v17;
        int v16;
        char[] arr_c2;
        int v42;
        int v41;
        int v31;
        int v46;
        int v45;
        String[] arr_s;
        int v27;
        int v26;
        String[] arr_s1;
        int v30;
        int v29;
        int v28;
        int v25;
        int v24;
        int v23;
        int v22;
        int v21;
        int v47;
        char[] arr_c = s.toCharArray();
        char[] arr_c1 = s1.toCharArray();
        int v = 0;
        int v1 = 0;
        int v2 = 0;
        int v3 = -1;
        int v4 = -1;
        int v5 = -1;
        int v6 = -1;
        int v7 = -1;
        int v8 = 0;
        int v9 = 0;
        int v10 = 0;
        int v11 = 0;
        int v12 = 0;
        int v13 = 1;
        while(v < arr_c.length && v1 < arr_c1.length) {
            int v14 = v + 1;
            int v15 = arr_c[v];
            switch(v15) {
                case 92: {
                    if(v14 != arr_c.length) {
                        if(v1 != arr_c1.length) {
                            v47 = v1 + 1;
                            if(arr_c1[v1] != arr_c[v14]) {
                                throw new ParseException(s1 + " : " + (v47 - 1), v47 - 1);
                            }
                            arr_c2 = arr_c;
                            v = v14 + 1;
                            v16 = v6;
                            v1 = v47;
                            break;
                        }
                        v47 = v1;
                        throw new ParseException(s1 + " : " + (v47 - 1), v47 - 1);
                    }
                    throw new ParseException(s + " : " + (v14 - 1), v14 - 1);
                }
                case 67: 
                case 68: 
                case 72: 
                case 77: 
                case 80: 
                case 85: 
                case 89: 
                case 99: 
                case 104: 
                case 109: 
                case 0x70: 
                case 0x73: 
                case 0x75: {
                    int v19 = v9;
                    int v20 = 1;
                    while(v14 < arr_c.length && arr_c[v14] == v15) {
                        ++v20;
                        ++v14;
                    }
                    switch(v15) {
                        case 67: {
                            arr_c2 = arr_c;
                            if(v20 == 1) {
                                arr_s = null;
                                v21 = 3;
                                v22 = 1;
                                break;
                            }
                            arr_s = null;
                            goto label_161;
                        }
                        case 68: {
                            arr_c2 = arr_c;
                            switch(v20) {
                                case 1: {
                                    v23 = 68;
                                    v24 = 1;
                                    v25 = 2;
                                    break;
                                }
                                case 2: {
                                    v23 = 68;
                                    v24 = 2;
                                    v25 = 2;
                                    break;
                                }
                                case 3: {
                                    v24 = 1;
                                    v23 = 100;
                                    v25 = 3;
                                    break;
                                }
                                case 4: {
                                    v24 = 3;
                                    v23 = 100;
                                    v25 = 3;
                                    break;
                                }
                                default: {
                                    v23 = 68;
                                    v24 = 0;
                                    v25 = 0;
                                }
                            }
                            v22 = v24;
                            v15 = v23;
                            v21 = v25;
                            arr_s = null;
                            break;
                        }
                        case 77: {
                            arr_c2 = arr_c;
                            switch(v20) {
                                case 1: {
                                    v28 = 1;
                                    arr_s = null;
                                    v21 = 2;
                                    break;
                                }
                                case 2: {
                                    v28 = 2;
                                    arr_s = null;
                                    v21 = 2;
                                    break;
                                }
                                case 3: {
                                    arr_s = Datetime.jHD;
                                    v28 = 0;
                                    v21 = 0;
                                    break;
                                }
                                case 4: {
                                    arr_s = Datetime.jHE;
                                    v28 = 0;
                                    v21 = 0;
                                    break;
                                }
                                default: {
                                    v28 = 0;
                                    arr_s = null;
                                    v21 = 0;
                                    break;
                                }
                            }
                            v22 = v28;
                            break;
                        }
                        case 80: {
                            arr_c2 = arr_c;
                            switch(v20) {
                                case 1: {
                                    arr_s = new String[]{"AM", "PM"};
                                    goto label_161;
                                }
                                case 2: {
                                    arr_s = new String[]{"A.M.", "P.M."};
                                    goto label_161;
                                }
                                default: {
                                    arr_s = null;
                                    goto label_161;
                                }
                            }
                        }
                        case 89: {
                            arr_c2 = arr_c;
                            switch(v20) {
                                case 2: {
                                    v15 = 0x79;
                                    v29 = 2;
                                    v22 = 2;
                                    break;
                                }
                                case 3: {
                                    v29 = 4;
                                    v22 = 1;
                                    break;
                                }
                                default: {
                                    if(v20 == 4) {
                                        v29 = 4;
                                        v22 = 4;
                                    }
                                    else {
                                        v29 = 0;
                                        v22 = 0;
                                    }
                                }
                            }
                            v21 = v29;
                            arr_s = null;
                            break;
                        }
                        case 99: {
                            arr_c2 = arr_c;
                            if(v20 == 1) {
                            label_144:
                                v22 = v20;
                                v30 = v22;
                            }
                            else {
                                switch(v20) {
                                    case 2: 
                                    case 3: {
                                        goto label_144;
                                    }
                                }
                                v22 = 0;
                                v30 = 0;
                            }
                            v21 = v30;
                            arr_s = null;
                            break;
                        }
                        case 0x70: {
                            arr_c2 = arr_c;
                            switch(v20) {
                                case 1: {
                                    arr_s1 = new String[]{"am", "pm"};
                                    arr_s = arr_s1;
                                    break;
                                }
                                case 2: {
                                    arr_s1 = new String[]{"a.m.", "p.m."};
                                    arr_s = arr_s1;
                                    break;
                                }
                                default: {
                                    arr_s = null;
                                }
                            }
                        label_161:
                            v21 = 0;
                            v22 = 0;
                            break;
                        }
                        case 72: 
                        case 85: 
                        case 104: 
                        case 109: 
                        case 0x73: 
                        case 0x75: {
                            arr_c2 = arr_c;
                            switch(v20) {
                                case 1: {
                                    v26 = 1;
                                    v27 = 2;
                                    break;
                                }
                                case 2: {
                                    v26 = 2;
                                    v27 = 2;
                                    break;
                                }
                                default: {
                                    v26 = 0;
                                    v27 = 0;
                                }
                            }
                            v21 = v27;
                            arr_s = null;
                            v22 = v26;
                            break;
                        }
                        default: {
                            arr_c2 = arr_c;
                            arr_s = null;
                            goto label_161;
                        }
                    }
                    if(arr_s == null) {
                        v31 = v14;
                        v16 = v6;
                        v17 = v7;
                        v18 = v8;
                        if(v22 > 0) {
                            StringBuilder stringBuilder0 = new StringBuilder();
                            int v43 = 0;
                            while(v22 > 0) {
                                if(v1 != arr_c1.length) {
                                    int v44 = arr_c1[v1];
                                    if(v44 >= 0x30 && v44 <= 57) {
                                        if(v44 != 0x30 || stringBuilder0.length() != 0) {
                                            stringBuilder0.append(((char)v44));
                                        }
                                        --v22;
                                        --v21;
                                        ++v1;
                                        v43 = v44;
                                        continue;
                                    }
                                    throw new ParseException(s1 + " : " + v1, v1);
                                }
                                throw new ParseException(s1 + " : " + (v1 - 1), v1 - 1);
                            }
                            if(v1 < arr_c1.length) {
                                v43 = arr_c1[v1];
                            }
                            while(v21 > 0 && v1 < arr_c1.length && v43 >= 0x30 && v43 <= 57) {
                                if(v1 != arr_c1.length) {
                                    ++v1;
                                    if(v43 != 0x30 || stringBuilder0.length() != 0) {
                                        stringBuilder0.append(((char)v43));
                                    }
                                    if(v1 < arr_c1.length) {
                                        v43 = arr_c1[v1];
                                    }
                                    --v21;
                                    continue;
                                }
                                throw new ParseException(s1 + " : " + (v1 - 1), v1 - 1);
                            }
                            if(stringBuilder0.length() == 0) {
                                stringBuilder0.append('0');
                            }
                            v42 = Integer.parseInt(stringBuilder0.toString());
                            switch(v15) {
                                case 67: {
                                label_278:
                                    v11 = v42;
                                    v12 = v12;
                                    break;
                                }
                                case 68: {
                                    v5 = v42;
                                    break;
                                }
                                case 72: {
                                    v16 = v42;
                                    break;
                                }
                                case 77: {
                                    v3 = v42;
                                    break;
                                }
                                case 85: {
                                    v45 = v12;
                                    v42 *= 60;
                                    v12 = v45 + v42;
                                    break;
                                }
                                case 89: {
                                    v2 = v42;
                                    break;
                                }
                                case 99: {
                                    switch(v20) {
                                        case 1: {
                                            goto label_274;
                                        }
                                        case 2: {
                                            goto label_276;
                                        }
                                        case 3: {
                                            goto label_278;
                                        }
                                    }
                                    break;
                                label_274:
                                    v11 = v42 * 100;
                                    break;
                                label_276:
                                    v11 = v42 * 10;
                                    break;
                                }
                                case 100: {
                                    v4 = v42;
                                    break;
                                }
                                case 104: {
                                    v17 = v42;
                                    break;
                                }
                                case 109: {
                                    v19 = v42;
                                    break;
                                }
                                case 0x73: {
                                    v10 = v42;
                                    break;
                                }
                                case 0x75: {
                                    v45 = v12;
                                    v12 = v45 + v42;
                                    break;
                                }
                                case 0x79: {
                                    v2 = v42 >= 70 ? v42 + 1900 : v42 + 2000;
                                }
                            }
                        }
                        else {
                            while(v20 > 0) {
                                if(v1 != arr_c1.length) {
                                    v46 = v1 + 1;
                                    if(arr_c1[v1] != v15) {
                                        throw new ParseException(s1 + " : " + (v46 - 1), v46 - 1);
                                    }
                                    --v20;
                                    v1 = v46;
                                    continue;
                                }
                                v46 = v1;
                                throw new ParseException(s1 + " : " + (v46 - 1), v46 - 1);
                            }
                            v12 = v12;
                        }
                    }
                    else {
                        boolean[] arr_z = new boolean[arr_s.length];
                        Arrays.fill(arr_z, true);
                        v31 = v14;
                        int v32 = arr_s.length - 1;
                        int v33 = 0;
                        int v34 = 0;
                        int v35 = -1;
                        while(v1 < arr_c1.length) {
                            int v36 = arr_c1[v1];
                            v17 = v7;
                            v18 = v8;
                            int v37 = v32;
                            int v38 = v34;
                            int v39 = v38;
                            int v40 = 0;
                            while(v38 <= v37) {
                                if(arr_z[v38]) {
                                    v41 = v6;
                                    if(arr_s[v38].length() - 1 == v33) {
                                        arr_z[v38] = false;
                                        v35 = v38;
                                    }
                                    else if(arr_s[v38].charAt(v33) == v36) {
                                        ++v40;
                                    }
                                    else {
                                        arr_z[v38] = false;
                                    }
                                }
                                else {
                                    v41 = v6;
                                    if(v38 == v39) {
                                        ++v39;
                                    }
                                    if(v38 == v37) {
                                        --v37;
                                    }
                                }
                                ++v38;
                                v6 = v41;
                            }
                            v16 = v6;
                            ++v33;
                            if(v40 == 0) {
                                v42 = v35;
                                ++v1;
                                goto label_216;
                            }
                            v34 = v39;
                            v32 = v37;
                            ++v1;
                            v8 = v18;
                            v7 = v17;
                            v6 = v16;
                        }
                        v16 = v6;
                        v17 = v7;
                        v18 = v8;
                        v42 = v35;
                    label_216:
                        if(v42 == -1) {
                            throw new ParseException(s1 + " : " + (v1 - 1), v1 - 1);
                        }
                        switch(v15) {
                            case 77: {
                                v3 = v42;
                                break;
                            }
                            case 80: 
                            case 0x70: {
                                v18 = v42 == 1 ? 1 : 0;
                            }
                        }
                    }
                    v9 = v19;
                    v = v31;
                    v8 = v18;
                    v7 = v17;
                    break;
                }
                case 0x7A: {
                    switch(arr_c1[v1]) {
                        case 0x20: 
                        case 43: {
                            arr_c2 = arr_c;
                            ++v1;
                            v16 = v6;
                            v13 = 1;
                            break;
                        }
                        case 45: {
                            arr_c2 = arr_c;
                            ++v1;
                            v16 = v6;
                            v13 = -1;
                            break;
                        }
                        default: {
                            throw new ParseException(s1 + " : " + v1, v1);
                        }
                    }
                    v = v14;
                    break;
                }
                default: {
                    arr_c2 = arr_c;
                    v16 = v6;
                    v17 = v7;
                    v18 = v8;
                    if(arr_c1[v1] == v15) {
                        ++v1;
                        v = v14;
                        v12 = v12;
                        v9 = v9;
                        v8 = v18;
                        v7 = v17;
                        break;
                    }
                    throw new ParseException(s1 + " : " + v1, v1);
                }
            }
            arr_c = arr_c2;
            v6 = v16;
        }
        Datetime datetime0 = new Datetime(v2, 1, 1);
        if(v4 == -1) {
            if(v3 != -1) {
                datetime0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field.MONTH, v3);
            }
            if(v5 != -1) {
                datetime0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field.DAY_OF_MONTH, v5);
            }
        }
        else {
            datetime0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field.DAY_OF_MONTH, v4 - 1);
        }
        if(v6 != -1) {
            datetime0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field.HOUR_OF_DAY, v6);
        }
        int v48 = v7;
        switch(v48) {
            case -1: {
            label_364:
                datetime0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field.MINUTE, v9);
                datetime0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field.SECOND, v10);
                datetime0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field.MILLISECOND, v11);
                datetime0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field.MINUTE, -v12 * v13);
                return datetime0;
            }
            case 12: {
                v48 = 0;
            label_361:
                if(v8 != 0) {
                    v48 += 12;
                }
                datetime0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field.HOUR_OF_DAY, v48);
                goto label_364;
            }
            default: {
                goto label_361;
            }
        }
    }

    public static int cl(int v, int v1) {
    }

    public static Datetime deZ() {
    }

    private int dfa() {
    }

    public void dfb() {
    }

    public void dfc() {
    }

    public Datetime dfd() {
        return new Datetime(this.getTime());
    }

    public Datetime dfe() {
    }

    public Datetime dff() {
    }

    private void dfg() {
    }

    private void dfh() {
    }

    public int dfi() {
    }

    public int dfj() {
    }

    public int dfk() {
    }

    public int dfl() {
    }

    public int dfm() {
    }

    public int dfn() {
    }

    public boolean dfo() {
        return this.dfl() >= 0 && this.dfl() <= 11;
    }

    public boolean dfp() {
    }

    public int dfq() {
    }

    public int dfr() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Datetime.SECOND);
    }

    public int dfs() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String format(String s) {
    }

    public long getTime() {
    }

    @Override
    public int hashCode() {
    }

    public static boolean isLeapYear(int v) {
    }

    public static String q(long v) {
    }

    public static String r(long v) {
    }

    public Datetime s(long v) {
    }

    public static Datetime sometimesNaive(String s, String s1) {
    }

    public Datetime t(long v) {
    }

    @Override
    public String toString() {
    }
}

