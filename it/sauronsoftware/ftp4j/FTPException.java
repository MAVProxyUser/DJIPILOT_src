package it.sauronsoftware.ftp4j;

public class FTPException extends Exception {
    private int code;
    private String message;
    private static final long serialVersionUID;

    public FTPException(int v) {
        this.code = v;
    }

    public FTPException(int v, String s) {
    }

    public FTPException(FTPReply fTPReply0) {
    }

    public int getCode() {
    }

    @Override
    public String getMessage() {
    }

    @Override
    public String toString() {
    }
}

