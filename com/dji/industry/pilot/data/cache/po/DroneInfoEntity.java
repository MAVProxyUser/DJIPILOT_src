package com.dji.industry.pilot.data.cache.po;

import com.dji.industry.pilot.data.cache.converter.WaypointDroneType;
import com.dji.industry.pilot.data.model.DroneHeightModel;
import com.dji.industry.pilot.data.model.DroneInfoModel;
import com.dji.industry.pilot.data.model.Model;
import java.util.List;

public class DroneInfoEntity implements DBEntity {
    private WaypointDroneType cHK;
    private Boolean cHL;
    private DroneHeightModel cHM;
    private List cameras;
    private Long id;

    public DroneInfoEntity() {
    }

    public DroneInfoEntity(Long long0, WaypointDroneType waypointDroneType0, Boolean boolean0, List list0, DroneHeightModel droneHeightModel0) {
    }

    public void Illllllllllllllllllllllllll(List list0) {
    }

    public Long Ny() {
        return this.id;
    }

    @Override  // com.dji.industry.pilot.data.cache.po.DBEntity
    public Model VT() {
    }

    public DroneInfoModel VU() {
        DroneInfoModel droneInfoModel0 = new DroneInfoModel();
        droneInfoModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.id);
        droneInfoModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cHK);
        droneInfoModel0.aJ(this.cHL.booleanValue());
        droneInfoModel0.Illlllllllllll(this.cameras);
        droneInfoModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cHM);
        return droneInfoModel0;
    }

    public WaypointDroneType VV() {
    }

    public Boolean VW() {
    }

    public DroneHeightModel VX() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointDroneType waypointDroneType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneHeightModel droneHeightModel0) {
    }

    public List getCameras() {
    }
}

