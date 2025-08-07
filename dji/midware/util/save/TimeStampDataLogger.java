package dji.midware.util.save;

import java.util.List;

public class TimeStampDataLogger implements TimeStampSavingListener {
    private static final String TAG;
    private static final String lsg;
    private static final String lsh;

    @Override  // dji.midware.util.save.TimeStampSavingManager$TimeStampSavingListener
    public void gb(List list0) {
        StringBuffer stringBuffer0 = new StringBuffer();
        int v = 1;
        int v1 = 0;
        while(true) {
            int v2 = v;
            int v3 = 1;
            for(Object object0: list0) {
                TimeStampSaverData timeStampSaver$TimeStampSaverData0 = (TimeStampSaverData)object0;
                if(v1 < timeStampSaver$TimeStampSaverData0.lsl.length) {
                    Long long0 = timeStampSaver$TimeStampSaverData0.lsl[v1];
                    if(long0 == null) {
                        stringBuffer0.append("                ");
                        stringBuffer0.append("\t");
                    }
                    else {
                        if(v2 != 0) {
                            for(Object object1: list0) {
                                stringBuffer0.append(((TimeStampSaverData)object1).lsi.name());
                                stringBuffer0.append("\t");
                                stringBuffer0.append("             ");
                                stringBuffer0.append("|\t");
                            }
                            stringBuffer0.append("\n");
                            for(Object object2: list0) {
                                TimeStampSaverData timeStampSaver$TimeStampSaverData1 = (TimeStampSaverData)object2;
                                stringBuffer0.append("key             ");
                                stringBuffer0.append("\t");
                                stringBuffer0.append("time         ");
                                stringBuffer0.append("\t");
                            }
                            stringBuffer0.append("\n");
                            v2 = 0;
                        }
                        stringBuffer0.append(Long.toHexString(long0.longValue()));
                        stringBuffer0.append("\t");
                        v3 = 0;
                    }
                }
                else {
                    stringBuffer0.append("                ");
                    stringBuffer0.append("\t");
                }
                if(v1 < timeStampSaver$TimeStampSaverData0.lsm.length) {
                    Long long1 = timeStampSaver$TimeStampSaverData0.lsm[v1];
                    if(long1 != null) {
                        stringBuffer0.append(long1);
                        stringBuffer0.append("\t");
                        v3 = 0;
                        continue;
                    }
                    stringBuffer0.append("             ");
                    stringBuffer0.append("\t");
                    continue;
                }
                stringBuffer0.append("             ");
                stringBuffer0.append("\t");
            }
            if(v3 != 0) {
                break;
            }
            stringBuffer0.append("\n");
            ++v1;
            v = v2;
        }
        this.log2File(stringBuffer0.toString());
    }

    private void log2File(String s) {
    }
}

