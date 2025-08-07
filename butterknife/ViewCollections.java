package butterknife;

import android.util.Property;
import android.view.View;
import java.util.List;

public final class ViewCollections {
    public static void run(View view0, Action action0) {
    }

    public static void run(View view0, Action[] arr_action) {
    }

    public static void run(List list0, Action action0) {
    }

    public static void run(List list0, Action[] arr_action) {
    }

    public static void run(View[] arr_view, Action action0) {
    }

    public static void run(View[] arr_view, Action[] arr_action) {
    }

    public static void set(View view0, Property property0, Object object0) {
    }

    public static void set(View view0, Setter setter0, Object object0) {
    }

    public static void set(List list0, Property property0, Object object0) {
    }

    public static void set(List list0, Setter setter0, Object object0) {
    }

    public static void set(View[] arr_view, Property property0, Object object0) {
    }

    public static void set(View[] arr_view, Setter setter0, Object object0) {
        for(int v = 0; v < arr_view.length; ++v) {
            setter0.set(arr_view[v], object0, v);
        }
    }
}

