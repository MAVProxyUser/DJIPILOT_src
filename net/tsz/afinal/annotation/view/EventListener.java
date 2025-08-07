package net.tsz.afinal.annotation.view;

import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemLongClickListener;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;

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

    public EventListener EA(String s) {
        this.itemLongClickMehtod = s;
        return this;
    }

    public EventListener EB(String s) {
    }

    public EventListener EC(String s) {
        this.itemSelectMethod = s;
        return this;
    }

    public EventListener ED(String s) {
    }

    public EventListener Ey(String s) {
    }

    public EventListener Ez(String s) {
    }

    private static Object invokeClickMethod(Object object0, String s, Object[] arr_object) {
    }

    private static Object invokeItemClickMethod(Object object0, String s, Object[] arr_object) {
    }

    private static boolean invokeItemLongClickMethod(Object object0, String s, Object[] arr_object) {
    }

    private static Object invokeItemSelectMethod(Object object0, String s, Object[] arr_object) {
    }

    private static boolean invokeLongClickMethod(Object object0, String s, Object[] arr_object) {
    }

    private static Object invokeNoSelectMethod(Object object0, String s, Object[] arr_object) {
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
        EventListener.invokeItemSelectMethod(this.handler, this.itemSelectMethod, new Object[]{adapterView0, view0, v, v1});
    }

    @Override  // android.view.View$OnLongClickListener
    public boolean onLongClick(View view0) {
        return EventListener.invokeLongClickMethod(this.handler, this.longClickMethod, new Object[]{view0});
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView0) {
    }
}

