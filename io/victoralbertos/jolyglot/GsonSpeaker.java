package io.victoralbertos.jolyglot;

import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class GsonSpeaker implements JolyglotGenerics {
    private final Gson gson;

    public GsonSpeaker() {
    }

    public GsonSpeaker(Gson gson0) {
    }

    @Override  // io.victoralbertos.jolyglot.Jolyglot
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Class class0) throws RuntimeException {
    }

    @Override  // io.victoralbertos.jolyglot.JolyglotGenerics
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Type type0) throws RuntimeException {
        Object object0;
        BufferedReader bufferedReader1;
        BufferedReader bufferedReader0 = null;
        try {
            bufferedReader1 = new BufferedReader(new FileReader(file0.getAbsoluteFile()));
            goto label_5;
        }
        catch(IOException iOException0) {
            throw new RuntimeException(iOException0);
            try {
            label_5:
                object0 = this.gson.fromJson(bufferedReader1, type0);
                bufferedReader1.close();
                goto label_20;
            }
            catch(IOException iOException0) {
                bufferedReader0 = bufferedReader1;
                try {
                    throw new RuntimeException(iOException0);
                }
                catch(Throwable throwable0) {
                }
            }
            catch(Throwable throwable0) {
                bufferedReader0 = bufferedReader1;
            }
        }
        catch(Throwable throwable0) {
        }
        if(bufferedReader0 != null) {
            try {
                bufferedReader0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        throw throwable0;
        try {
        label_20:
            bufferedReader1.close();
        }
        catch(IOException unused_ex) {
        }
        return object0;
    }

    @Override  // io.victoralbertos.jolyglot.JolyglotGenerics
    public ParameterizedType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type type0, Type[] arr_type) {
    }

    @Override  // io.victoralbertos.jolyglot.JolyglotGenerics
    public GenericArrayType arrayOf(Type type0) {
    }

    @Override  // io.victoralbertos.jolyglot.Jolyglot
    public Object fromJson(String s, Class class0) throws RuntimeException {
    }

    @Override  // io.victoralbertos.jolyglot.JolyglotGenerics
    public Object fromJson(String s, Type type0) throws RuntimeException {
    }

    @Override  // io.victoralbertos.jolyglot.Jolyglot
    public String toJson(Object object0) {
        return this.gson.toJson(object0);
    }

    @Override  // io.victoralbertos.jolyglot.JolyglotGenerics
    public String toJson(Object object0, Type type0) {
    }
}

