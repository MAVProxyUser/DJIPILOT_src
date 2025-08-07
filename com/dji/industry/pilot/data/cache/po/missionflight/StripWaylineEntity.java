package com.dji.industry.pilot.data.cache.po.missionflight;

import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.cache.dao.DaoSession;
import com.dji.industry.pilot.data.cache.dao.StripWaylineEntityDao;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.model.Model;
import com.dji.industry.pilot.data.model.missionflight.StripWaylineModel;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;

public class StripWaylineEntity implements DBEntity {
    private transient DaoSession cEM;
    private WaypointMissionFinishedAction cIU;
    private MissionType cIu;
    private Integer cJV;
    private Float cJW;
    private Integer cJY;
    private Integer cKa;
    private Integer cKb;
    private Integer cKe;
    private Long cKf;
    private MappingCameraEntity cKg;
    private transient Long cKj;
    private Integer cKk;
    private Integer cKq;
    private Integer cKr;
    private Integer cKs;
    private Integer cKt;
    private String cKu;
    private Boolean cKv;
    private transient StripWaylineEntityDao cKw;
    private Long id;
    private Float speed;

    public StripWaylineEntity() {
    }

    public StripWaylineEntity(Long long0, Integer integer0, Float float0, Float float1, Integer integer1, Integer integer2, Integer integer3, Integer integer4, Long long1, WaypointMissionFinishedAction waypointMissionFinishedAction0, MissionType missionType0, Integer integer5, Integer integer6, Integer integer7, Integer integer8, Integer integer9, String s, Boolean boolean0) {
        this.id = long0;
        this.cJV = integer0;
        this.cJW = float0;
        this.speed = float1;
        this.cJY = integer1;
        this.cKa = integer2;
        this.cKb = integer3;
        this.cKe = integer4;
        this.cKf = long1;
        this.cIU = waypointMissionFinishedAction0;
        this.cIu = missionType0;
        this.cKk = integer5;
        this.cKq = integer6;
        this.cKr = integer7;
        this.cKs = integer8;
        this.cKt = integer9;
        this.cKu = s;
        this.cKv = boolean0;
    }

    public void Kkkkkkk(Integer integer0) {
        this.cKt = integer0;
    }

    public void Kkkkkkkk(Integer integer0) {
        this.cKs = integer0;
    }

    public void Kkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkk(Integer integer0) {
        this.cKq = integer0;
    }

    public void Kkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkkkkkkkk(Long long0) {
    }

    public Long Ny() {
    }

    @Override  // com.dji.industry.pilot.data.cache.po.DBEntity
    public Model VT() {
    }

    public MissionType WM() {
    }

    public void Wwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEntity mappingCameraEntity0) {
        synchronized(this) {
            this.cKg = mappingCameraEntity0;
            this.cKf = mappingCameraEntity0 == null ? null : mappingCameraEntity0.Ny();
            this.cKj = this.cKf;
            return;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DaoSession daoSession0) {
        this.cEM = daoSession0;
        this.cKw = daoSession0 == null ? null : daoSession0.VP();
    }

    public Float XX() {
    }

    public WaypointMissionFinishedAction Xs() {
    }

    public Float YA() {
        return this.cJW;
    }

    public Integer YC() {
    }

    public Integer YE() {
    }

    public Integer YF() {
    }

    public Integer YI() {
    }

    public Integer YK() {
    }

    public Long YL() {
    }

    public MappingCameraEntity YM() {
    }

    public StripWaylineModel YT() {
    }

    public Integer YU() {
    }

    public Integer YV() {
    }

    public Integer YW() {
    }

    public Integer YX() {
    }

    public Boolean YY() {
    }

    public String YZ() {
    }

    public Integer Yz() {
    }

    public void delete() {
    }

    public void ey(String s) {
    }

    public void refresh() {
    }

    public void update() {
    }
}

