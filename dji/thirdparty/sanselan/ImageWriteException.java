package dji.thirdparty.sanselan;

public class ImageWriteException extends SanselanException {
    static final long serialVersionUID;

    public ImageWriteException(String s) {
        super(s);
    }

    public ImageWriteException(String s, Exception exception0) {
        super(s, exception0);
    }
}

