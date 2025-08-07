package net.tsz.afinal;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import java.lang.reflect.Field;
import net.tsz.afinal.annotation.view.Select;
import net.tsz.afinal.annotation.view.ViewInject;

public class FinalActivity extends Activity {
    public static void Kkkkk(Activity activity0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, View view0) {
        Field[] arr_field = object0.getClass().getDeclaredFields();
        if(arr_field != null && arr_field.length > 0) {
            for(int v = 0; v < arr_field.length; ++v) {
                Field field0 = arr_field[v];
                ViewInject viewInject0 = (ViewInject)field0.getAnnotation(ViewInject.class);
                if(viewInject0 != null) {
                    int v1 = viewInject0.id();
                    try {
                        field0.setAccessible(true);
                        field0.set(object0, view0.findViewById(v1));
                    }
                    catch(Exception exception0) {
                        exception0.printStackTrace();
                    }
                    String s = viewInject0.click();
                    if(!TextUtils.isEmpty(s)) {
                        FinalActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, field0, s);
                    }
                    String s1 = viewInject0.longClick();
                    if(!TextUtils.isEmpty(s1)) {
                        FinalActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, field0, s1);
                    }
                    String s2 = viewInject0.itemClick();
                    if(!TextUtils.isEmpty(s2)) {
                        FinalActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, field0, s2);
                    }
                    String s3 = viewInject0.itemLongClick();
                    if(!TextUtils.isEmpty(s3)) {
                        FinalActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, field0, s3);
                    }
                    Select select0 = viewInject0.select();
                    if(!TextUtils.isEmpty(select0.selected())) {
                        FinalActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, field0, select0.selected(), select0.noSelected());
                    }
                }
            }
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Field field0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Field field0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Field field0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Field field0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Field field0, String s, String s1) {
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    public void setContentView(int v) {
    }

    @Override  // android.app.Activity
    public void setContentView(View view0) {
    }

    @Override  // android.app.Activity
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }
}

