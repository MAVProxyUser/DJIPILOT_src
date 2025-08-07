package net.tsz.afinal.exception;

public class ViewException extends AfinalException {
    private static final long serialVersionUID;
    private String strMsg;

    public ViewException(String s) {
    }

    @Override
    public void printStackTrace() {
        if(this.strMsg != null) {
            System.err.println(this.strMsg);
        }
        super.printStackTrace();
    }
}

