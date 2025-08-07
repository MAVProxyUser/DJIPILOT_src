package dji.midware.ar.min3d.vos;

import dji.midware.ar.min3d.Utils;
import dji.midware.ar.min3d.interfaces.IDirtyParent;
import java.nio.FloatBuffer;

public class Number3dManaged extends AbstractDirtyManaged {
    private FloatBuffer kaC;
    private float kaY;
    private float kaZ;
    private float kba;

    public Number3dManaged(float f, float f1, float f2, IDirtyParent iDirtyParent0) {
        super(iDirtyParent0);
        this.kaY = f;
        this.kaZ = f1;
        this.kba = f2;
        this.kaC = this.dlU();
        this.dlN();
    }

    public Number3dManaged(IDirtyParent iDirtyParent0) {
    }

    public void Wwwwwwwwwwwwwww(float f, float f1, float f2) {
        this.kaY = f;
        this.kaZ = f1;
        this.kba = f2;
        this.dlN();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0) {
        this.kaY = number3d0.x;
        this.kaZ = number3d0.y;
        this.kba = number3d0.z;
        this.dlN();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3dManaged number3dManaged0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FloatBuffer floatBuffer0) {
    }

    public FloatBuffer dlU() {
        return Utils.Wwwwwwwwwwwwwwwwww(this.kaY, this.kaZ, this.kba);
    }

    public FloatBuffer dma() {
    }

    public void dmb() {
    }

    public Number3d dmr() {
    }

    public float getX() {
    }

    public float getY() {
    }

    public float getZ() {
    }

    public void setX(float f) {
    }

    public void setY(float f) {
    }

    public void setZ(float f) {
    }

    @Override
    public String toString() {
    }
}

