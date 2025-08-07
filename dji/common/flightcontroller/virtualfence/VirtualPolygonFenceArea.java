package dji.common.flightcontroller.virtualfence;

import java.util.ArrayList;

public class VirtualPolygonFenceArea {
    private ArrayList coordinatePoints;
    private int totalPointsCount;

    public VirtualPolygonFenceArea(int v, ArrayList arrayList0) {
        this.totalPointsCount = 0;
        this.totalPointsCount = v;
        this.coordinatePoints = arrayList0;
    }

    public ArrayList getCoordinatePoints() {
        return this.coordinatePoints;
    }

    public int getTotalPointsCount() {
        return this.totalPointsCount;
    }
}

