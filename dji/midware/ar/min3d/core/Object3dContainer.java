package dji.midware.ar.min3d.core;

import dji.midware.ar.min3d.interfaces.IObject3dContainer;
import java.util.ArrayList;

public class Object3dContainer extends Object3d implements IObject3dContainer {
    protected ArrayList jXp;

    public Object3dContainer() {
        Boolean boolean0 = Boolean.valueOf(false);
        super(0, 0, boolean0, boolean0, boolean0);
        this.jXp = new ArrayList();
    }

    public Object3dContainer(int v, int v1) {
        Boolean boolean0 = Boolean.valueOf(true);
        super(v, v1, boolean0, boolean0, boolean0);
        this.jXp = new ArrayList();
    }

    public Object3dContainer(int v, int v1, Boolean boolean0, Boolean boolean1, Boolean boolean2) {
    }

    public Object3dContainer(Vertices vertices0, FacesBufferedList facesBufferedList0, TextureList textureList0) {
    }

    @Override  // dji.midware.ar.min3d.interfaces.IObject3dContainer
    public Object3d Ij(int v) {
    }

    @Override  // dji.midware.ar.min3d.interfaces.IObject3dContainer
    public Object3d Ik(int v) {
    }

    @Override  // dji.midware.ar.min3d.interfaces.IObject3dContainer
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object3d object3d0) {
    }

    @Override  // dji.midware.ar.min3d.interfaces.IObject3dContainer
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object3d object3d0) {
    }

    @Override  // dji.midware.ar.min3d.interfaces.IObject3dContainer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object3d object3d0) {
    }

    @Override  // dji.midware.ar.min3d.interfaces.IObject3dContainer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object3d object3d0, int v) {
    }

    @Override  // dji.midware.ar.min3d.core.Object3d
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // dji.midware.ar.min3d.core.Object3d
    public Object3d dkU() {
    }

    @Override  // dji.midware.ar.min3d.interfaces.IObject3dContainer
    public int dkV() {
        return this.jXp.size();
    }

    ArrayList dkW() {
    }

    public final Object3dContainer dkX() {
    }

    @Override  // dji.midware.ar.min3d.interfaces.IObject3dContainer
    public Object3d xv(String s) {
    }
}

