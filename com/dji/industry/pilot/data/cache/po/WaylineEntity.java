package com.dji.industry.pilot.data.cache.po;

import com.dji.industry.pilot.data.cache.dao.DaoSession;
import com.dji.industry.pilot.data.cache.dao.WaylineEntityDao;
import com.dji.industry.pilot.data.model.Model;
import com.dji.industry.pilot.data.model.WaylineModel;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.common.mission.waypoint.WaypointMissionFlightPathMode;
import dji.common.mission.waypoint.WaypointMissionGotoWaypointMode;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;

public class WaylineEntity implements DBEntity {
    private Float altitude;
    private transient DaoSession cEM;
    private Float cIR;
    private Float cIS;
    private WaypointMissionGotoWaypointMode cIT;
    private WaypointMissionFinishedAction cIU;
    private Double cIV;
    private Double cIW;
    private Boolean cIX;
    private Boolean cIY;
    private Integer cIZ;
    private WaypointV2FlightPathMode cJa;
    private Long cJb;
    private DroneInfoEntity cJc;
    private transient WaylineEntityDao cJd;
    private transient Long cJe;
    private WaypointMissionFlightPathMode flightPathMode;
    private WaypointMissionHeadingMode headingMode;
    private Long id;

    public WaylineEntity() {
    }

    public WaylineEntity(Long long0, Float float0, Float float1, Float float2, WaypointMissionGotoWaypointMode waypointMissionGotoWaypointMode0, WaypointMissionFinishedAction waypointMissionFinishedAction0, WaypointMissionHeadingMode waypointMissionHeadingMode0, Double double0, Double double1, WaypointMissionFlightPathMode waypointMissionFlightPathMode0, Boolean boolean0, Boolean boolean1, Integer integer0, WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0, Long long1) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(Long long0) {
    }

    public Long Ny() {
        return this.id;
    }

    @Override  // com.dji.industry.pilot.data.cache.po.DBEntity
    public Model VT() {
    }

    public void Wwwww(Integer integer0) {
    }

    public void Wwwwwwwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneInfoEntity droneInfoEntity0) {
        synchronized(this) {
            this.cJc = droneInfoEntity0;
            this.cJb = droneInfoEntity0 == null ? null : droneInfoEntity0.Ny();
            this.cJe = this.cJb;
            return;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFlightPathMode waypointMissionFlightPathMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionGotoWaypointMode waypointMissionGotoWaypointMode0) {
        this.cIT = waypointMissionGotoWaypointMode0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionHeadingMode waypointMissionHeadingMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0) {
        this.cJa = waypointV2MissionTypes$WaypointV2FlightPathMode0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Double double0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DaoSession daoSession0) {
        this.cEM = daoSession0;
        this.cJd = daoSession0 == null ? null : daoSession0.VE();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Double double0) {
    }

    public Long XA() {
        return this.cJb;
    }

    public DroneInfoEntity XB() {
    }

    public WaylineModel Xo() {
    }

    public Float Xp() {
        return this.cIR;
    }

    public Float Xq() {
    }

    public WaypointMissionGotoWaypointMode Xr() {
    }

    public WaypointMissionFinishedAction Xs() {
    }

    public Double Xt() {
    }

    public Double Xu() {
        return this.cIW;
    }

    public Boolean Xv() {
        return this.cIX;
    }

    public Boolean Xw() {
    }

    public Integer Xy() {
    }

    public WaypointV2FlightPathMode Xz() {
    }

    public void delete() {
    }

    public Float getAltitude() {
    }

    public WaypointMissionFlightPathMode getFlightPathMode() {
    }

    public WaypointMissionHeadingMode getHeadingMode() {
    }

    public void refresh() {
    }

    public void setAltitude(Float float0) {
        this.altitude = float0;
    }

    public void update() {
    }
}

