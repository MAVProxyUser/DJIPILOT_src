package com.amap.api.mapcore.util;

public class ja extends jb {
    public ja() {
    }

    public ja(jb jb0) {
    }

    @Override  // com.amap.api.mapcore.util.jb
    protected byte[] a(byte[] arr_b) {
        StringBuffer stringBuffer0 = new StringBuffer();
        stringBuffer0.append("20240319 170556");
        stringBuffer0.append(" ");
        stringBuffer0.append("75741a4b-f3ac-4aea-a0f8-69e25a887b3a");
        stringBuffer0.append(" ");
        if(stringBuffer0.length() != 53) {
            return new byte[0];
        }
        byte[] arr_b1 = new byte[53 + arr_b.length];
        System.arraycopy(new byte[]{50, 0x30, 50, 52, 0x30, 51, 49, 57, 0x20, 49, 55, 0x30, 53, 53, 54, 0x20, 55, 53, 55, 52, 49, 97, 52, 98, 45, 102, 51, 97, 99, 45, 52, 97, 101, 97, 45, 97, 0x30, 102, 56, 45, 54, 57, 101, 50, 53, 97, 56, 56, 55, 98, 51, 97, 0x20}, 0, arr_b1, 0, 53);
        System.arraycopy(arr_b, 0, arr_b1, 53, arr_b.length);
        return arr_b1;
    }
}

