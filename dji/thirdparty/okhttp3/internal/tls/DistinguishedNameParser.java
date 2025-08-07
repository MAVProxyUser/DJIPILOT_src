package dji.thirdparty.okhttp3.internal.tls;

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
        int v2;
        int v1;
        int v = this.getByte(this.pos);
        ++this.pos;
        if(v < 0x80) {
            return (char)v;
        }
        if(v >= 0xC0 && v <= 0xF7) {
            if(v <= 0xDF) {
                v1 = v & 0x1F;
                v2 = 1;
            }
            else if(v <= 0xEF) {
                v2 = 2;
                v1 = v & 15;
            }
            else {
                v2 = 3;
                v1 = v & 7;
            }
            int v3 = 0;
            while(v3 < v2) {
                ++this.pos;
                int v4 = this.pos;
                if(v4 != this.length && this.chars[v4] == 92) {
                    this.pos = v4 + 1;
                    int v5 = this.getByte(this.pos);
                    ++this.pos;
                    if((v5 & 0xC0) != 0x80) {
                        return '?';
                    }
                    v1 = (v1 << 6) + (v5 & 0x3F);
                    ++v3;
                    continue;
                }
                return '?';
            }
            return (char)v1;
        }
        return '?';
    }

    private String hexAV() {
    }

    private String nextAT() {
    }

    private String quotedAV() {
    }
}

