package com.dji.diagnostic.db.entity;

import com.dji.diagnostic.db.model.DBModel;
import com.dji.diagnostic.db.model.TableVersionModel;

public class TableVersionEntity implements DBEntity {
    private Long bXd;
    private Long id;
    private Integer version;

    public TableVersionEntity() {
    }

    public TableVersionEntity(Long long0, Integer integer0, Long long1) {
        this.id = long0;
        this.version = integer0;
        this.bXd = long1;
    }

    public Long NS() {
    }

    public TableVersionModel NT() {
    }

    @Override  // com.dji.diagnostic.db.entity.DBEntity
    public DBModel Nx() {
    }

    public Long Ny() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public Integer getVersion() {
        return this.version;
    }

    public void setVersion(Integer integer0) {
    }
}

