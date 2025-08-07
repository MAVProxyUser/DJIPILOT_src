package com.dji.industry.pilot.data.cache.po;

import com.dji.industry.pilot.data.cache.dao.DaoSession;
import com.dji.industry.pilot.data.cache.dao.WaypointMissionEntityDao;
import com.dji.industry.pilot.data.model.Model;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import java.util.List;
import org.greenrobot.greendao.DaoException;

public class WaypointMissionEntity implements DBEntity {
    private transient DaoSession cEM;
    private Long cJA;
    private MissionInfoEntity cJB;
    private Long cJC;
    private WaylineEntity cJD;
    private List cJE;
    private transient WaypointMissionEntityDao cJF;
    private transient Long cJG;
    private transient Long cJH;
    private Long id;

    public WaypointMissionEntity() {
    }

    public WaypointMissionEntity(Long long0, Long long1, Long long2) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkk(Long long0) {
        this.cJC = long0;
    }

    public void Kkkkkkkkkkkkkkkkkkkkkk(Long long0) {
        this.cJA = long0;
    }

    public Long Ny() {
    }

    @Override  // com.dji.industry.pilot.data.cache.po.DBEntity
    public Model VT() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaylineEntity waylineEntity0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoEntity missionInfoEntity0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DaoSession daoSession0) {
    }

    public Long Yc() {
    }

    public Long Yd() {
    }

    public MissionInfoEntity Ye() {
        Long long0 = this.cJA;
        if(this.cJG == null || !this.cJG.equals(long0)) {
            DaoSession daoSession0 = this.cEM;
            if(daoSession0 != null) {
                MissionInfoEntity missionInfoEntity0 = (MissionInfoEntity)daoSession0.VB().load(long0);
                synchronized(this) {
                    this.cJB = missionInfoEntity0;
                    this.cJG = long0;
                    return this.cJB;
                }
            }
            throw new DaoException("Entity is detached from DAO context");
        }
        return this.cJB;
    }

    public WaylineEntity Yf() {
    }

    public List Yg() {
    }

    public void Yh() {
    }

    public WaypointMissionModel Yi() {
    }

    public void delete() {
        WaypointMissionEntityDao waypointMissionEntityDao0 = this.cJF;
        if(waypointMissionEntityDao0 != null) {
            waypointMissionEntityDao0.delete(this);
            return;
        }
        throw new DaoException("Entity is detached from DAO context");
    }

    public void refresh() {
    }

    public void update() {
    }
}

