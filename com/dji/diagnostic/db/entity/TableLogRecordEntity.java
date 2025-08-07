package com.dji.diagnostic.db.entity;

import com.dji.diagnostic.db.model.DBModel;
import com.dji.diagnostic.db.model.TableLogRecordModel;

public class TableLogRecordEntity implements DBEntity {
    private long bXa;
    private long bXb;
    private int fileSize;
    private Long id;
    private boolean isControlFlight;
    private String logName;
    private String logPath;
    private String moduleId;
    private int status;
    private String trackNum;

    public TableLogRecordEntity() {
    }

    public TableLogRecordEntity(Long long0, String s, String s1, String s2, long v, long v1, int v2, int v3, String s3, boolean z) {
    }

    public void Kkkkk(long v) {
    }

    public void Kkkkkk(long v) {
    }

    public void N(boolean z) {
    }

    public long NL() {
    }

    public long NM() {
    }

    public String NN() {
        return this.trackNum;
    }

    public boolean NO() {
    }

    public TableLogRecordModel NP() {
    }

    @Override  // com.dji.diagnostic.db.entity.DBEntity
    public DBModel Nx() {
    }

    public Long Ny() {
        return this.id;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void bB(String s) {
    }

    public void bI(String s) {
        this.logName = s;
    }

    public void bJ(String s) {
        this.logPath = s;
    }

    public void bK(String s) {
    }

    public void fe(int v) {
    }

    public int getFileSize() {
    }

    public String getLogName() {
    }

    public String getLogPath() {
    }

    public String getModuleId() {
    }

    public int getStatus() {
    }

    public void setStatus(int v) {
        this.status = v;
    }
}

