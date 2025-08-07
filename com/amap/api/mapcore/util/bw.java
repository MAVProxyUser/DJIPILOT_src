package com.amap.api.mapcore.util;

import java.io.File;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class bw {
    public static class a {
        public boolean a;

    }

    static class b {
        private String a;
        private String b;
        private bs c;
        private a d;
        private String e;

        public b(bt bt0, bs bs0) {
        }

        public String a() {
        }

        public void a(String s) {
            if(s.length() > 1) {
                this.e = s;
            }
        }

        public String b() {
        }

        public String c() {
            return this.e;
        }

        public bs d() {
        }

        public a e() {
            return this.d;
        }

        public void f() {
        }
    }

    public interface c {
        void a();

        void a(long arg1);
    }

    private b a;

    public bw(bt bt0, bs bs0) {
    }

    private static int a(File file0, ZipInputStream zipInputStream0, long v, long v1, c bw$c0, a bw$a0) throws Exception {
    }

    private static void a(b bw$b0) {

        final class com.amap.api.mapcore.util.bw.1 implements c {
            final bs a;

            com.amap.api.mapcore.util.bw.1(bs bs0) {
            }

            @Override  // com.amap.api.mapcore.util.bw$c
            public void a() {
            }

            @Override  // com.amap.api.mapcore.util.bw$c
            public void a(long v) {
                try {
                    if(this.a != null) {
                        this.a.a(v);
                    }
                }
                catch(Exception unused_ex) {
                }
            }
        }

    }

    private static void a(File file0) {
    }

    private static void a(File file0, File file1, c bw$c0, b bw$b0) throws Exception {
    }

    private static void a(File file0, ZipInputStream zipInputStream0, long v, c bw$c0, a bw$a0) throws Exception {
        int v1 = 0;
        while(true) {
            ZipEntry zipEntry0 = zipInputStream0.getNextEntry();
            if(zipEntry0 == null) {
                return;
            }
            if(bw$a0 != null && (bw$a0.a)) {
                zipInputStream0.closeEntry();
                return;
            }
            String s = file0.getPath() + "/" + zipEntry0.getName();
            if(!bw.a(zipEntry0.getName())) {
                if(bw$c0 != null) {
                    bw$c0.a();
                }
                return;
            }
            File file1 = new File(s);
            bw.a(file1);
            if(zipEntry0.isDirectory()) {
                file1.mkdirs();
            }
            else {
                v1 += bw.a(file1, zipInputStream0, ((long)v1), v, bw$c0, bw$a0);
            }
            zipInputStream0.closeEntry();
        }
    }

    private static boolean a(String s) {
    }

    public void a() {
    }

    public void b() {
    }
}

