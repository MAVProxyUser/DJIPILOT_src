package dji.midware.ar.min3d.parser;

import dji.midware.ar.min3d.animation.AnimationObject3d;
import dji.midware.ar.min3d.animation.KeyFrame;
import dji.midware.ar.min3d.core.Object3d;
import java.util.ArrayList;
import java.util.HashMap;

public class ParseObjectData {
    protected ArrayList jYV;
    protected ArrayList jYW;
    protected ArrayList jYX;
    protected ArrayList kae;
    protected int kaf;
    public String name;

    public ParseObjectData() {
    }

    public ParseObjectData(ArrayList arrayList0, ArrayList arrayList1, ArrayList arrayList2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object3d object3d0, HashMap hashMap0, TextureAtlas aParser$TextureAtlas0) {
    }

    public AnimationObject3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextureAtlas aParser$TextureAtlas0, HashMap hashMap0, KeyFrame[] arr_keyFrame) {
        AnimationObject3d animationObject3d0 = new AnimationObject3d(this.kaf * 3, this.kaf, arr_keyFrame.length);
        animationObject3d0.xu(this.name);
        animationObject3d0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_keyFrame);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animationObject3d0, hashMap0, aParser$TextureAtlas0);
        return animationObject3d0;
    }

    public Object3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, TextureAtlas aParser$TextureAtlas0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParseObjectFace parseObjectFace0) {
    }

    protected void cleanup() {
    }
}

