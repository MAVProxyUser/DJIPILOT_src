package com.amap.api.services.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ci {
    private cl a;
    private SQLiteDatabase b;
    private ch c;
    private static Map d;

    static {
    }

    public ci(Context context0, ch ch0) {
    }

    private ContentValues a(Object object0, cj cj0) {
    }

    private SQLiteDatabase a(boolean z) {
    }

    public static ch a(Class class0) throws IllegalAccessException, InstantiationException {
        ch ch0;
        Class class1 = ci.class;
        synchronized(class1) {
            if(ci.d.get(class0) == null) {
                ci.d.put(class0, class0.newInstance());
            }
            ch0 = (ch)ci.d.get(class0);
        }
        return ch0;
    }

    private Object a(Cursor cursor0, Class class0, cj cj0) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
    }

    private String a(cj cj0) {
    }

    public static String a(Map map0) {
    }

    private void a(SQLiteDatabase sQLiteDatabase0, Object object0) {
    }

    private void a(Object object0, Field field0, ContentValues contentValues0) {
        Annotation annotation0 = field0.getAnnotation(ck.class);
        if(annotation0 == null) {
            return;
        }
        ck ck0 = (ck)annotation0;
        switch(ck0.b()) {
            case 1: {
                try {
                    int v = field0.getShort(object0);
                    contentValues0.put(ck0.a(), Short.valueOf(((short)v)));
                    return;
                label_9:
                    int v1 = field0.getInt(object0);
                    contentValues0.put(ck0.a(), Integer.valueOf(v1));
                    return;
                label_12:
                    float f = field0.getFloat(object0);
                    contentValues0.put(ck0.a(), Float.valueOf(f));
                    return;
                label_15:
                    double f1 = field0.getDouble(object0);
                    contentValues0.put(ck0.a(), Double.valueOf(f1));
                    return;
                label_18:
                    long v2 = field0.getLong(object0);
                    contentValues0.put(ck0.a(), Long.valueOf(v2));
                    return;
                label_21:
                    String s = (String)field0.get(object0);
                    contentValues0.put(ck0.a(), s);
                    return;
                label_24:
                    byte[] arr_b = (byte[])field0.get(object0);
                    contentValues0.put(ck0.a(), arr_b);
                }
                catch(IllegalAccessException illegalAccessException0) {
                    illegalAccessException0.printStackTrace();
                }
                return;
            }
            case 2: {
                goto label_9;
            }
            case 3: {
                goto label_12;
            }
            case 4: {
                goto label_15;
            }
            case 5: {
                goto label_18;
            }
            case 6: {
                goto label_21;
            }
            case 7: {
                goto label_24;
            }
            default: {
                return;
            }
        }
    }

    private boolean a(Annotation annotation0) {
    }

    private Field[] a(Class class0, boolean z) {
    }

    public List a(String s, Class class0) {
    }

    public List a(String s, Class class0, boolean z) {
        Cursor cursor0;
        String s1;
        cj cj0;
        List list0;
        ch ch0 = this.c;
        __monitor_enter(ch0);
        try {
            list0 = new ArrayList();
            cj0 = this.b(class0);
            s1 = this.a(cj0);
            if(this.b == null) {
                this.b = this.a(z);
            }
            if(this.b == null) {
                goto label_93;
            }
            boolean z1 = TextUtils.isEmpty(s1);
        }
        catch(Throwable throwable0) {
            goto label_96;
        }
        if((z1) || s == null) {
            goto label_93;
        }
        try {
            cursor0 = this.b.query(s1, null, s, null, null, null, null);
        }
        catch(Throwable throwable1) {
            cursor0 = null;
            goto label_34;
        }
        if(cursor0 == null) {
            try {
                this.b.close();
                this.b = null;
            }
            catch(Throwable throwable1) {
                goto label_34;
            }
            try {
                if(this.b != null) {
                    this.b.close();
                    this.b = null;
                }
                goto label_27;
            }
            catch(Throwable throwable2) {
            }
            if(!z) {
                try {
                    cc.a(throwable2, "dbs", "sld");
                label_27:
                    __monitor_exit(ch0);
                    return list0;
                }
                catch(Throwable throwable0) {
                    goto label_96;
                }
            }
            goto label_27;
        }
        try {
            while(true) {
                if(!cursor0.moveToNext()) {
                    goto label_74;
                }
                list0.add(this.a(cursor0, class0, cj0));
            }
        }
        catch(Throwable throwable1) {
        }
    label_34:
        if(!z) {
            try {
                cc.a(throwable1, "dbs", "sld");
                goto label_57;
            }
            catch(Throwable throwable3) {
            }
            if(cursor0 != null) {
                try {
                    cursor0.close();
                    goto label_46;
                }
                catch(Throwable throwable4) {
                }
                if(!z) {
                    try {
                        cc.a(throwable4, "dbs", "sld");
                    }
                    catch(Throwable throwable0) {
                        goto label_96;
                    }
                }
            }
            try {
            label_46:
                if(this.b != null) {
                    this.b.close();
                    this.b = null;
                }
                throw throwable3;
            }
            catch(Throwable throwable5) {
            }
            if(!z) {
                try {
                    cc.a(throwable5, "dbs", "sld");
                    throw throwable3;
                }
                catch(Throwable throwable0) {
                    goto label_96;
                }
            }
            throw throwable3;
        }
    label_57:
        if(cursor0 != null) {
            try {
                cursor0.close();
            }
            catch(Throwable throwable6) {
                if(!z) {
                    try {
                        cc.a(throwable6, "dbs", "sld");
                    }
                    catch(Throwable throwable0) {
                        goto label_96;
                    }
                }
            }
        }
        try {
            if(this.b != null) {
                this.b.close();
                this.b = null;
            }
            goto label_89;
        }
        catch(Throwable throwable7) {
        }
        if(z) {
            goto label_89;
        label_74:
            if(cursor0 != null) {
                try {
                    cursor0.close();
                    goto label_82;
                }
                catch(Throwable throwable8) {
                }
                if(!z) {
                    try {
                        cc.a(throwable8, "dbs", "sld");
                    }
                    catch(Throwable throwable0) {
                        goto label_96;
                    }
                }
            }
            try {
            label_82:
                if(this.b != null) {
                    this.b.close();
                    this.b = null;
                }
                goto label_89;
            }
            catch(Throwable throwable7) {
            }
            if(!z) {
                goto label_88;
            }
        }
        else {
            try {
            label_88:
                cc.a(throwable7, "dbs", "sld");
            label_89:
                __monitor_exit(ch0);
                return list0;
            label_93:
                __monitor_exit(ch0);
                return list0;
            label_96:
                __monitor_exit(ch0);
                throw throwable0;
            }
            catch(Throwable throwable0) {
                goto label_96;
            }
        }
        goto label_89;
    }

    public void a(Object object0) {
    }

    public void a(Object object0, boolean z) {
    }

    public void a(String s, Object object0) {
    }

    public void a(String s, Object object0, boolean z) {
    }

    private SQLiteDatabase b(boolean z) {
    }

    private cj b(Class class0) {
    }
}

