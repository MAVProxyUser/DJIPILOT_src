package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.Iterator;
import java.util.Map;

abstract class BaseMenuWrapper extends BaseWrapper {
    private Map hB;
    private Map hC;
    final Context mContext;

    BaseMenuWrapper(Context context0, Object object0) {
        super(object0);
        this.mContext = context0;
    }

    final void Kkkkkkkkkkkkk(int v) {
    }

    final void Kkkkkkkkkkkkkk(int v) {
        Map map0 = this.hB;
        if(map0 == null) {
            return;
        }
        Iterator iterator0 = map0.keySet().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(v != ((MenuItem)object0).getGroupId()) {
                continue;
            }
            iterator0.remove();
        }
    }

    final void Ssssssss() {
    }

    final MenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    final SubMenu Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubMenu subMenu0) {
    }
}

