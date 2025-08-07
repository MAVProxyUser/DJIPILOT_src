package androidx.core.internal.view;

import android.view.Menu;

public interface SupportMenu extends Menu {
    public static final int SUPPORTED_MODIFIERS_MASK;
    public static final int Tb;
    public static final int Tc;
    public static final int Td;
    public static final int Te;
    public static final int Tf;

    @Override  // android.view.Menu
    void setGroupDividerEnabled(boolean arg1);
}

