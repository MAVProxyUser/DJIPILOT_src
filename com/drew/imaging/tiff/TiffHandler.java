package com.drew.imaging.tiff;

import com.drew.lang.RandomAccessReader;
import com.drew.lang.Rational;
import com.drew.metadata.StringValue;
import java.io.IOException;
import java.util.Set;

public interface TiffHandler {
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, long arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, byte[] arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, byte[] arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, double[] arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, float[] arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int[] arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, short[] arg2);

    Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int arg2, long arg3);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, byte arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Rational arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, StringValue arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, short arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int[] arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, long[] arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Rational[] arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, short[] arg2);

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Set arg2, int arg3, RandomAccessReader arg4, int arg5, int arg6) throws IOException;

    void aD(int arg1, int arg2);

    void aE(int arg1, int arg2);

    void aF(int arg1, int arg2);

    boolean ccO();

    void ccP();

    void pn(String arg1);

    void po(String arg1);

    void setDouble(int arg1, double arg2);

    void setFloat(int arg1, float arg2);

    void zk(int arg1) throws TiffProcessingException;

    boolean zl(int arg1);
}

