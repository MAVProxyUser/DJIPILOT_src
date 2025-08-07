package dji.ui.internal;

import android.widget.TextView;
import dji.common.flightcontroller.ObstacleDetectionSector;
import dji.ui.utils.DJIUnitUtil.UnitType;
import dji.ui.utils.DJIUnitUtil;
import java.util.Locale;

public abstract class RadarSectionViewHolder {
    private static UnitType msF;
    protected TextView mxc;
    private float mxd;
    private double mxe;
    private static String mxf;

    static {
    }

    public void Ssss(double f) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObstacleDetectionSector[] arg1);

    public double dYE() {
        return this.mxe;
    }

    public abstract void hide();

    public static void setWidgetUnitType(UnitType dJIUnitUtil$UnitType0) {
        RadarSectionViewHolder.msF = dJIUnitUtil$UnitType0;
        RadarSectionViewHolder.mxf = DJIUnitUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadarSectionViewHolder.msF);
    }

    public void update() {
        this.mxc.setText(String.format(Locale.US, "%.1f %s", ((float)this.mxd), RadarSectionViewHolder.mxf));
    }
}

