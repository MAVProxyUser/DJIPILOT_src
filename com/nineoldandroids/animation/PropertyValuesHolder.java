package com.nineoldandroids.animation;

import android.util.Log;
import com.nineoldandroids.util.FloatProperty;
import com.nineoldandroids.util.IntProperty;
import com.nineoldandroids.util.Property;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class PropertyValuesHolder implements Cloneable {
    static class FloatPropertyValuesHolder extends PropertyValuesHolder {
        private FloatProperty iyd;
        FloatKeyframeSet iye;
        float iyf;

        public FloatPropertyValuesHolder(Property property0, FloatKeyframeSet floatKeyframeSet0) {
        }

        public FloatPropertyValuesHolder(Property property0, float[] arr_f) {
        }

        public FloatPropertyValuesHolder(String s, FloatKeyframeSet floatKeyframeSet0) {
        }

        public FloatPropertyValuesHolder(String s, float[] arr_f) {
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        void Kkkkkkkkkkkkkk(Class class0) {
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        void bK(float f) {
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        public PropertyValuesHolder cEQ() {
        }

        public FloatPropertyValuesHolder cER() {
            FloatPropertyValuesHolder propertyValuesHolder$FloatPropertyValuesHolder0 = (FloatPropertyValuesHolder)super.cEQ();
            propertyValuesHolder$FloatPropertyValuesHolder0.iye = (FloatKeyframeSet)propertyValuesHolder$FloatPropertyValuesHolder0.ixS;
            return propertyValuesHolder$FloatPropertyValuesHolder0;
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        void ev(Object object0) {
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        Object getAnimatedValue() {
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        public void setFloatValues(float[] arr_f) {
        }
    }

    static class IntPropertyValuesHolder extends PropertyValuesHolder {
        private IntProperty iyg;
        IntKeyframeSet iyh;
        int iyi;

        public IntPropertyValuesHolder(Property property0, IntKeyframeSet intKeyframeSet0) {
        }

        public IntPropertyValuesHolder(Property property0, int[] arr_v) {
        }

        public IntPropertyValuesHolder(String s, IntKeyframeSet intKeyframeSet0) {
        }

        public IntPropertyValuesHolder(String s, int[] arr_v) {
            super(s, null);
            this.setIntValues(arr_v);
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        void Kkkkkkkkkkkkkk(Class class0) {
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        void bK(float f) {
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        public PropertyValuesHolder cEQ() {
        }

        public IntPropertyValuesHolder cES() {
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        public Object clone() throws CloneNotSupportedException {
            return this.cES();
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        void ev(Object object0) {
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        Object getAnimatedValue() {
        }

        @Override  // com.nineoldandroids.animation.PropertyValuesHolder
        public void setIntValues(int[] arr_v) {
        }
    }

    String agn;
    protected Property ixB;
    Method ixQ;
    private Method ixR;
    KeyframeSet ixS;
    private static final TypeEvaluator ixT;
    private static final TypeEvaluator ixU;
    private static Class[] ixV;
    private static Class[] ixW;
    private static Class[] ixX;
    private static final HashMap ixY;
    private static final HashMap ixZ;
    Class ixt;
    private TypeEvaluator ixz;
    final ReentrantReadWriteLock iya;
    final Object[] iyb;
    private Object iyc;

    static {
    }

    private PropertyValuesHolder(Property property0) {
    }

    PropertyValuesHolder(Property property0, com.nineoldandroids.animation.PropertyValuesHolder.1 propertyValuesHolder$10) {
    }

    private PropertyValuesHolder(String s) {
        this.ixQ = null;
        this.ixR = null;
        this.ixS = null;
        this.iya = new ReentrantReadWriteLock();
        this.iyb = new Object[1];
        this.agn = s;
    }

    PropertyValuesHolder(String s, com.nineoldandroids.animation.PropertyValuesHolder.1 propertyValuesHolder$10) {
    }

    private void Kkkkkkkkkkkkk(Class class0) {
        this.ixR = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(class0, PropertyValuesHolder.ixZ, "get", null);
    }

    void Kkkkkkkkkkkkkk(Class class0) {
    }

    public static PropertyValuesHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int[] arr_v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Keyframe[] arr_keyframe) {
    }

    public static PropertyValuesHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Property property0, TypeEvaluator typeEvaluator0, Object[] arr_object) {
    }

    public static PropertyValuesHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Property property0, float[] arr_f) {
    }

    public static PropertyValuesHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Property property0, int[] arr_v) {
        return new IntPropertyValuesHolder(property0, arr_v);
    }

    public static PropertyValuesHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Property property0, Keyframe[] arr_keyframe) {
    }

    public static PropertyValuesHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, TypeEvaluator typeEvaluator0, Object[] arr_object) {
        PropertyValuesHolder propertyValuesHolder0 = new PropertyValuesHolder(s);
        propertyValuesHolder0.setObjectValues(arr_object);
        propertyValuesHolder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typeEvaluator0);
        return propertyValuesHolder0;
    }

    public static PropertyValuesHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, float[] arr_f) {
        return new FloatPropertyValuesHolder(s, arr_f);
    }

    public static PropertyValuesHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Keyframe[] arr_keyframe) {
    }

    private Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s, Class class1) {
    }

    private Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, HashMap hashMap0, String s, Class class1) {
        Method method0;
        try {
            this.iya.writeLock().lock();
            HashMap hashMap1 = (HashMap)hashMap0.get(class0);
            method0 = hashMap1 == null ? null : ((Method)hashMap1.get(this.agn));
            if(method0 == null) {
                method0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(class0, s, class1);
                if(hashMap1 == null) {
                    hashMap1 = new HashMap();
                    hashMap0.put(class0, hashMap1);
                }
                hashMap1.put(this.agn, method0);
            }
        }
        catch(Throwable throwable0) {
            this.iya.writeLock().unlock();
            throw throwable0;
        }
        this.iya.writeLock().unlock();
        return method0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Keyframe keyframe0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeEvaluator typeEvaluator0) {
        this.ixz = typeEvaluator0;
        this.ixS.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typeEvaluator0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Property property0) {
    }

    static String Zzzz(String s, String s1) {
    }

    void bK(float f) {
        this.iyc = this.ixS.bD(f);
    }

    public PropertyValuesHolder cEQ() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    void es(Object object0) {
        Property property0 = this.ixB;
        if(property0 != null) {
            try {
                property0.get(object0);
                for(Object object1: this.ixS.ixy) {
                    Keyframe keyframe0 = (Keyframe)object1;
                    if(keyframe0.hasValue()) {
                        continue;
                    }
                    keyframe0.setValue(this.ixB.get(object0));
                }
            }
            catch(ClassCastException unused_ex) {
                Log.e("PropertyValuesHolder", "No such property (" + this.ixB.getName() + ") on target object " + object0 + ". Trying reflection instead");
                this.ixB = null;
                goto label_15;
            }
            return;
        }
    label_15:
        Class class0 = object0.getClass();
        if(this.ixQ == null) {
            this.Kkkkkkkkkkkkkk(class0);
        }
        for(Object object2: this.ixS.ixy) {
            Keyframe keyframe1 = (Keyframe)object2;
            if(keyframe1.hasValue()) {
                continue;
            }
            if(this.ixR == null) {
                this.Kkkkkkkkkkkkk(class0);
            }
            try {
                keyframe1.setValue(this.ixR.invoke(object0));
            }
            catch(InvocationTargetException invocationTargetException0) {
                Log.e("PropertyValuesHolder", invocationTargetException0.toString());
            }
            catch(IllegalAccessException illegalAccessException0) {
                Log.e("PropertyValuesHolder", illegalAccessException0.toString());
            }
        }
    }

    void et(Object object0) {
    }

    void eu(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, ((Keyframe)this.ixS.ixy.get(this.ixS.ixy.size() - 1)));
    }

    void ev(Object object0) {
    }

    Object getAnimatedValue() {
    }

    public String getPropertyName() {
    }

    void init() {
    }

    public void setFloatValues(float[] arr_f) {
        this.ixt = Float.TYPE;
        this.ixS = KeyframeSet.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_f);
    }

    public void setIntValues(int[] arr_v) {
    }

    public void setObjectValues(Object[] arr_object) {
    }

    public void setPropertyName(String s) {
    }

    @Override
    public String toString() {
    }

    class com.nineoldandroids.animation.PropertyValuesHolder.1 {
    }

}

