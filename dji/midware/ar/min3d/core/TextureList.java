package dji.midware.ar.min3d.core;

import dji.midware.ar.ArUtil;
import dji.midware.ar.min3d.Shared;
import dji.midware.ar.min3d.vos.TextureVo;
import java.util.ArrayList;

public class TextureList {
    private ArrayList jYh;

    public TextureVo In(int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextureVo textureVo0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextureVo textureVo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, TextureVo textureVo0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextureVo textureVo0) {
    }

    public void clear() {
    }

    public TextureVo[] dlF() {
    }

    public String[] dlG() {
    }

    public void removeAll() {
    }

    public int size() {
    }

    public TextureVo xw(String s) {
        if(!Shared.djV().contains(s)) {
            ArUtil.xs(("Could not create TextureVo using textureId \"" + s + "\". TextureManager does not contain that id."));
            return null;
        }
        TextureVo textureVo0 = new TextureVo(s);
        this.jYh.add(textureVo0);
        return textureVo0;
    }

    public boolean xx(String s) {
    }

    public TextureVo xy(String s) {
    }
}

