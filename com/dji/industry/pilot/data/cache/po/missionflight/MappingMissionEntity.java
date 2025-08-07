package com.dji.industry.pilot.data.cache.po.missionflight;

import com.dji.industry.pilot.data.cache.dao.DaoSession;
import com.dji.industry.pilot.data.cache.dao.MappingMissionEntityDao;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.MissionInfoEntity;
import com.dji.industry.pilot.data.model.Model;
import com.dji.industry.pilot.data.model.missionflight.MappingMissionModel;
import java.util.List;

public class MappingMissionEntity implements DBEntity {
    private transient DaoSession cEM;
    private Long cJA;
    private MissionInfoEntity cJB;
    private transient Long cJG;
    private Long cJP;
    private MappingWaylineEntity cJQ;
    private List cJR;
    private transient MappingMissionEntityDao cJS;
    private transient Long cJT;
    private Long id;

    public MappingMissionEntity() {
    }

    public MappingMissionEntity(Long long0, Long long1, Long long2) {
    }

    public void Kkkkkkkkkkkkkkkkkkk(Long long0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkk(Long long0) {
    }

    public Long Ny() {
    }

    @Override  // com.dji.industry.pilot.data.cache.po.DBEntity
    public Model VT() {
        return this.Ys();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingWaylineEntity mappingWaylineEntity0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoEntity missionInfoEntity0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DaoSession daoSession0) {
        this.cEM = daoSession0;
        this.cJS = daoSession0 == null ? null : daoSession0.VK();
    }

    public Long Yc() {
    }

    public MissionInfoEntity Ye() {
    }

    public MappingMissionModel Ys() {
    }

    public Long Yt() {
    }

    public MappingWaylineEntity Yu() {
    }

    public List Yv() {
    }

    public void Yw() {
    }

    public void delete() {
    }

    public void refresh() {
    }

    public void update() {
    }
}

