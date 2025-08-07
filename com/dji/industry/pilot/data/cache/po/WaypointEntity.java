package com.dji.industry.pilot.data.cache.po;

import com.dji.industry.pilot.data.cache.converter.CameraActionMode;
import com.dji.industry.pilot.data.cache.converter.PointTurnMode;
import com.dji.industry.pilot.data.cache.dao.DaoSession;
import com.dji.industry.pilot.data.cache.dao.WaypointEntityDao;
import com.dji.industry.pilot.data.model.Model;
import com.dji.industry.pilot.data.model.WaypointModel;
import com.dji.industry.pilot.data.utils.ModelUtil;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;
import java.util.List;
import org.greenrobot.greendao.DaoException;

public class WaypointEntity implements DBEntity {
    private List actions;
    private Float altitude;
    private transient DaoSession cEM;
    private WaypointV2FlightPathMode cJa;
    private Long cJo;
    private Boolean cJp;
    private Float cJq;
    private PointTurnMode cJr;
    private CameraActionMode cJs;
    private Float cJt;
    private Integer cJu;
    private transient WaypointEntityDao cJv;
    private Boolean cJw;
    private Boolean cJx;
    private Boolean cJy;
    private List cJz;
    private Float gimbalPitch;
    private Integer heading;
    private WaypointMissionHeadingMode headingMode;
    private Long id;
    private Integer index;
    private Double latitude;
    private Double longitude;
    private Float speed;

    public WaypointEntity() {
    }

    public WaypointEntity(Long long0, Long long1, Double double0, Double double1, Float float0, Boolean boolean0, Integer integer0, Float float1, PointTurnMode pointTurnMode0, Float float2, Float float3, CameraActionMode cameraActionMode0, Float float4, Integer integer1, Integer integer2, Boolean boolean1, Boolean boolean2, Boolean boolean3, WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0, WaypointMissionHeadingMode waypointMissionHeadingMode0, List list0) {
    }

    public void Illlllllllllllllllllllllll(List list0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkk(Long long0) {
    }

    public Long Ny() {
    }

    @Override  // com.dji.industry.pilot.data.cache.po.DBEntity
    public Model VT() {
        return this.XN();
    }

    public Integer WA() {
    }

    public void Wwwwwwwwwww(Integer integer0) {
    }

    public void Wwwwwwwwwwww(Boolean boolean0) {
        this.cJp = boolean0;
    }

    public void Wwwwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(Float float0) {
        this.cJq = float0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraActionMode cameraActionMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointTurnMode pointTurnMode0) {
        this.cJr = pointTurnMode0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionHeadingMode waypointMissionHeadingMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DaoSession daoSession0) {
    }

    public WaypointModel XN() {
        WaypointModel waypointModel0 = new WaypointModel();
        waypointModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.id);
        waypointModel0.setLatitude(this.latitude.doubleValue());
        waypointModel0.setLongitude(this.longitude.doubleValue());
        waypointModel0.setAltitude(this.altitude.floatValue());
        waypointModel0.aS(this.cJp.booleanValue());
        waypointModel0.jW(this.heading.intValue());
        waypointModel0.setCornerRadius(this.cJq.floatValue());
        waypointModel0.jX(this.cJu.intValue());
        waypointModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cJs);
        waypointModel0.Ss(this.cJt.floatValue());
        waypointModel0.setSpeed(this.speed.floatValue());
        waypointModel0.setGimbalPitch(this.gimbalPitch.floatValue());
        waypointModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cJr);
        waypointModel0.Illllllll(ModelUtil.Kkkkkkkkkkkkkkkkkkkkkk(this.getActions()));
        waypointModel0.setIndex(this.index.intValue());
        waypointModel0.aT(this.cJw.booleanValue());
        waypointModel0.aU(this.cJx.booleanValue());
        waypointModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.headingMode);
        waypointModel0.Illlllllllllllllllllllllll(this.cJz);
        waypointModel0.aV(this.cJy.booleanValue());
        waypointModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cJa);
        return waypointModel0;
    }

    public Boolean XO() {
    }

    public List XP() {
    }

    public Boolean XQ() {
    }

    public Boolean XR() {
    }

    public Long XS() {
        return this.cJo;
    }

    public Boolean XT() {
    }

    public Integer XU() {
    }

    public Float XV() {
    }

    public PointTurnMode XW() {
        return this.cJr;
    }

    public Float XX() {
    }

    public CameraActionMode XY() {
    }

    public Float XZ() {
        return this.cJt;
    }

    public WaypointV2FlightPathMode Xz() {
    }

    public Integer Ya() {
    }

    public void Yb() {
    }

    public void delete() {
        WaypointEntityDao waypointEntityDao0 = this.cJv;
        if(waypointEntityDao0 != null) {
            waypointEntityDao0.delete(this);
            return;
        }
        throw new DaoException("Entity is detached from DAO context");
    }

    public List getActions() {
    }

    public Float getAltitude() {
    }

    public Float getGimbalPitch() {
        return this.gimbalPitch;
    }

    public WaypointMissionHeadingMode getHeadingMode() {
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public Double getLongitude() {
    }

    public void refresh() {
    }

    public void setAltitude(Float float0) {
    }

    public void setGimbalPitch(Float float0) {
    }

    public void setLatitude(Double double0) {
    }

    public void setLongitude(Double double0) {
    }

    public void update() {
    }
}

