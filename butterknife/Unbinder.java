package butterknife;

public interface Unbinder {
    public static final Unbinder EMPTY;

    static {
    }

    void unbind();
}

