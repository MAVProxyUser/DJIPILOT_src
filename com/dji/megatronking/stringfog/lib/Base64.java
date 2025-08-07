package com.dji.megatronking.stringfog.lib;

public final class Base64 {
    static abstract class Coder {
        byte[] gDf;
        int gDg;

        protected abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arg1, int arg2, int arg3, boolean arg4);

        protected abstract int xi(int arg1);
    }

    static class Decoder extends Coder {
        private static final int[] gDh;
        private static final int[] gDi;
        private static final int gDj;
        private static final int gDk;
        private final int[] gDl;
        private int state;
        private int value;

        static {
            Decoder.gDh = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 0x3F, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 0x1F, 0x20, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 0x2F, 0x30, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
            Decoder.gDi = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 0x3F, -1, 26, 27, 28, 29, 30, 0x1F, 0x20, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 0x2F, 0x30, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        }

        private Decoder(int v, byte[] arr_b) {
        }

        Decoder(int v, byte[] arr_b, com.dji.megatronking.stringfog.lib.Base64.1 base64$10) {
        }

        @Override  // com.dji.megatronking.stringfog.lib.Base64$Coder
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, boolean z) {
        }

        @Override  // com.dji.megatronking.stringfog.lib.Base64$Coder
        public int xi(int v) {
        }
    }

    static class Encoder extends Coder {
        private int count;
        static final int gDm;
        private static final byte[] gDn;
        private static final byte[] gDo;
        private final byte[] gDp;
        int gDq;
        final boolean gDr;
        final boolean gDs;
        final boolean gDt;
        private final byte[] gDu;

        static {
        }

        private Encoder(int v, byte[] arr_b) {
        }

        Encoder(int v, byte[] arr_b, com.dji.megatronking.stringfog.lib.Base64.1 base64$10) {
            this(v, arr_b);
        }

        @Override  // com.dji.megatronking.stringfog.lib.Base64$Coder
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, boolean z) {
            int v22;
            int v21;
            int v19;
            int v17;
            int v16;
            int v12;
            int v10;
            int v8;
            int v7;
            int v6;
            int v5;
            byte[] arr_b1 = this.gDu;
            byte[] arr_b2 = this.gDf;
            int v2 = this.count;
            int v3 = v1 + v;
            int v4 = 0;
            switch(this.gDq) {
                case 1: {
                    if(v + 2 > v3) {
                        v5 = v;
                        v6 = -1;
                        break;
                    }
                    v5 = v + 2;
                    v6 = (this.gDp[0] & 0xFF) << 16 | (arr_b[v] & 0xFF) << 8 | arr_b[v + 1] & 0xFF;
                    this.gDq = 0;
                    break;
                }
                case 2: {
                    if(v + 1 <= v3) {
                        this.gDq = 0;
                        v5 = v + 1;
                        v6 = (this.gDp[1] & 0xFF) << 8 | (this.gDp[0] & 0xFF) << 16 | arr_b[v] & 0xFF;
                        break;
                    }
                    v5 = v;
                    v6 = -1;
                    break;
                }
                default: {
                    v5 = v;
                    v6 = -1;
                    break;
                }
            }
            if(v6 == -1) {
                v8 = 0;
            }
            else {
                arr_b2[0] = arr_b1[v6 >> 18 & 0x3F];
                arr_b2[1] = arr_b1[v6 >> 12 & 0x3F];
                arr_b2[2] = arr_b1[v6 >> 6 & 0x3F];
                arr_b2[3] = arr_b1[v6 & 0x3F];
                --v2;
                if(v2 == 0) {
                    if(this.gDt) {
                        v7 = 5;
                        arr_b2[4] = 13;
                    }
                    else {
                        v7 = 4;
                    }
                    v8 = v7 + 1;
                    arr_b2[v7] = 10;
                    goto label_55;
                }
                v8 = 4;
            }
            while(v5 + 3 <= v3) {
                int v9 = (arr_b[v5 + 1] & 0xFF) << 8 | (arr_b[v5] & 0xFF) << 16 | arr_b[v5 + 2] & 0xFF;
                arr_b2[v8] = arr_b1[v9 >> 18 & 0x3F];
                arr_b2[v8 + 1] = arr_b1[v9 >> 12 & 0x3F];
                arr_b2[v8 + 2] = arr_b1[v9 >> 6 & 0x3F];
                arr_b2[v8 + 3] = arr_b1[v9 & 0x3F];
                v8 += 4;
                --v2;
                if(v2 == 0) {
                    if(this.gDt) {
                        v10 = v8 + 1;
                        arr_b2[v8] = 13;
                    }
                    else {
                        v10 = v8;
                    }
                    v8 = v10 + 1;
                    arr_b2[v10] = 10;
                    v5 += 3;
                label_55:
                    v2 = 19;
                    continue;
                }
                v5 += 3;
            }
            if(z) {
                int v11 = this.gDq;
                if(v5 - v11 == v3 - 1) {
                    if(v11 > 0) {
                        v12 = this.gDp[0];
                        v4 = 1;
                    }
                    else {
                        v12 = arr_b[v5];
                    }
                    int v13 = (v12 & 0xFF) << 4;
                    this.gDq -= v4;
                    int v14 = v8 + 1;
                    arr_b2[v8] = arr_b1[v13 >> 6 & 0x3F];
                    v8 = v14 + 1;
                    arr_b2[v14] = arr_b1[v13 & 0x3F];
                    if(this.gDr) {
                        int v15 = v8 + 1;
                        arr_b2[v8] = 61;
                        v8 = v15 + 1;
                        arr_b2[v15] = 61;
                    }
                    if(this.gDs) {
                        if(this.gDt) {
                            v16 = v8 + 1;
                            arr_b2[v8] = 13;
                        }
                        else {
                            v16 = v8;
                        }
                        arr_b2[v16] = 10;
                        v8 = v16 + 1;
                    }
                }
                else if(v5 - v11 == v3 - 2) {
                    if(v11 > 1) {
                        v17 = this.gDp[0];
                        v4 = 1;
                    }
                    else {
                        int v18 = arr_b[v5];
                        ++v5;
                        v17 = v18;
                    }
                    if(this.gDq > 0) {
                        v19 = this.gDp[v4];
                        ++v4;
                    }
                    else {
                        v19 = arr_b[v5];
                    }
                    int v20 = (v17 & 0xFF) << 10 | (v19 & 0xFF) << 2;
                    this.gDq -= v4;
                    arr_b2[v8] = arr_b1[v20 >> 12 & 0x3F];
                    arr_b2[v8 + 1] = arr_b1[v20 >> 6 & 0x3F];
                    arr_b2[v8 + 2] = arr_b1[v20 & 0x3F];
                    if(this.gDr) {
                        v21 = v8 + 4;
                        arr_b2[v8 + 3] = 61;
                    }
                    else {
                        v21 = v8 + 3;
                    }
                    if(this.gDs) {
                        if(this.gDt) {
                            arr_b2[v21] = 13;
                            ++v21;
                        }
                        arr_b2[v21] = 10;
                        v8 = v21 + 1;
                    }
                    else {
                        v8 = v21;
                    }
                }
                else if((this.gDs) && v8 > 0 && v2 != 19) {
                    if(this.gDt) {
                        v22 = v8 + 1;
                        arr_b2[v8] = 13;
                    }
                    else {
                        v22 = v8;
                    }
                    v8 = v22 + 1;
                    arr_b2[v22] = 10;
                }
            }
            else if(v5 == v3 - 1) {
                int v23 = this.gDq;
                this.gDq = v23 + 1;
                this.gDp[v23] = arr_b[v5];
            }
            else if(v5 == v3 - 2) {
                int v24 = this.gDq;
                this.gDq = v24 + 1;
                this.gDp[v24] = arr_b[v5];
                int v25 = this.gDq;
                this.gDq = v25 + 1;
                this.gDp[v25] = arr_b[v5 + 1];
            }
            this.gDg = v8;
            this.count = v2;
            return true;
        }

        @Override  // com.dji.megatronking.stringfog.lib.Base64$Coder
        public int xi(int v) {
        }
    }

    private static final int CRLF;
    public static final int DEFAULT;
    public static final int NO_PADDING;
    public static final int NO_WRAP;
    private static final int URL_SAFE;

    public static byte[] Kkkkkkk(String s, int v) {
    }

    public static byte[] decode(String s, int v) {
    }

    public static byte[] decode(byte[] arr_b, int v) {
    }

    private static byte[] decode(byte[] arr_b, int v, int v1, int v2) {
    }

    public static byte[] encode(byte[] arr_b, int v) {
    }

    private static byte[] encode(byte[] arr_b, int v, int v1, int v2) {
    }

    class com.dji.megatronking.stringfog.lib.Base64.1 {
    }

}

