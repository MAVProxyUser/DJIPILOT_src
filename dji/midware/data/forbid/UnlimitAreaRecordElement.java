package dji.midware.data.forbid;

import dji.midware.data.forbid.model.IFlyfrbInfoDbTable;

public class UnlimitAreaRecordElement implements IFlyfrbInfoDbTable {
    public int area_id;
    public long begin_at;
    public long end_at;
    public String flycsn;
    public int id;
    public boolean is_offline_unlocked;
    public String user_id;

    public UnlimitAreaRecordElement() {
    }

    public UnlimitAreaRecordElement(int v, long v1, long v2, String s, String s1, boolean z) {
    }
}

