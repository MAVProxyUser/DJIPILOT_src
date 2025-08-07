package com.dji.diagnostic.db.model;

import com.dji.diagnostic.db.entity.DBEntity;
import com.dji.diagnostic.db.entity.TableVersionEntity;

public class TableVersionModel implements DBModel {
    public Long bXd;
    public Long id;
    public Integer version;

    @Override  // com.dji.diagnostic.db.model.DBModel
    public DBEntity NU() {
    }

    public TableVersionEntity Oa() {
    }
}

