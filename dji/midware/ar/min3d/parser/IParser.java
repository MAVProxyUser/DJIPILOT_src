package dji.midware.ar.min3d.parser;

import dji.midware.ar.min3d.animation.AnimationObject3d;
import dji.midware.ar.min3d.core.Object3dContainer;

public interface IParser {
    Object3dContainer dlQ();

    AnimationObject3d dlR();

    void parse();
}

