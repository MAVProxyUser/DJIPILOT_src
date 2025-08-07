package dji.internal.logics.realname;

import java.io.Serializable;

public class BindingStateResponse implements Serializable {
    private String mobile;
    private int status;

    public String getMobileNum() {
        return this.mobile;
    }

    public int getStatus() {
    }
}

