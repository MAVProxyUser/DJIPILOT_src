package dji.midware.ar.min3d.core;

import android.graphics.Bitmap;
import dji.midware.ar.ArUtil;
import dji.midware.ar.min3d.Shared;
import java.util.HashMap;

public class TextureManager {
    private HashMap jYi;
    private HashMap jYj;
    private static int jYk;
    private static int jYl;

    static {
    }

    private String Kkkkkkkkkkkkk(String[] arr_s) {
        String s = "";
        for(int v = 0; v < arr_s.length; ++v) {
            s = s + arr_s[v].toString() + " | ";
        }
        return s;
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, boolean z) {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, String s) {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, String s, boolean z) {
        Renderer renderer0 = Shared.djU();
        if(renderer0 == null) {
            return null;
        }
        if(this.jYi.containsKey(s)) {
            ArUtil.xs(("Texture id \"" + s + "\" already exists."));
            return null;
        }
        int v = renderer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bitmap0, z);
        this.jYi.put(s, Integer.valueOf(v));
        this.jYj.put(s, Boolean.valueOf(z));
        ++TextureManager.jYk;
        return s;
    }

    public boolean contains(String s) {
    }

    public String[] dlH() {
    }

    private void dlI() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public String dlJ() {
    }

    public void reset() {
    }

    int xA(String s) {
    }

    boolean xB(String s) {
        return ((Boolean)this.jYj.get(s)).booleanValue();
    }

    public void xz(String s) {
        Renderer renderer0 = Shared.djU();
        if(renderer0 == null) {
            return;
        }
        renderer0.Im(((Integer)this.jYi.get(s)).intValue());
        this.jYi.remove(s);
        this.jYj.remove(s);
    }
}

