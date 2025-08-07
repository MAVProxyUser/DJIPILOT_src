package androidx.core.widget;

import android.os.Build.VERSION;
import android.view.View;
import android.widget.ListView;

public final class ListViewCompat {
    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListView listView0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListView listView0, int v) {
        if(Build.VERSION.SDK_INT >= 19) {
            listView0.scrollListBy(v);
            return;
        }
        int v1 = listView0.getFirstVisiblePosition();
        if(v1 == -1) {
            return;
        }
        View view0 = listView0.getChildAt(0);
        if(view0 == null) {
            return;
        }
        listView0.setSelectionFromTop(v1, view0.getTop() - v);
    }
}

