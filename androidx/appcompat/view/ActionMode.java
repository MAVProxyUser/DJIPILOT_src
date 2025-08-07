package androidx.appcompat.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

public abstract class ActionMode {
    public interface Callback {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMode arg1, Menu arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMode arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMode arg1, Menu arg2);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMode arg1, MenuItem arg2);
    }

    private Object dH;
    private boolean fC;

    public boolean OO00000000() {
        return true;
    }

    public abstract void finish();

    public abstract View getCustomView();

    public abstract Menu getMenu();

    public abstract MenuInflater getMenuInflater();

    public abstract CharSequence getSubtitle();

    public Object getTag() {
    }

    public abstract CharSequence getTitle();

    public boolean getTitleOptionalHint() {
        return this.fC;
    }

    public abstract void invalidate();

    public boolean isTitleOptional() {
    }

    public abstract void setCustomView(View arg1);

    public abstract void setSubtitle(int arg1);

    public abstract void setSubtitle(CharSequence arg1);

    public void setTag(Object object0) {
    }

    public abstract void setTitle(int arg1);

    public abstract void setTitle(CharSequence arg1);

    public void setTitleOptionalHint(boolean z) {
    }
}

