package com.dji.industry.pilot.data.model;

import java.io.Serializable;

public class LogUploadResultModel implements Serializable {
    public boolean isControlFlight;
    public String logName;
    public String logPath;
    public String moduleName;
    public String trackNum;
    public long uploadTime;

}

