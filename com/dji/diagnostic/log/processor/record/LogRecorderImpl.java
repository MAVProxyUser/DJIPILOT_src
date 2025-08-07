package com.dji.diagnostic.log.processor.record;

import com.dji.diagnostic.db.DataBaseProxy;
import com.dji.diagnostic.db.model.TableLogRecordModel;
import com.dji.diagnostic.faq.model.ModuleModel;
import com.dji.diagnostic.log.manager.model.LogRecord;
import com.dji.diagnostic.log.manager.model.UploadStatus;
import java.util.ArrayList;
import java.util.List;

public class LogRecorderImpl implements LogRecorder {
    private DataBaseProxy bVT;

    public LogRecorderImpl(DataBaseProxy dataBaseProxy0) {
    }

    @Override  // com.dji.diagnostic.log.processor.record.LogRecorder
    public void Illlllllllllllllll(String s, String s1) {
    }

    @Override  // com.dji.diagnostic.log.processor.record.LogRecorder
    public List OA() {
    }

    @Override  // com.dji.diagnostic.log.processor.record.LogRecorder
    public List OB() {
        List list0 = new ArrayList();
        List list1 = this.bVT.M(false);
        if(list1 == null) {
            return list0;
        }
        for(Object object0: list1) {
            TableLogRecordModel tableLogRecordModel0 = (TableLogRecordModel)object0;
            if(!tableLogRecordModel0.bXf.equals(UploadStatus.UPLOAD_SUCCESS)) {
                continue;
            }
            LogRecord logRecord0 = new LogRecord();
            logRecord0.logName = tableLogRecordModel0.logName;
            logRecord0.logPath = tableLogRecordModel0.logPath;
            logRecord0.bXe = ModuleModel.find(tableLogRecordModel0.bXe.getModuleId());
            logRecord0.bXb = tableLogRecordModel0.bXb;
            logRecord0.fileSize = tableLogRecordModel0.fileSize;
            logRecord0.trackNum = tableLogRecordModel0.trackNum;
            logRecord0.isControlFlight = tableLogRecordModel0.isControlFlight;
            list0.add(logRecord0);
        }
        return list0;
    }

    @Override  // com.dji.diagnostic.log.processor.record.LogRecorder
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord logRecord0) {
        this.bVT.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logRecord0);
    }

    @Override  // com.dji.diagnostic.log.processor.record.LogRecorder
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, UploadStatus uploadStatus0) {
    }

    @Override  // com.dji.diagnostic.log.processor.record.LogRecorder
    public void bT(String s) {
    }

    @Override  // com.dji.diagnostic.log.processor.record.LogRecorder
    public void bU(String s) {
    }

    private boolean cb(String s) {
    }

    private boolean deleteFile(String s) {
    }
}

