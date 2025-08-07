package com.facebook.stetho.common.android;

import com.facebook.stetho.common.ReflectionUtil;
import java.lang.reflect.Field;
import java.util.List;
import javax.annotation.Nullable;

public abstract class FragmentCompat {
    static class FragmentManagerAccessorViaReflection implements FragmentManagerAccessor {
        private Field mFieldMAdded;

        @Override  // com.facebook.stetho.common.android.FragmentManagerAccessor
        @Nullable
        public List getAddedFragments(Object object0) {
            if(this.mFieldMAdded == null) {
                Field field0 = ReflectionUtil.tryGetDeclaredField(object0.getClass(), "mAdded");
                if(field0 != null) {
                    field0.setAccessible(true);
                    this.mFieldMAdded = field0;
                }
            }
            return this.mFieldMAdded == null ? null : ((List)ReflectionUtil.getFieldValue(this.mFieldMAdded, object0));
        }
    }

    private static FragmentCompat sFrameworkInstance;
    private static final boolean sHasSupportFragment;
    private static FragmentCompat sSupportInstance;

    static {
    }

    public abstract DialogFragmentAccessor forDialogFragment();

    public abstract FragmentAccessor forFragment();

    public abstract FragmentActivityAccessor forFragmentActivity();

    public abstract FragmentManagerAccessor forFragmentManager();

    public abstract Class getDialogFragmentClass();

    public abstract Class getFragmentActivityClass();

    public abstract Class getFragmentClass();

    public static FragmentCompat getFrameworkInstance() {
    }

    public static FragmentCompat getSupportLibInstance() {
    }
}

