package dji.midware.ar.min3d.parser;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.Log;
import dji.midware.ar.min3d.Shared;
import dji.midware.ar.min3d.core.Object3dContainer;
import dji.midware.ar.min3d.vos.Uv;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public class Max3DSParser extends AParser implements IParser {
    private final int jZE;
    private final int jZF;
    private final int jZG;
    private final int jZH;
    private final int jZI;
    private final int jZJ;
    private final int jZK;
    private final int jZL;
    private final int jZM;
    private final int jZN;
    private final int jZO;
    private final int jZP;
    private int jZQ;
    private int jZR;
    private boolean jZS;
    private String jZT;

    public Max3DSParser(Resources resources0, InputStream inputStream0, boolean z) {
    }

    public Max3DSParser(Resources resources0, String s, boolean z) {
    }

    private void Www(InputStream inputStream0) throws IOException {
        int v = this.Wwwwwwwwwww(inputStream0);
        for(int v1 = 0; v1 < v; ++v1) {
            Uv uv0 = new Uv();
            uv0.u = this.Wwwwwwwwww(inputStream0);
            uv0.v = this.Wwwwwwwwww(inputStream0) * -1.0f;
            this.jYS.jYW.add(uv0);
        }
    }

    private void Wwww(InputStream inputStream0) throws IOException {
        int v = this.Wwwwwwwwwww(inputStream0);
        for(int v1 = 0; v1 < v; ++v1) {
            int[] arr_v = {this.Wwwwwwwwwww(inputStream0), this.Wwwwwwwwwww(inputStream0), this.Wwwwwwwwwww(inputStream0)};
            this.Wwwwwwwwwww(inputStream0);
            ParseObjectFace parseObjectFace0 = new ParseObjectFace();
            parseObjectFace0.v = arr_v;
            parseObjectFace0.kag = arr_v;
            parseObjectFace0.kah = 3;
            parseObjectFace0.kai = true;
            ++this.jYS.kaf;
            this.jYS.kae.add(parseObjectFace0);
            this.jYS.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parseObjectFace0);
        }
    }

    private void Wwwww(InputStream inputStream0) throws IOException {
    }

    private void Wwwwww(InputStream inputStream0) throws IOException {
    }

    private void Wwwwwww(InputStream inputStream0) throws IOException {
    }

    private void Wwwwwwww(InputStream inputStream0) throws IOException {
    }

    @Override  // dji.midware.ar.min3d.parser.AParser, dji.midware.ar.min3d.parser.IParser
    public Object3dContainer dlQ() {
        Bitmap bitmap0;
        Log.d("Min3D", "Start object creation");
        Object3dContainer object3dContainer0 = new Object3dContainer(0, 0);
        int v1 = this.jYR.size();
        if(this.jYU.dlT()) {
            this.jYU.dlS();
            bitmap0 = this.jYU.getBitmap();
            Shared.djV().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bitmap0, this.jYU.getId(), this.jYY);
        }
        else {
            bitmap0 = null;
        }
        for(int v = 0; v < v1; ++v) {
            ParseObjectData parseObjectData0 = (ParseObjectData)this.jYR.get(v);
            Log.d("Min3D", "Creating object " + parseObjectData0.name);
            object3dContainer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parseObjectData0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jYZ, this.jYU));
        }
        if((this.jYU.dlT()) && bitmap0 != null) {
            bitmap0.recycle();
        }
        Log.d("Min3D", "Object creation finished");
        super.cleanup();
        return object3dContainer0;
    }

    @Override  // dji.midware.ar.min3d.parser.AParser, dji.midware.ar.min3d.parser.IParser
    public void parse() {
        InputStream inputStream0 = this.inputStream == null ? this.resources.openRawResource(this.resources.getIdentifier(this.jYO, null, null)) : this.inputStream;
        BufferedInputStream bufferedInputStream0 = new BufferedInputStream(inputStream0);
        Log.d("Min3D", "Start parsing object");
        this.jYS = new ParseObjectData();
        this.jYR.add(this.jYS);
        try {
            this.Wwwwwwww(bufferedInputStream0);
            if(this.jZQ != 0x4D4D) {
                Log.d("Min3D", "Not a valid .3DS file!");
                goto label_8;
            }
            goto label_17;
        }
        catch(IOException iOException0) {
            goto label_22;
        }
        catch(Throwable throwable0) {
            goto label_29;
        }
        try {
        label_8:
            bufferedInputStream0.close();
            if(inputStream0 == null) {
                return;
            }
            inputStream0.close();
            return;
        }
        catch(IOException iOException1) {
        }
        iOException1.printStackTrace();
        return;
        try {
        label_17:
            Log.d("Min3D", "Found a valid .3DS file");
            while(true) {
                if(this.jZS) {
                    goto label_39;
                }
                this.Wwwwwww(bufferedInputStream0);
            }
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable0) {
            goto label_29;
        }
        try {
        label_22:
            iOException0.printStackTrace();
        }
        catch(Throwable throwable0) {
            goto label_29;
        }
        try {
            bufferedInputStream0.close();
            if(inputStream0 != null) {
                inputStream0.close();
            }
        }
        catch(IOException iOException2) {
            goto label_44;
        }
        goto label_47;
        try {
        label_29:
            bufferedInputStream0.close();
            if(inputStream0 != null) {
                inputStream0.close();
            }
        }
        catch(IOException iOException3) {
            iOException3.printStackTrace();
        }
        throw throwable0;
        try {
        label_39:
            bufferedInputStream0.close();
            if(inputStream0 != null) {
                inputStream0.close();
            }
            goto label_47;
        }
        catch(IOException iOException2) {
        }
    label_44:
        iOException2.printStackTrace();
    label_47:
        Log.d("Min3D", "End parsing object");
    }
}

