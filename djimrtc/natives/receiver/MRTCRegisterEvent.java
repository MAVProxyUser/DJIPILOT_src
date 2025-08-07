package djimrtc.natives.receiver;

public class MRTCRegisterEvent {
    private int errCode;
    private int status;

    public int getErrCode() {
        return this.errCode;
    }

    public int getStatus() {
        return this.status;
    }

    public void setErrCode(int v) {
        this.errCode = v;
    }

    public void setStatus(int v) {
    }

    @Override
    public String toString() {
    }
}

