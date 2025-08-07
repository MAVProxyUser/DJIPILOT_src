package com.dji.diagnostic.db.model;

import com.dji.diagnostic.db.entity.DBEntity;
import com.dji.diagnostic.db.entity.TableHmsEntity;

public class TableHmsModel implements DBModel {
    public String alarmId;
    public String bWU;
    public String bWV;
    public String bWY;
    public String bWZ;
    public String faqId;
    public Long id;
    public String moduleId;
    public int statusGroup;
    public int statusLevel;

    @Override  // com.dji.diagnostic.db.model.DBModel
    public DBEntity NU() {
    }

    public TableHmsEntity NW() {
        TableHmsEntity tableHmsEntity0 = new TableHmsEntity();
        tableHmsEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.id);
        tableHmsEntity0.bB(this.moduleId);
        tableHmsEntity0.bC(this.faqId);
        tableHmsEntity0.bF(this.alarmId);
        tableHmsEntity0.bD(this.bWU);
        tableHmsEntity0.bE(this.bWV);
        tableHmsEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(this.statusLevel));
        tableHmsEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(this.statusGroup));
        tableHmsEntity0.bG(this.bWY);
        tableHmsEntity0.bH(this.bWZ);
        return tableHmsEntity0;
    }
}

