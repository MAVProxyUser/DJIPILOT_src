package com.dji.diagnostic.db.model;

import com.dji.diagnostic.db.entity.DBEntity;
import com.dji.diagnostic.db.entity.TableLogRecordEntity;
import com.dji.diagnostic.faq.model.ModuleModel;
import com.dji.diagnostic.log.manager.model.UploadStatus;

public class TableLogRecordModel implements DBModel {
    public long bXa;
    public long bXb;
    public ModuleModel bXe;
    public UploadStatus bXf;
    public int fileSize;
    public Long id;
    public boolean isControlFlight;
    public String logName;
    public String logPath;
    public String trackNum;

    @Override  // com.dji.diagnostic.db.model.DBModel
    public DBEntity NU() {
    }

    public TableLogRecordEntity NX() {
    }
}

