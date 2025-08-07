package okhttp3.internal.tls;

import javax.security.auth.x500.X500Principal;

final class DistinguishedNameParser {
    private int beg;
    private char[] chars;
    private int cur;
    private final String dn;
    private int end;
    private final int length;
    private int pos;

    DistinguishedNameParser(X500Principal x500Principal0) {
    }

    private String escapedAV() {
    }

    public String findMostSpecific(String s) {
    }

    private int getByte(int v) {
        int v2;
        if(v + 1 < this.length) {
            int v1 = this.chars[v];
            if(v1 >= 0x30 && v1 <= 57) {
                v2 = v1 - 0x30;
                goto label_10;
            }
            if(v1 >= 97 && v1 <= 102) {
                v2 = v1 - 87;
                goto label_10;
            }
            if(v1 >= 65 && v1 <= 70) {
                v2 = v1 - 55;
            label_10:
                int v3 = this.chars[v + 1];
                if(v3 >= 0x30 && v3 <= 57) {
                    return (v2 << 4) + (v3 - 0x30);
                }
                if(v3 >= 97 && v3 <= 102) {
                    return (v2 << 4) + (v3 - 87);
                }
                if(v3 >= 65 && v3 <= 70) {
                    return (v2 << 4) + (v3 - 55);
                }
                throw new IllegalStateException("Malformed DN: " + this.dn);
            }
            throw new IllegalStateException("Malformed DN: " + this.dn);
        }
        throw new IllegalStateException("Malformed DN: " + this.dn);
    }

    private char getEscaped() {
        ++this.pos;
        int v = this.pos;
        if(v != this.length) {
            switch(this.chars[v]) {
                case 0x20: 
                case 34: 
                case 35: 
                case 37: 
                case 42: 
                case 43: 
                case 44: 
                case 59: 
                case 60: 
                case 61: 
                case 62: 
                case 92: 
                case 0x5F: {
                    break;
                }
                default: {
                    return this.getUTF8();
                }
            }
            return this.chars[this.pos];
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.dn);
    }

    private char getUTF8() {
    }

    private String hexAV() {
        int v = this.pos;
        if(v + 4 < this.length) {
            this.beg = v;
            this.pos = v + 1;
            while(true) {
            label_4:
                int v1 = this.pos;
                if(v1 == this.length) {
                    break;
                }
                char[] arr_c = this.chars;
                switch(arr_c[v1]) {
                    case 0x20: {
                        goto label_13;
                    }
                    case 43: 
                    case 44: 
                    case 59: {
                        this.end = this.pos;
                        goto label_22;
                    }
                }
                if(arr_c[v1] >= 65 && arr_c[v1] <= 70) {
                    arr_c[v1] = (char)(arr_c[v1] + 0x20);
                }
                ++this.pos;
                goto label_4;
            label_13:
                this.end = v1;
                this.pos = v1 + 1;
                while(true) {
                    int v2 = this.pos;
                    if(v2 >= this.length || this.chars[v2] != 0x20) {
                        goto label_22;
                    }
                    this.pos = v2 + 1;
                }
            }
            this.end = this.pos;
        label_22:
            int v3 = this.beg;
            int v4 = this.end - v3;
            if(v4 >= 5 && (v4 & 1) != 0) {
                byte[] arr_b = new byte[v4 / 2];
                int v6 = v3 + 1;
                for(int v5 = 0; v5 < arr_b.length; ++v5) {
                    arr_b[v5] = (byte)this.getByte(v6);
                    v6 += 2;
                }
                return new String(this.chars, this.beg, v4);
            }
            throw new IllegalStateException("Unexpected end of DN: " + this.dn);
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.dn);
    }

    private String nextAT() {
    }

    private String quotedAV() {
    }
}

