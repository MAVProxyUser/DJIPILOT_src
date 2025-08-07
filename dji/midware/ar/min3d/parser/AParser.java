package dji.midware.ar.min3d.parser;

import android.content.res.Resources;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import dji.midware.ar.min3d.animation.AnimationObject3d;
import dji.midware.ar.min3d.core.Object3dContainer;
import dji.midware.ar.min3d.vos.Color4;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public abstract class AParser implements IParser {
    public class BitmapAsset {
        public Bitmap bitmap;
        public String jYO;
        public float jZa;
        public float jZb;
        public float jZc;
        public float jZd;
        public boolean jZe;
        final AParser jZf;
        public String key;

        public BitmapAsset(AParser aParser0, String s, String s1) {
        }
    }

    public class Material {
        final AParser jZf;
        public String jZg;
        public Color4 jZh;
        public String name;

        public Material(AParser aParser0, String s) {
        }
    }

    public class TextureAtlas {
        class BitmapHeightComparer implements Comparator {
            final TextureAtlas jZl;

            private BitmapHeightComparer(TextureAtlas aParser$TextureAtlas0) {
            }

            BitmapHeightComparer(TextureAtlas aParser$TextureAtlas0, dji.midware.ar.min3d.parser.AParser.1 aParser$10) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapAsset aParser$BitmapAsset0, BitmapAsset aParser$BitmapAsset1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((BitmapAsset)object0), ((BitmapAsset)object1));
            }
        }

        final AParser jZf;
        private ArrayList jZi;
        private Bitmap jZj;
        private String jZk;

        public TextureAtlas(AParser aParser0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapAsset aParser$BitmapAsset0) {
        }

        public void cleanup() {
        }

        public void dlS() {
            Collections.sort(this.jZi, new BitmapHeightComparer(this, null));
            if(this.jZi.size() == 0) {
                return;
            }
            BitmapAsset aParser$BitmapAsset0 = (BitmapAsset)this.jZi.get(0);
            int v1 = this.jZi.size();
            int v3 = 0;
            for(int v2 = 0; v2 < v1; ++v2) {
                if(((BitmapAsset)this.jZi.get(v2)).jZe) {
                    v3 += ((BitmapAsset)this.jZi.get(v2)).bitmap.getWidth();
                }
            }
            this.jZj = Bitmap.createBitmap(v3, aParser$BitmapAsset0.bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            int v4 = 0;
            for(int v = 0; v < v1; ++v) {
                BitmapAsset aParser$BitmapAsset1 = (BitmapAsset)this.jZi.get(v);
                BitmapAsset aParser$BitmapAsset2 = this.xC(aParser$BitmapAsset1.jYO);
                if(aParser$BitmapAsset1.jZe) {
                    Bitmap bitmap0 = aParser$BitmapAsset1.bitmap;
                    int v5 = bitmap0.getWidth();
                    int v6 = bitmap0.getHeight();
                    int[] arr_v = new int[v5 * v6];
                    bitmap0.getPixels(arr_v, 0, v5, 0, 0, v5, v6);
                    this.jZj.setPixels(arr_v, 0, v5, v4, 0, v5, v6);
                    aParser$BitmapAsset1.jZa = ((float)v4) / ((float)v3);
                    aParser$BitmapAsset1.jZb = 0.0f;
                    aParser$BitmapAsset1.jZc = ((float)v5) / ((float)v3);
                    aParser$BitmapAsset1.jZd = ((float)v6) / ((float)aParser$BitmapAsset0.bitmap.getHeight());
                    v4 += v5;
                    bitmap0.recycle();
                }
                else {
                    aParser$BitmapAsset1.jZa = aParser$BitmapAsset2.jZa;
                    aParser$BitmapAsset1.jZb = aParser$BitmapAsset2.jZb;
                    aParser$BitmapAsset1.jZc = aParser$BitmapAsset2.jZc;
                    aParser$BitmapAsset1.jZd = aParser$BitmapAsset2.jZd;
                }
            }
            this.setId("atlas0");
        }

        public boolean dlT() {
        }

        public Bitmap getBitmap() {
        }

        public String getId() {
        }

        public void setId(String s) {
        }

        public BitmapAsset xC(String s) {
        }

        public BitmapAsset xD(String s) {
        }
    }

    protected InputStream inputStream;
    protected String jYO;
    protected String jYP;
    protected String jYQ;
    protected ArrayList jYR;
    protected ParseObjectData jYS;
    protected boolean jYT;
    protected TextureAtlas jYU;
    protected ArrayList jYV;
    protected ArrayList jYW;
    protected ArrayList jYX;
    protected boolean jYY;
    protected HashMap jYZ;
    protected Resources resources;

    public AParser() {
        this.jYV = new ArrayList();
        this.jYW = new ArrayList();
        this.jYX = new ArrayList();
        this.jYR = new ArrayList();
        this.jYU = new TextureAtlas(this);
        this.jYT = true;
        this.jYZ = new HashMap();
    }

    public AParser(Resources resources0, InputStream inputStream0, boolean z) {
    }

    public AParser(Resources resources0, String s, Boolean boolean0) {
    }

    protected float Wwwwwwwwww(InputStream inputStream0) throws IOException {
    }

    protected int Wwwwwwwwwww(InputStream inputStream0) throws IOException {
    }

    protected int Wwwwwwwwwwww(InputStream inputStream0) throws IOException {
    }

    protected String Wwwwwwwwwwwww(InputStream inputStream0) throws IOException {
    }

    protected void cleanup() {
    }

    @Override  // dji.midware.ar.min3d.parser.IParser
    public Object3dContainer dlQ() {
    }

    @Override  // dji.midware.ar.min3d.parser.IParser
    public AnimationObject3d dlR() {
    }

    @Override  // dji.midware.ar.min3d.parser.IParser
    public void parse() {
    }

    class dji.midware.ar.min3d.parser.AParser.1 {
    }

}

