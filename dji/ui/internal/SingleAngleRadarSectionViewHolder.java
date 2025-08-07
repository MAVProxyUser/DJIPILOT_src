package dji.ui.internal;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import dji.common.flightcontroller.ObstacleDetectionSector;

public class SingleAngleRadarSectionViewHolder extends RadarSectionViewHolder {
    private boolean isVisible;
    private int level;
    private ImageView mwX;
    private boolean mxa;
    private boolean mxb;
    private ImageView mxh;

    public SingleAngleRadarSectionViewHolder(int v, int v1, int v2, View view0) {
        this.mxh = (ImageView)view0.findViewById(v);
        this.mxc = (TextView)view0.findViewById(v1);
        this.mwX = (ImageView)view0.findViewById(v2);
    }

    @Override  // dji.ui.internal.RadarSectionViewHolder
    public void Ssss(double f) {
    }

    @Override  // dji.ui.internal.RadarSectionViewHolder
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObstacleDetectionSector[] arr_obstacleDetectionSector) {
    }

    @Override  // dji.ui.internal.RadarSectionViewHolder
    public void hide() {
    }

    private void show() {
    }

    @Override  // dji.ui.internal.RadarSectionViewHolder
    public void update() {
    }
}

