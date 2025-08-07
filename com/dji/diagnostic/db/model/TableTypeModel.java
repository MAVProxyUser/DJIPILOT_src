package com.dji.diagnostic.db.model;

import com.dji.diagnostic.db.entity.DBEntity;
import com.dji.diagnostic.db.entity.TableTypeEntity;

public class TableTypeModel implements DBModel {
    public Integer bWS;
    public String bXc;
    public Long id;

    @Override  // com.dji.diagnostic.db.model.DBModel
    public DBEntity NU() {
        return this.NZ();
    }

    public TableTypeEntity NZ() {
    }
}

