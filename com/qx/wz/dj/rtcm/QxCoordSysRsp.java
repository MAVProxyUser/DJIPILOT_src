package com.qx.wz.dj.rtcm;

import java.util.List;

public class QxCoordSysRsp {
    private int coordSysCurrent;
    private List qxCoordSysList;

    public int getCoordSysCurrent() {
        return this.coordSysCurrent;
    }

    public List getQxCoordSysList() {
    }

    public void setCoordSysCurrent(int v) {
        this.coordSysCurrent = v;
    }

    public void setQxCoordSysList(List list0) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("coordSysCurrent:");
        stringBuilder0.append(this.coordSysCurrent);
        stringBuilder0.append(" [");
        if(this.qxCoordSysList != null && this.qxCoordSysList.size() > 0) {
            for(Object object0: this.qxCoordSysList) {
                stringBuilder0.append("{");
                if(((QxCoordSys)object0) != null) {
                    stringBuilder0.append("jebdyn.dexdec.irsb.Object_d2b669f3@653780ff");
                }
                stringBuilder0.append("},");
            }
        }
        stringBuilder0.append("]");
        return super.toString();
    }
}

