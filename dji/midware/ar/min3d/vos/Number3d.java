package dji.midware.ar.min3d.vos;

public class Number3d {
    private static Number3d kaX;
    public float x;
    public float y;
    public float z;

    static {
        Number3d.kaX = new Number3d();
    }

    public Number3d() {
        this.x = 0.0f;
        this.y = 0.0f;
        this.z = 0.0f;
    }

    public Number3d(float f, float f1, float f2) {
    }

    public void Wwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0, Number3d number3d1) {
    }

    public static Number3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0, Number3d number3d1) {
    }

    public static Number3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0, Number3d number3d1) {
        return new Number3d(number3d0.x * number3d1.x, number3d0.y * number3d1.y, number3d0.z * number3d1.z);
    }

    public static Number3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0, Number3d number3d1) {
    }

    public static Number3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0, Number3d number3d1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0) {
    }

    public void Zzz(Float float0) {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public final Number3d dmq() {
    }

    public float length() {
    }

    public void normalize() {
        float f = (float)Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
        switch(f) {
            case 0: 
            case 0x3F800000: {
                return;
            }
            default: {
                this.x *= 1.0f / f;
                this.y *= 1.0f / f;
                this.z *= 1.0f / f;
                return;
            }
        }
    }

    public void rotateX(float f) {
    }

    public void rotateY(float f) {
    }

    public void rotateZ(float f) {
    }

    @Override
    public String toString() {
    }
}

