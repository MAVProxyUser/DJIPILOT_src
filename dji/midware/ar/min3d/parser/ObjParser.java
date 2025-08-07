package dji.midware.ar.min3d.parser;

import android.content.res.Resources;
import dji.midware.ar.min3d.core.Object3dContainer;
import java.io.InputStream;

public class ObjParser extends AParser implements IParser {
    class ObjFace extends ParseObjectFace {
        final ObjParser kad;

        public ObjFace(ObjParser objParser0, String s, String s1, int v) {
        }
    }

    private final String NORMAL;
    private final String jZU;
    private final String jZV;
    private final String jZW;
    private final String jZX;
    private final String jZY;
    private final String jZZ;
    private final String kaa;
    private final String kab;
    private final String kac;

    public ObjParser(Resources resources0, InputStream inputStream0, boolean z) {
        super(resources0, inputStream0, z);
        this.jZU = "v";
        this.jZV = "f";
        this.jZW = "vt";
        this.NORMAL = "vn";
        this.jZX = "o";
        this.jZY = "mtllib";
        this.jZZ = "usemtl";
        this.kaa = "newmtl";
        this.kab = "Kd";
        this.kac = "map_Kd";
    }

    public ObjParser(Resources resources0, String s, boolean z) {
    }

    @Override  // dji.midware.ar.min3d.parser.AParser
    protected void cleanup() {
    }

    @Override  // dji.midware.ar.min3d.parser.AParser, dji.midware.ar.min3d.parser.IParser
    public Object3dContainer dlQ() {
    }

    @Override  // dji.midware.ar.min3d.parser.AParser, dji.midware.ar.min3d.parser.IParser
    public void parse() {
    }

    private void xE(String s) {
    }
}

