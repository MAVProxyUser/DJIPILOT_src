package dji.common.flightcontroller.flightassistant;

import com.dji.cmd.v1.protocol.TimeLapseWaypointInfo;

public class TimeLapseWaypoint {
    public float altitude;
    public float gimbalPitch;
    public float gimbalRoll;
    public float gimbalYaw;
    public float height;
    public int id;
    public double latitude;
    public double longitude;
    public long pointIndex;
    public long trajId;
    public float x;
    public float y;
    public float z;

    public static TimeLapseWaypoint getFromProtocolData(TimeLapseWaypointInfo timeLapseWaypointInfo0) {
        TimeLapseWaypoint timeLapseWaypoint0 = new TimeLapseWaypoint();
        timeLapseWaypoint0.pointIndex = timeLapseWaypointInfo0.getIndex();
        timeLapseWaypoint0.x = timeLapseWaypointInfo0.MY();
        timeLapseWaypoint0.y = timeLapseWaypointInfo0.MZ();
        timeLapseWaypoint0.z = timeLapseWaypointInfo0.Na();
        timeLapseWaypoint0.height = timeLapseWaypointInfo0.getHeight();
        timeLapseWaypoint0.gimbalPitch = timeLapseWaypointInfo0.getGimbalPitch();
        timeLapseWaypoint0.gimbalRoll = timeLapseWaypointInfo0.getGimbalRoll();
        timeLapseWaypoint0.gimbalYaw = timeLapseWaypointInfo0.getGimbalYaw();
        timeLapseWaypoint0.longitude = timeLapseWaypointInfo0.getLongitude();
        timeLapseWaypoint0.latitude = timeLapseWaypointInfo0.getLatitude();
        timeLapseWaypoint0.altitude = timeLapseWaypointInfo0.getAltitude();
        timeLapseWaypoint0.trajId = timeLapseWaypointInfo0.getTrajId();
        return timeLapseWaypoint0;
    }

    public TimeLapseWaypointInfo toProtocolData() {
    }
}

