package dji.midware.ar.min3d.core;

import dji.midware.ar.min3d.interfaces.IDirtyParent;
import dji.midware.ar.min3d.interfaces.IObject3dContainer;
import dji.midware.ar.min3d.interfaces.ISceneController;
import dji.midware.ar.min3d.vos.CameraVo;
import dji.midware.ar.min3d.vos.Color4;
import dji.midware.ar.min3d.vos.Color4Managed;
import dji.midware.ar.min3d.vos.FogType;
import java.util.ArrayList;

public class Scene implements IDirtyParent, IObject3dContainer {
    private ManagedLightList jXY;
    private CameraVo jXZ;
    private boolean jXf;
    private ArrayList jXp;
    private Color4Managed jYa;
    private Color4 jYb;
    private float jYc;
    private float jYd;
    private FogType jYe;
    private boolean jYf;
    private ISceneController jYg;

    public Scene(ISceneController iSceneController0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color4 color40) {
        this.jYb = color40;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IObject3dContainer iObject3dContainer0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ISceneController iSceneController0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVo cameraVo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FogType fogType0) {
        this.jYe = fogType0;
    }

    public void cE(float f) {
    }

    public void cF(float f) {
    }

    @Override  // dji.midware.ar.min3d.interfaces.IObject3dContainer
    public int dkV() {
    }

    ArrayList dkW() {
    }

    public boolean dkv() {
    }

    public float dlA() {
    }

    public float dlB() {
    }

    public FogType dlC() {
    }

    public boolean dlD() {
    }

    @Override  // dji.midware.ar.min3d.interfaces.IDirtyParent
    public void dlE() {
    }

    public ISceneController dlv() {
    }

    public CameraVo dlw() {
    }

    public Color4Managed dlx() {
    }

    public ManagedLightList dly() {
        return this.jXY;
    }

    public Color4 dlz() {
    }

    void init() {
    }

    public void qG(boolean z) {
    }

    public void qx(boolean z) {
    }

    public void reset() {
    }

    void update() {
        this.jYg.djK();
        this.jYg.getUpdateSceneHandler().post(this.jYg.getUpdateSceneRunnable());
    }

    @Override  // dji.midware.ar.min3d.interfaces.IObject3dContainer
    public Object3d xv(String s) {
    }
}

