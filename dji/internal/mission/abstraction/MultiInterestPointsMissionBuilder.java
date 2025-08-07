package dji.internal.mission.abstraction;

import android.graphics.PointF;
import com.dji.mapkit.core.maps.DJIProjection;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.mission.waypoint.Waypoint;
import dji.common.mission.waypoint.WaypointMission.Builder;
import dji.common.mission.waypoint.WaypointMission;
import dji.common.mission.waypoint.WaypointMissionFlightPathMode;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypoint.WaypointTurnMode;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.LocationUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class MultiInterestPointsMissionBuilder extends Builder {
    private boolean isUseCustomDirection;
    private HashMap jCn;
    private boolean jCo;
    private boolean jCp;
    private boolean jCq;
    private DJIProjection jCr;
    private static final int jCs;

    public MultiInterestPointsMissionBuilder() {
    }

    public MultiInterestPointsMissionBuilder(WaypointMission waypointMission0) {
        super(waypointMission0);
        this.jCn = new HashMap();
        this.jCo = true;
        this.isUseCustomDirection = false;
        this.jCp = false;
        this.jCq = true;
        this.isMultiInterestPointMission = true;
        if(waypointMission0.getHeadingMode() == WaypointMissionHeadingMode.TOWARD_POINT_OF_INTEREST) {
            this.isMultiInterestPointMission = false;
        }
        if(!waypointMission0.isGimbalPitchRotationEnabled()) {
            this.jCo = false;
        }
    }

    public MultiInterestPointsMissionBuilder(MultiInterestPointsMissionBuilder multiInterestPointsMissionBuilder0) {
    }

    private static double Illlllll(double f, double f1) {
    }

    public DJILatLng Illllllll(double f, double f1) {
    }

    public DJILatLng Illlllllll(double f, double f1) {
    }

    public MultiInterestPointsMissionBuilder Www(Collection collection0) {
    }

    private DJILatLng Wwwwwwwwwwww(PointF pointF0) {
        return new DJILatLng(((double)pointF0.y), ((double)pointF0.x));
    }

    private static double Wwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {
    }

    public LocationCoordinate3D Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0) {
    }

    public MultiInterestPointsMissionBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, int v) {
    }

    private double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0, LocationCoordinate3D locationCoordinate3D0) {
    }

    public DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0) {
        if(waypoint0 != null && (this.waypointList.contains(waypoint0))) {
            int v = this.waypointList.indexOf(waypoint0);
            if(v > 0) {
                Waypoint waypoint1 = (Waypoint)this.waypointList.get(v - 1);
                if(v - 1 != 0 && this.flightPathMode != WaypointMissionFlightPathMode.NORMAL && (this.jCq)) {
                    float f = waypoint1.cornerRadiusInMeters * 1.0f;
                    float f1 = (float)LocationUtils.gps2m(waypoint0.coordinate, waypoint1.coordinate);
                    return f > f1 ? new DJILatLng(waypoint1.coordinate.getLatitude(), waypoint1.coordinate.getLongitude()) : this.Wwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypoint0.coordinate), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypoint1.coordinate), f / f1));
                }
                return new DJILatLng(waypoint1.coordinate.getLatitude(), waypoint1.coordinate.getLongitude());
            }
        }
        return null;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0, LocationCoordinate3D locationCoordinate3D0) {
        return (int)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypoint0, locationCoordinate3D0);
    }

    public DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0) {
    }

    private double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0, Waypoint waypoint1) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0, LocationCoordinate3D locationCoordinate3D0) {
    }

    private PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, PointF pointF1, float f) {
    }

    private PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0) {
    }

    private double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0, Waypoint waypoint1, Waypoint waypoint2) {
        double f = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypoint0, waypoint1);
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypoint1, waypoint2) - f;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0, Waypoint waypoint1) {
    }

    private PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, PointF pointF1, PointF pointF2, float f) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, PointF pointF1, PointF pointF2, int v) {
    }

    public MultiInterestPointsMissionBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIProjection dJIProjection0) {
        this.jCr = dJIProjection0;
        return this;
    }

    public MultiInterestPointsMissionBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0, LocationCoordinate3D locationCoordinate3D0) {
    }

    public MultiInterestPointsMissionBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, LocationCoordinate3D locationCoordinate3D0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0, int v) {
    }

    @Override  // dji.common.mission.waypoint.WaypointMission$Builder
    public WaypointMission build() {
        if(!this.isMultiInterestPointMission) {
            return super.build();
        }
        this.headingMode = this.jCn.size() == 0 && !this.isUseCustomDirection ? WaypointMissionHeadingMode.AUTO : WaypointMissionHeadingMode.USING_WAYPOINT_HEADING;
        int v = 0;
        Iterator iterator0 = this.waypointList.iterator();
        Object object1 = null;
        float f = 0.0f;
        for(Object object0 = null; iterator0.hasNext(); object0 = waypoint0) {
            Object object2 = iterator0.next();
            Waypoint waypoint0 = (Waypoint)object2;
            if(object0 != null && this.jCn.get(object0) == null && !object0.isUseCustomDirection) {
                object0.heading = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Waypoint)object0), waypoint0);
            }
            LocationCoordinate3D locationCoordinate3D0 = (LocationCoordinate3D)this.jCn.get(waypoint0);
            if(locationCoordinate3D0 != null) {
                if(this.jCo) {
                    waypoint0.gimbalPitch = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypoint0, locationCoordinate3D0);
                    f = waypoint0.gimbalPitch;
                    v = 1;
                }
                waypoint0.heading = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypoint0, locationCoordinate3D0);
            }
            else if(object0 != null) {
                if(v != 0 && (this.jCo)) {
                    if(!this.jCp) {
                        waypoint0.gimbalPitch = f;
                    }
                    f = waypoint0.gimbalPitch;
                }
                if(!this.isUseCustomDirection) {
                    waypoint0.heading = object0.heading;
                }
            }
            if(object0 != null) {
                object0.turnMode = this.cj(object0.heading, waypoint0.heading);
            }
            if(object1 != null) {
                object1.turnMode = this.cj(object1.heading, object0.heading);
            }
            object1 = object0;
        }
        return new WaypointMission(this);
    }

    private WaypointTurnMode cj(int v, int v1) {
    }

    public boolean dbV() {
    }

    public MultiInterestPointsMissionBuilder dbW() {
        this.jCq = true;
        return this;
    }

    public MultiInterestPointsMissionBuilder dbX() {
    }

    public boolean dbY() {
    }

    public MultiInterestPointsMissionBuilder dbZ() {
    }

    public MultiInterestPointsMissionBuilder dca() {
    }

    public MultiInterestPointsMissionBuilder dcb() {
    }

    public MultiInterestPointsMissionBuilder dcc() {
    }

    public boolean dcd() {
    }

    public boolean dce() {
    }

    public Collection dcf() {
    }

    public void dcg() {
    }

    public MultiInterestPointsMissionBuilder pY(boolean z) {
    }

    public MultiInterestPointsMissionBuilder pZ(boolean z) {
    }
}

