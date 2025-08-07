package com.dji.industry.pilot.data.cache.dao;

import java.util.Map;
import org.greenrobot.greendao.AbstractDaoSession;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import org.greenrobot.greendao.internal.DaoConfig;

public class DaoSession extends AbstractDaoSession {
    private final DaoConfig cCX;
    private final DaoConfig cCY;
    private final DaoConfig cCZ;
    private final FlightRecordInfoEntityDao cDA;
    private final IOConfigOnBoardEntityDao cDB;
    private final IOStatesOnBoardEntityDao cDC;
    private final MissionExecutionRecordEntityDao cDD;
    private final MissionInfoEntityDao cDE;
    private final RtkCommonCoordinateEntityDao cDF;
    private final UserEntityDao cDG;
    private final WaylineEntityDao cDH;
    private final WaypointActionEntityDao cDI;
    private final WaypointEntityDao cDJ;
    private final WaypointMissionEntityDao cDK;
    private final EdgePointEntityDao cDL;
    private final MappingCameraEntityDao cDM;
    private final MappingMissionEntityDao cDN;
    private final MappingWaylineEntityDao cDO;
    private final StripCameraEntityDao cDP;
    private final StripEdgePointEntityDao cDQ;
    private final StripMissionEntityDao cDR;
    private final StripWaylineEntityDao cDS;
    private final DaoConfig cDa;
    private final DaoConfig cDb;
    private final DaoConfig cDc;
    private final DaoConfig cDd;
    private final DaoConfig cDe;
    private final DaoConfig cDf;
    private final DaoConfig cDg;
    private final DaoConfig cDh;
    private final DaoConfig cDi;
    private final DaoConfig cDj;
    private final DaoConfig cDk;
    private final DaoConfig cDl;
    private final DaoConfig cDm;
    private final DaoConfig cDn;
    private final DaoConfig cDo;
    private final DaoConfig cDp;
    private final DaoConfig cDq;
    private final DaoConfig cDr;
    private final DaoConfig cDs;
    private final DaoConfig cDt;
    private final DaoConfig cDu;
    private final DroneInfoEntityDao cDv;
    private final FlightLevelEntityDao cDw;
    private final FlightOverviewEntityDao cDx;
    private final FlightOverviewRangeEntityDao cDy;
    private final FlightRecordEntityDao cDz;

    public DaoSession(Database database0, IdentityScopeType identityScopeType0, Map map0) {
    }

    public MissionExecutionRecordEntityDao VA() {
    }

    public MissionInfoEntityDao VB() {
    }

    public RtkCommonCoordinateEntityDao VC() {
    }

    public UserEntityDao VD() {
    }

    public WaylineEntityDao VE() {
        return this.cDH;
    }

    public WaypointActionEntityDao VF() {
    }

    public WaypointEntityDao VG() {
        return this.cDJ;
    }

    public WaypointMissionEntityDao VH() {
    }

    public EdgePointEntityDao VI() {
    }

    public MappingCameraEntityDao VJ() {
    }

    public MappingMissionEntityDao VK() {
    }

    public MappingWaylineEntityDao VL() {
    }

    public StripCameraEntityDao VM() {
    }

    public StripEdgePointEntityDao VN() {
        return this.cDQ;
    }

    public StripMissionEntityDao VO() {
    }

    public StripWaylineEntityDao VP() {
    }

    public DroneInfoEntityDao Vs() {
    }

    public FlightLevelEntityDao Vt() {
    }

    public FlightOverviewEntityDao Vu() {
        return this.cDx;
    }

    public FlightOverviewRangeEntityDao Vv() {
    }

    public FlightRecordEntityDao Vw() {
    }

    public FlightRecordInfoEntityDao Vx() {
    }

    public IOConfigOnBoardEntityDao Vy() {
    }

    public IOStatesOnBoardEntityDao Vz() {
    }

    public void clear() {
    }
}

