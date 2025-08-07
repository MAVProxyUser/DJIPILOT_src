package com.dji.configassistant;

import com.dji.frame.util.V_DiskUtil;
import dji.midware.util.ContextUtil;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Properties;

public class DJIConfigAssistantHelper {
    static class SingleHolder {
        private static DJIConfigAssistantHelper bVl;

        static {
            SingleHolder.bVl = new DJIConfigAssistantHelper(null);
        }

        static DJIConfigAssistantHelper Ng() {
        }
    }

    private static String bVh;
    private static String bVi;
    private boolean bVj;
    private Properties bVk;

    static {
        DJIConfigAssistantHelper.bVh = V_DiskUtil.IIl(ContextUtil.getContext()) + File.separator + "DJI" + File.separator + "assistant";
        DJIConfigAssistantHelper.bVi = DJIConfigAssistantHelper.bVh + File.separator + "config.properties";
    }

    private DJIConfigAssistantHelper() {
    }

    DJIConfigAssistantHelper(com.dji.configassistant.DJIConfigAssistantHelper.1 dJIConfigAssistantHelper$10) {
    }

    public void Illllllll(Object object0) {
    }

    public static DJIConfigAssistantHelper Nf() {
    }

    public void Wwwwwww(Class class0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Object object0) {
        int v;
        if((this.bVj) && class0 != null) {
            try {
                Field[] arr_field = class0.getDeclaredFields();
                v = 0;
                while(true) {
                label_3:
                    if(v >= arr_field.length) {
                        return;
                    }
                    Field field0 = arr_field[v];
                    DJIInnerProperty dJIInnerProperty0 = (DJIInnerProperty)field0.getAnnotation(DJIInnerProperty.class);
                    if(dJIInnerProperty0 != null && dJIInnerProperty0.value() != null && !dJIInnerProperty0.value().isEmpty()) {
                        String s = dJIInnerProperty0.value();
                        if(this.bv(s)) {
                            field0.setAccessible(true);
                            Class class1 = field0.getType();
                            if(class1 == Boolean.class || class1 == Boolean.TYPE) {
                                field0.setBoolean(object0, this.bw(s).booleanValue());
                            }
                            else if(class1 == Integer.class || class1 == Integer.TYPE) {
                                field0.setInt(object0, this.getInteger(s).intValue());
                            }
                            else if(class1 == String.class) {
                                field0.set(object0, this.getString(s));
                            }
                        }
                    }
                    break;
                }
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
                return;
            }
            ++v;
            goto label_3;
        }
    }

    private boolean bv(String s) {
    }

    private Boolean bw(String s) {
    }

    private Integer getInteger(String s) {
        String s1 = this.bVk.getProperty(s);
        if(s1 != null && !s1.isEmpty()) {
            try {
                return Integer.valueOf(s1);
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
        }
        return (int)-1;
    }

    private String getString(String s) {
    }

    class com.dji.configassistant.DJIConfigAssistantHelper.1 {
    }

}

