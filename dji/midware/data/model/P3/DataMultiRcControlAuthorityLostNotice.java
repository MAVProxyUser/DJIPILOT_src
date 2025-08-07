package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdOnBoardSDK.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.manager.P3.DataBase;
import java.util.ArrayList;
import java.util.Arrays;

public class DataMultiRcControlAuthorityLostNotice extends DataBase {
    public class MultiRcLostNotice {
        private ArrayList dnA;
        private RCModeChannel kxF;
        final DataMultiRcControlAuthorityLostNotice kxG;

        public MultiRcLostNotice(DataMultiRcControlAuthorityLostNotice dataMultiRcControlAuthorityLostNotice0, RCModeChannel dataGetPushMultiRcAuthOwnerStatus$RCModeChannel0, ArrayList arrayList0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCModeChannel dataGetPushMultiRcAuthOwnerStatus$RCModeChannel0) {
        }

        public RCModeChannel dve() {
        }

        public ArrayList getDevices() {
        }
    }

    static class SingletonHolder {
        private static final DataMultiRcControlAuthorityLostNotice kxH;

        static {
        }

        static DataMultiRcControlAuthorityLostNotice dvf() {
        }
    }

    private DataMultiRcControlAuthorityLostNotice() {
    }

    DataMultiRcControlAuthorityLostNotice(dji.midware.data.model.P3.DataMultiRcControlAuthorityLostNotice.1 dataMultiRcControlAuthorityLostNotice$10) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public RCModeChannel dva() {
    }

    public int dvb() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public ArrayList dvc() {
    }

    public MultiRcLostNotice dvd() {
    }

    public static DataMultiRcControlAuthorityLostNotice getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        if(this.pack.cmdSet == CmdSet.OnboardSDK.value() && this.pack.cmdId == CmdIdType.MultiRcControlAuthoritySurpassNotice.value()) {
            this.start();
            return true;
        }
        return Arrays.equals(this._recData, arr_b) ^ 1;
    }

    public void start() {
    }

    class dji.midware.data.model.P3.DataMultiRcControlAuthorityLostNotice.1 {
    }

}

