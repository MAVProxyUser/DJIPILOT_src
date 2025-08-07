package com.dji.diagnostic.db.entity;

import com.dji.diagnostic.db.model.DBModel;
import com.dji.diagnostic.db.model.TableFaqModel;

public class TableFaqEntity implements DBEntity {
    private String action;
    private Integer bWS;
    private Integer bWT;
    private String bWU;
    private String bWV;
    private String faqId;
    private Long id;
    private String moduleId;

    public TableFaqEntity() {
    }

    public TableFaqEntity(Long long0, Integer integer0, String s, String s1, Integer integer1, String s2, String s3, String s4) {
    }

    public String NA() {
    }

    public Integer NB() {
    }

    public String NC() {
    }

    public String ND() {
        return this.bWV;
    }

    public TableFaqModel NE() {
    }

    @Override  // com.dji.diagnostic.db.entity.DBEntity
    public DBModel Nx() {
    }

    public Long Ny() {
    }

    public Integer Nz() {
        return this.bWS;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0) {
    }

    public void bB(String s) {
    }

    public void bC(String s) {
        this.faqId = s;
    }

    public void bD(String s) {
        this.bWU = s;
    }

    public void bE(String s) {
    }

    public String getAction() {
        return this.action;
    }

    public String getModuleId() {
        return this.moduleId;
    }

    public void setAction(String s) {
    }
}

