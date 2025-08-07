package com.facebook.stetho.json;

import com.facebook.stetho.common.ExceptionUtil;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ObjectMapper {
    private final Map mJsonValueMethodCache;

    private Object _convertFromJSONObject(JSONObject jSONObject0, Class class0) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException, JSONException {
    }

    private JSONObject _convertToJSONObject(Object object0) throws JSONException, InvocationTargetException, IllegalAccessException {
    }

    private static boolean canDirectlySerializeClass(Class class0) {
        return (ObjectMapper.isWrapperOrPrimitiveType(class0)) || (class0.equals(String.class));
    }

    private List convertArrayToList(Field field0, JSONArray jSONArray0) throws IllegalAccessException, JSONException {
    }

    private JSONArray convertListToJsonArray(Object object0) throws InvocationTargetException, IllegalAccessException {
    }

    public Object convertValue(Object object0, Class class0) throws IllegalArgumentException {
        if(object0 == null) {
            return null;
        }
        if(class0 != Object.class && (class0.isAssignableFrom(object0.getClass()))) {
            return object0;
        }
        try {
            if((object0 instanceof JSONObject)) {
                return this._convertFromJSONObject(((JSONObject)object0), class0);
            }
            if(class0 == JSONObject.class) {
                return this._convertToJSONObject(object0);
            }
            throw new IllegalArgumentException("Expecting either fromValue or toValueType to be a JSONObject");
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            throw new IllegalArgumentException(noSuchMethodException0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new IllegalArgumentException(illegalAccessException0);
        }
        catch(InstantiationException instantiationException0) {
            throw new IllegalArgumentException(instantiationException0);
        }
        catch(JSONException jSONException0) {
            throw new IllegalArgumentException(jSONException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw ExceptionUtil.propagate(invocationTargetException0.getCause());
        }
    }

    private Enum getEnumByMethod(String s, Class class0, Method method0) {
    }

    private Enum getEnumValue(String s, Class class0) {
    }

    private Object getJsonValue(Object object0, Class class0, Field field0) throws InvocationTargetException, IllegalAccessException {
    }

    @Nullable
    private Method getJsonValueMethod(Class class0) {
        Map map0 = this.mJsonValueMethodCache;
        synchronized(map0) {
            Method method0 = (Method)this.mJsonValueMethodCache.get(class0);
            if(method0 == null && !this.mJsonValueMethodCache.containsKey(class0)) {
                method0 = ObjectMapper.getJsonValueMethodImpl(class0);
                this.mJsonValueMethodCache.put(class0, method0);
            }
            return method0;
        }
    }

    private static Method getJsonValueMethodImpl(Class class0) {
    }

    private Object getValueForField(Field field0, Object object0) throws JSONException {
    }

    private static boolean isWrapperOrPrimitiveType(Class class0) {
    }
}

