package dji.midware.ar.min3d.objectPrimitives;

import android.graphics.Bitmap;
import dji.midware.ar.min3d.core.Object3dContainer;
import dji.midware.ar.min3d.vos.Color4;
import dji.midware.ar.min3d.vos.Number3d;

public class SkyBox extends Object3dContainer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Face extends Enum {
        public static final enum Face All;
        public static final enum Face Down;
        public static final enum Face East;
        public static final enum Face North;
        public static final enum Face South;
        public static final enum Face Up;
        public static final enum Face West;
        private static final Face[] jYE;

        static {
            Face.North = new Face("North", 0);
            Face.East = new Face("East", 1);
            Face.South = new Face("South", 2);
            Face.West = new Face("West", 3);
            Face.Up = new Face("Up", 4);
            Face.Down = new Face("Down", 5);
            Face.All = new Face("All", 6);
            Face.jYE = new Face[]{Face.North, Face.East, Face.South, Face.West, Face.Up, Face.Down, Face.All};
        }

        private Face(String s, int v) {
            super(s, v);
        }

        public static Face valueOf(String s) {
        }

        public static Face[] values() {
        }
    }

    private float jYB;
    private Color4 jYC;
    private Rectangle[] jYD;
    private int quality;
    private float size;

    public SkyBox(float f, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Face skyBox$Face0, int v, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Face skyBox$Face0, Bitmap bitmap0, String s) {
    }

    private void build() {
        this.jYC = new Color4();
        this.jYD = new Rectangle[6];
        Rectangle rectangle0 = new Rectangle(this.size, this.size, this.quality, this.quality, this.jYC);
        Rectangle rectangle1 = new Rectangle(this.size, this.size, this.quality, this.quality, this.jYC);
        Rectangle rectangle2 = new Rectangle(this.size, this.size, this.quality, this.quality, this.jYC);
        Rectangle rectangle3 = new Rectangle(this.size, this.size, this.quality, this.quality, this.jYC);
        Rectangle rectangle4 = new Rectangle(this.size, this.size, this.quality, this.quality, this.jYC);
        Rectangle rectangle5 = new Rectangle(this.size, this.size, this.quality, this.quality, this.jYC);
        Number3d number3d0 = rectangle0.dkL();
        number3d0.z = this.jYB;
        rectangle0.qx(false);
        rectangle1.dkM().y = -90.0f;
        Number3d number3d1 = rectangle1.dkL();
        number3d1.x = this.jYB;
        rectangle1.qw(true);
        rectangle1.qx(false);
        rectangle2.dkM().y = 180.0f;
        Number3d number3d2 = rectangle2.dkL();
        number3d2.z = -this.jYB;
        rectangle2.qx(false);
        rectangle3.dkM().y = 90.0f;
        Number3d number3d3 = rectangle3.dkL();
        number3d3.x = -this.jYB;
        rectangle3.qw(true);
        rectangle3.qx(false);
        rectangle4.dkM().x = 90.0f;
        Number3d number3d4 = rectangle4.dkL();
        number3d4.y = this.jYB;
        rectangle4.qw(true);
        rectangle4.qx(false);
        rectangle5.dkM().x = -90.0f;
        Number3d number3d5 = rectangle5.dkL();
        number3d5.y = -this.jYB;
        rectangle5.qw(true);
        rectangle5.qx(false);
        this.jYD[Face.North.ordinal()] = rectangle0;
        this.jYD[Face.East.ordinal()] = rectangle1;
        this.jYD[Face.South.ordinal()] = rectangle2;
        this.jYD[Face.West.ordinal()] = rectangle3;
        this.jYD[Face.Up.ordinal()] = rectangle4;
        this.jYD[Face.Down.ordinal()] = rectangle5;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectangle0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectangle1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectangle2);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectangle3);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectangle4);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectangle5);
    }
}

