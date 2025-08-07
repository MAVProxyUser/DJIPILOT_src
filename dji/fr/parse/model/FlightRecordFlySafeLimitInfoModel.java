package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import java.util.List;

public class FlightRecordFlySafeLimitInfoModel extends DataBase {
    public FlightRecordFlySafeLimitInfoModel(boolean z) {
    }

    public int cTU() {
    }

    public int cTV() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public int cTW() {
        return (int)(((Integer)this.get(2, 1, Integer.class)));
    }

    public int cTX() {
        return (((int)(((Integer)this.get(3, 1, Integer.class)))) & 0xF0) >> 4;
    }

    public int cTY() {
    }

    public int cTZ() {
    }

    public List cUa() {
    }

    public int cUb() {
    }

    public List cUc() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private String fi(List list0) {
        if(list0 != null && !list0.isEmpty()) {
            StringBuffer stringBuffer0 = new StringBuffer("[");
            for(Object object0: list0) {
                stringBuffer0.append(object0.toString());
                stringBuffer0.append(",");
            }
            stringBuffer0.setCharAt(stringBuffer0.length() - 1, ']');
            return stringBuffer0.toString();
        }
        return "[]";
    }

    @Override
    public String toString() {
    }
}

