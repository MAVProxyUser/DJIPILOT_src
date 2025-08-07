package dji.thirdparty.afinal.exception;

public class ViewException extends AfinalException {
    private static final long serialVersionUID;
    private String strMsg;

    public ViewException(String s) {
        this.strMsg = null;
        this.strMsg = s;
    }

    @Override
    public void printStackTrace() {
    }
}

