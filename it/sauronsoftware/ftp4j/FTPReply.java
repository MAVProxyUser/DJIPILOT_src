package it.sauronsoftware.ftp4j;

public class FTPReply {
    private int code;
    private String[] nuL;

    FTPReply(int v, String[] arr_s) {
    }

    public boolean enI() {
        int v = this.code - 200;
        return v >= 0 && v < 100;
    }

    public int getCode() {
        return this.code;
    }

    public String[] getMessages() {
        return this.nuL;
    }

    @Override
    public String toString() {
    }
}

