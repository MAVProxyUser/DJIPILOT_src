package dji.midware.ar.min3d.parser;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.Log;
import dji.midware.ar.min3d.Shared;
import dji.midware.ar.min3d.animation.AnimationObject3d;
import dji.midware.ar.min3d.animation.KeyFrame;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public class MD2Parser extends AParser implements IParser {
    class MD2Header {
        public int frameSize;
        public int id;
        public int jWy;
        public int jZA;
        public int jZB;
        public int jZC;
        final MD2Parser jZD;
        public int jZq;
        public int jZr;
        public int jZs;
        public int jZt;
        public int jZu;
        public int jZv;
        public int jZw;
        public int jZx;
        public int jZy;
        public int jZz;
        public int version;

        private MD2Header() {
        }

        MD2Header(MD2Parser mD2Parser0, dji.midware.ar.min3d.parser.MD2Parser.1 mD2Parser$10) {
        }

        public void Wwwwwwwww(InputStream inputStream0) throws Exception {
            this.id = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
            this.version = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
            if(this.id == 0x32504449 && this.version == 8) {
                this.jZq = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jZr = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.frameSize = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jZs = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jZt = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jZu = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jZv = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jZw = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jWy = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jZx = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jZy = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jZz = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jZA = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jZB = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                this.jZC = MD2Parser.this.Wwwwwwwwwwww(inputStream0);
                return;
            }
            throw new Exception("This is not a valid MD2 file.");
        }
    }

    private KeyFrame[] jWz;
    private MD2Header jZo;
    private String jZp;

    public MD2Parser(Resources resources0, InputStream inputStream0, boolean z) {
    }

    public MD2Parser(Resources resources0, String s, boolean z) {
        super(resources0, s, Boolean.valueOf(z));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedInputStream bufferedInputStream0, byte[] arr_b) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedInputStream bufferedInputStream0, byte[] arr_b) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedInputStream bufferedInputStream0, byte[] arr_b) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedInputStream bufferedInputStream0, byte[] arr_b) throws IOException {
    }

    @Override  // dji.midware.ar.min3d.parser.AParser, dji.midware.ar.min3d.parser.IParser
    public AnimationObject3d dlR() {
        Bitmap bitmap0;
        Log.d("Min3D", "Start object creation");
        if(this.jYU.dlT()) {
            this.jYU.dlS();
            bitmap0 = this.jYU.getBitmap();
            Shared.djV().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bitmap0, this.jYU.getId(), this.jYY);
        }
        else {
            bitmap0 = null;
        }
        Log.d("Min3D", "Creating object " + this.jYS.name);
        AnimationObject3d animationObject3d0 = this.jYS.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jYU, this.jYZ, this.jWz);
        if((this.jYU.dlT()) && bitmap0 != null) {
            bitmap0.recycle();
        }
        Log.d("Min3D", "Object creation finished");
        super.cleanup();
        return animationObject3d0;
    }

    @Override  // dji.midware.ar.min3d.parser.AParser, dji.midware.ar.min3d.parser.IParser
    public void parse() {
    }

    class dji.midware.ar.min3d.parser.MD2Parser.1 {
    }

}

