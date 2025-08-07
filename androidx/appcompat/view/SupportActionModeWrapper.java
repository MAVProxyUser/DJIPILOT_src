package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode.Callback;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuWrapperFactory;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenu;
import java.util.ArrayList;

public class SupportActionModeWrapper extends ActionMode {
    public static class CallbackWrapper implements Callback {
        final ActionMode.Callback fI;
        final ArrayList fJ;
        final SimpleArrayMap fK;
        final Context mContext;

        public CallbackWrapper(Context context0, ActionMode.Callback actionMode$Callback0) {
        }

        private Menu Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
            Menu menu1 = (Menu)this.fK.get(menu0);
            if(menu1 == null) {
                menu1 = MenuWrapperFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, ((SupportMenu)menu0));
                this.fK.put(menu0, menu1);
            }
            return menu1;
        }

        public ActionMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.appcompat.view.ActionMode actionMode0) {
            int v = this.fJ.size();
            for(int v1 = 0; v1 < v; ++v1) {
                ActionMode actionMode1 = (SupportActionModeWrapper)this.fJ.get(v1);
                if(actionMode1 != null && actionMode1.fH == actionMode0) {
                    return actionMode1;
                }
            }
            ActionMode actionMode2 = new SupportActionModeWrapper(this.mContext, actionMode0);
            this.fJ.add(actionMode2);
            return actionMode2;
        }

        @Override  // androidx.appcompat.view.ActionMode$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.appcompat.view.ActionMode actionMode0, Menu menu0) {
        }

        @Override  // androidx.appcompat.view.ActionMode$Callback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.appcompat.view.ActionMode actionMode0) {
        }

        @Override  // androidx.appcompat.view.ActionMode$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.appcompat.view.ActionMode actionMode0, Menu menu0) {
            ActionMode actionMode1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionMode0);
            Menu menu1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(menu0);
            return this.fI.onCreateActionMode(actionMode1, menu1);
        }

        @Override  // androidx.appcompat.view.ActionMode$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.appcompat.view.ActionMode actionMode0, MenuItem menuItem0) {
        }
    }

    final androidx.appcompat.view.ActionMode fH;
    final Context mContext;

    public SupportActionModeWrapper(Context context0, androidx.appcompat.view.ActionMode actionMode0) {
    }

    @Override  // android.view.ActionMode
    public void finish() {
    }

    @Override  // android.view.ActionMode
    public View getCustomView() {
    }

    @Override  // android.view.ActionMode
    public Menu getMenu() {
    }

    @Override  // android.view.ActionMode
    public MenuInflater getMenuInflater() {
    }

    @Override  // android.view.ActionMode
    public CharSequence getSubtitle() {
    }

    @Override  // android.view.ActionMode
    public Object getTag() {
    }

    @Override  // android.view.ActionMode
    public CharSequence getTitle() {
    }

    @Override  // android.view.ActionMode
    public boolean getTitleOptionalHint() {
    }

    @Override  // android.view.ActionMode
    public void invalidate() {
    }

    @Override  // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.fH.isTitleOptional();
    }

    @Override  // android.view.ActionMode
    public void setCustomView(View view0) {
    }

    @Override  // android.view.ActionMode
    public void setSubtitle(int v) {
    }

    @Override  // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence0) {
    }

    @Override  // android.view.ActionMode
    public void setTag(Object object0) {
    }

    @Override  // android.view.ActionMode
    public void setTitle(int v) {
    }

    @Override  // android.view.ActionMode
    public void setTitle(CharSequence charSequence0) {
    }

    @Override  // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
    }
}

