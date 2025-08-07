package dji.thirdparty.afinal.annotation.view;

import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemLongClickListener;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import dji.thirdparty.afinal.exception.ViewException;
import java.lang.reflect.Method;

public class EventListener implements View.OnClickListener, View.OnLongClickListener, AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener, AdapterView.OnItemSelectedListener {
    private String clickMethod;
    private Object handler;
    private String itemClickMethod;
    private String itemLongClickMehtod;
    private String itemSelectMethod;
    private String longClickMethod;
    private String nothingSelectedMethod;

    public EventListener(Object object0) {
    }

    public EventListener click(String s) {
    }

    private static Object invokeClickMethod(Object object0, String s, Object[] arr_object) {
    }

    private static Object invokeItemClickMethod(Object object0, String s, Object[] arr_object) {
        if(object0 == null) {
            return null;
        }
        try {
            Method method0 = object0.getClass().getDeclaredMethod(s, AdapterView.class, View.class, Integer.TYPE, Long.TYPE);
            if(method0 != null) {
                return method0.invoke(object0, arr_object);
            }
            throw new ViewException("no such method:" + s);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return null;
        }
    }

    private static boolean invokeItemLongClickMethod(Object object0, String s, Object[] arr_object) {
        if(object0 != null) {
            try {
                Method method0 = object0.getClass().getDeclaredMethod(s, AdapterView.class, View.class, Integer.TYPE, Long.TYPE);
                if(method0 != null) {
                    Object object1 = method0.invoke(object0, arr_object);
                    return object1 == null ? false : Boolean.valueOf(object1.toString()).booleanValue();
                }
                throw new ViewException("no such method:" + s);
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
                return false;
            }
        }
        throw new ViewException("invokeItemLongClickMethod: handler is null :");
    }

    private static Object invokeItemSelectMethod(Object object0, String s, Object[] arr_object) {
    }

    private static boolean invokeLongClickMethod(Object object0, String s, Object[] arr_object) {
        if(object0 == null) {
            return false;
        }
        try {
            Method method0 = object0.getClass().getDeclaredMethod(s, View.class);
            if(method0 != null) {
                Object object1 = method0.invoke(object0, arr_object);
                return object1 == null ? false : Boolean.valueOf(object1.toString()).booleanValue();
            }
            throw new ViewException("no such method:" + s);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return false;
        }
    }

    private static Object invokeNoSelectMethod(Object object0, String s, Object[] arr_object) {
    }

    public EventListener itemClick(String s) {
    }

    public EventListener itemLongClick(String s) {
    }

    public EventListener longClick(String s) {
    }

    public EventListener noSelect(String s) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
    }

    @Override  // android.widget.AdapterView$OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView0, View view0, int v, long v1) {
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
    }

    @Override  // android.view.View$OnLongClickListener
    public boolean onLongClick(View view0) {
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView0) {
    }

    public EventListener select(String s) {
    }
}

