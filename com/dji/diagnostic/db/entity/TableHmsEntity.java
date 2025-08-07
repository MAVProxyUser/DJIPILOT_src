package com.dji.diagnostic.db.entity;

import com.dji.diagnostic.db.model.DBModel;
import com.dji.diagnostic.db.model.TableHmsModel;

public class TableHmsEntity implements DBEntity {
    private String alarmId;
    private String bWU;
    private String bWV;
    private Integer bWW;
    private Integer bWX;
    private String bWY;
    private String bWZ;
    private String faqId;
    private Long id;
    private String moduleId;

    public TableHmsEntity() {
    }

    public TableHmsEntity(Long long0, String s, String s1, String s2, String s3, String s4, Integer integer0, Integer integer1, String s5, String s6) {
    }

    public String NA() {
    }

    public String NC() {
    }

    public String ND() {
    }

    public String NF() {
    }

    public Integer NG() {
    }

    public Integer NH() {
    }

    public String NI() {
    }

    public String NJ() {
    }

    public TableHmsModel NK() {
        TableHmsModel tableHmsModel0 = new TableHmsModel();
        tableHmsModel0.id = this.id;
        tableHmsModel0.moduleId = this.moduleId;
        tableHmsModel0.faqId = this.faqId;
        tableHmsModel0.alarmId = this.alarmId;
        tableHmsModel0.bWU = this.bWU;
        tableHmsModel0.bWV = this.bWV;
        tableHmsModel0.statusLevel = (int)this.bWW;
        tableHmsModel0.statusGroup = (int)this.bWX;
        tableHmsModel0.bWY = this.bWY;
        tableHmsModel0.bWZ = this.bWZ;
        return tableHmsModel0;
    }

    @Override  // com.dji.diagnostic.db.entity.DBEntity
    public DBModel Nx() {
        return this.NK();
    }

    public Long Ny() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0) {
        this.bWW = integer0;
    }

    public void bB(String s) {
    }

    public void bC(String s) {
    }

    public void bD(String s) {
        this.bWU = s;
    }

    public void bE(String s) {
        this.bWV = s;
    }

    public void bF(String s) {
    }

    public void bG(String s) {
        this.bWY = s;
    }

    public void bH(String s) {
    }

    public String getModuleId() {
    }
}

