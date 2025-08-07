package com.dji.industry.pilot.data.cache.po.missionflight;

import com.dji.industry.pilot.data.cache.dao.DaoSession;
import com.dji.industry.pilot.data.cache.dao.StripMissionEntityDao;
import com.dji.industry.pilot.data.cache.po.DBEntity;
import com.dji.industry.pilot.data.cache.po.MissionInfoEntity;
import com.dji.industry.pilot.data.model.Model;
import com.dji.industry.pilot.data.model.missionflight.StripMissionModel;
import java.util.List;
import org.greenrobot.greendao.DaoException;

public class StripMissionEntity implements DBEntity {
    private transient DaoSession cEM;
    private Long cJA;
    private MissionInfoEntity cJB;
    private transient Long cJG;
    private List cJR;
    private Long cKm;
    private StripWaylineEntity cKn;
    private transient StripMissionEntityDao cKo;
    private transient Long cKp;
    private Long id;

    public StripMissionEntity() {
    }

    public StripMissionEntity(Long long0, Long long1, Long long2) {
    }

    public void Kkkkkkkkkkkkkkkk(Long long0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkk(Long long0) {
    }

    public Long Ny() {
    }

    @Override  // com.dji.industry.pilot.data.cache.po.DBEntity
    public Model VT() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripWaylineEntity stripWaylineEntity0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoEntity missionInfoEntity0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DaoSession daoSession0) {
    }

    public StripMissionModel YQ() {
    }

    public Long YR() {
        return this.cKm;
    }

    public StripWaylineEntity YS() {
    }

    public Long Yc() {
    }

    public MissionInfoEntity Ye() {
    }

    public List Yv() {
    }

    public void Yw() {
    }

    public void delete() {
        StripMissionEntityDao stripMissionEntityDao0 = this.cKo;
        if(stripMissionEntityDao0 != null) {
            stripMissionEntityDao0.delete(this);
            return;
        }
        throw new DaoException("Entity is detached from DAO context");
    }

    public void refresh() {
        StripMissionEntityDao stripMissionEntityDao0 = this.cKo;
        if(stripMissionEntityDao0 != null) {
            stripMissionEntityDao0.refresh(this);
            return;
        }
        throw new DaoException("Entity is detached from DAO context");
    }

    public void update() {
        StripMissionEntityDao stripMissionEntityDao0 = this.cKo;
        if(stripMissionEntityDao0 != null) {
            stripMissionEntityDao0.update(this);
            return;
        }
        throw new DaoException("Entity is detached from DAO context");
    }
}

