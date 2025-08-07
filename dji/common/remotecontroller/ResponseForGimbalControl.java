package dji.common.remotecontroller;

public class ResponseForGimbalControl {
    private boolean isAgree;
    private int requesterId;

    public ResponseForGimbalControl(int v, boolean z) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            return this.requesterId != ((ResponseForGimbalControl)object0).requesterId ? false : this.isAgree == ((ResponseForGimbalControl)object0).isAgree;
        }
        return false;
    }

    public int getRequesterId() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isAgree() {
    }
}

