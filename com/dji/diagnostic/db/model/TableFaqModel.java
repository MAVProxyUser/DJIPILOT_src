package com.dji.diagnostic.db.model;

import com.dji.diagnostic.db.entity.DBEntity;
import com.dji.diagnostic.db.entity.TableFaqEntity;

public class TableFaqModel implements DBModel {
    public String action;
    public Integer bWS;
    public String bWU;
    public String bWV;
    public String faqId;
    public Long id;
    public String moduleId;
    public int weight;

    @Override  // com.dji.diagnostic.db.model.DBModel
    public DBEntity NU() {
    }

    public TableFaqEntity NV() {
    }
}

