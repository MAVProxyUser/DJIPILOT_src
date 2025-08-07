package dji.internal.camera;

import dji.internal.camera.Lens.GD610ThermalLens;
import dji.internal.camera.Lens.GD610WideLens;
import dji.internal.camera.Lens.GD610ZoomLens;

public class GD610TripleCamera extends MultiLensCamera {
    @Override  // dji.internal.camera.MultiLensCamera
    protected void cXT() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new GD610ZoomLens(), 0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new GD610WideLens(), 1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new GD610ThermalLens(), 2);
    }
}

