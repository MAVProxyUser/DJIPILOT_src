package dji.pilot.flyforbid.flyrecord;

import dji.midware.util.BytesUtil;

public class FlySafeRecordUnlockAction {
    public int krZ;
    public long lxx;

    public FlySafeRecordUnlockAction(long v, boolean z) {
    }

    public byte[] getBytes() {
        byte[] arr_b = new byte[5];
        System.arraycopy(BytesUtil.getBytes(((int)this.lxx)), 0, arr_b, 0, 4);
        arr_b[4] = (byte)this.krZ;
        return arr_b;
    }
}

