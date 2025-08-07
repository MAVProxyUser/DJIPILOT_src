package com.dji.industry.pilot.data.cache.po.missionflight;

import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.cache.dao.DaoSession;
import com.dji.industry.pilot.data.cache.dao.MappingWaylineEntityDao;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.model.Model;
import com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;

public class MappingWaylineEntity implements DBEntity {
    private transient DaoSession cEM;
    private WaypointMissionFinishedAction cIU;
    private MissionType cIu;
    private Integer cJU;
    private Integer cJV;
    private Float cJW;
    private Float cJX;
    private Integer cJY;
    private Float cJZ;
    private Integer cKa;
    private Integer cKb;
    private Integer cKc;
    private Integer cKd;
    private Integer cKe;
    private Long cKf;
    private MappingCameraEntity cKg;
    private Boolean cKh;
    private transient MappingWaylineEntityDao cKi;
    private transient Long cKj;
    private Integer cKk;
    private Long id;
    private Float speed;

    public MappingWaylineEntity() {
    }

    public MappingWaylineEntity(Long long0, Integer integer0, Integer integer1, Float float0, Float float1, Float float2, Integer integer2, Float float3, Integer integer3, Integer integer4, Integer integer5, Integer integer6, Integer integer7, Long long1, WaypointMissionFinishedAction waypointMissionFinishedAction0, MissionType missionType0, Boolean boolean0, Integer integer8) {
    }

    public void Kkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkkk(Integer integer0) {
        this.cKd = integer0;
    }

    public void Kkkkkkkkkkkkkk(Integer integer0) {
        this.cKc = integer0;
    }

    public void Kkkkkkkkkkkkkkk(Integer integer0) {
        this.cKb = integer0;
    }

    public void Kkkkkkkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkkkkkkkk(Integer integer0) {
    }

    public void Kkkkkkkkkkkkkkkkkk(Long long0) {
    }

    public void Kkkkkkkkkkkkkkkkkkk(Integer integer0) {
    }

    public Long Ny() {
        return this.id;
    }

    @Override  // com.dji.industry.pilot.data.cache.po.DBEntity
    public Model VT() {
    }

    public MissionType WM() {
    }

    public void Wwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwww(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(Float float0) {
        this.speed = float0;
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
        this.cIu = missionType0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DaoSession daoSession0) {
        this.cEM = daoSession0;
        this.cKi = daoSession0 == null ? null : daoSession0.VL();
    }

    public Float XX() {
    }

    public WaypointMissionFinishedAction Xs() {
    }

    public Float YA() {
        return this.cJW;
    }

    public Float YB() {
        return this.cJX;
    }

    public Integer YC() {
    }

    public Float YD() {
    }

    public Integer YE() {
        return this.cKa;
    }

    public Integer YF() {
    }

    public Integer YG() {
    }

    public Integer YH() {
    }

    public Integer YI() {
    }

    public Boolean YJ() {
    }

    public Integer YK() {
    }

    public Long YL() {
        return this.cKf;
    }

    public MappingCameraEntity YM() {
    }

    public Mapping2DWaylineModel Yx() {
    }

    public Integer Yy() {
    }

    public Integer Yz() {
        return this.cJV;
    }

    public void delete() {
    }

    public void refresh() {
    }

    public void update() {
    }
}

