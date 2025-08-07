package dji.ui.internal;

import android.view.View;
import android.widget.ImageView;
import dji.common.flightcontroller.ObstacleDetectionSector;

public class MultiAngleRadarSectionViewHolder extends RadarSectionViewHolder {
    private boolean isEnabled;
    private boolean isVisible;
    private ImageView[] mwW;
    private ImageView mwX;
    private ImageView mwY;
    private int[] mwZ;
    private boolean mxa;
    private boolean mxb;

    public MultiAngleRadarSectionViewHolder(int[] arr_v, int v, int v1, int v2, View view0) {
    }

    @Override  // dji.ui.internal.RadarSectionViewHolder
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObstacleDetectionSector[] arr_obstacleDetectionSector) {
    }

    private void dYC() {
    }

    private void dYD() {
    }

    private void disable() {
    }

    private void enable() {
    }

    @Override  // dji.ui.internal.RadarSectionViewHolder
    public void hide() {
    }

    @Override  // dji.ui.internal.RadarSectionViewHolder
    public void update() {
        super.update();
        if(!this.mxa && !this.mxb) {
            if(!this.isVisible) {
                this.hide();
                return;
            }
            if(!this.isEnabled) {
                this.disable();
                return;
            }
            this.enable();
            for(int v = 0; true; ++v) {
                int[] arr_v = this.mwZ;
                if(v >= arr_v.length) {
                    return;
                }
                ImageView[] arr_imageView = this.mwW;
                if(v >= arr_imageView.length) {
                    return;
                }
                if(arr_v[v] != -1) {
                    arr_imageView[v].setVisibility(0);
                    this.mwW[v].setImageLevel(this.mwZ[v]);
                }
            }
            return;
        }
        this.hide();
    }
}

