package com.dji.diagnostic.db.model;

import com.dji.diagnostic.db.entity.DBEntity;
import com.dji.diagnostic.db.entity.TableModuleEntity;

public class TableModuleModel implements DBModel {
    public Integer bWS;
    public Integer bWT;
    public Long id;
    public String moduleId;

    @Override  // com.dji.diagnostic.db.model.DBModel
    public DBEntity NU() {
    }

    public TableModuleEntity NY() {
    }
}

