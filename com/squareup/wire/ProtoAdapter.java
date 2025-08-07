package com.squareup.wire;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

public abstract class ProtoAdapter {
    public static final class EnumConstantNotFoundException extends IllegalArgumentException {
        public final int value;

        EnumConstantNotFoundException(int v, Class class0) {
        }
    }

    static final class MapEntryProtoAdapter extends ProtoAdapter {
        final ProtoAdapter iAA;
        final ProtoAdapter izX;

        MapEntryProtoAdapter(ProtoAdapter protoAdapter0, ProtoAdapter protoAdapter1) {
        }

        public Map.Entry Wwwwwwwwwwwwwwwww(ProtoReader protoReader0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Map.Entry map$Entry0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }
    }

    static final class MapProtoAdapter extends ProtoAdapter {
        private final MapEntryProtoAdapter iAB;

        MapProtoAdapter(ProtoAdapter protoAdapter0, ProtoAdapter protoAdapter1) {
        }

        public Map Wwwwwwwwwww(Map map0) {
        }

        public int Wwwwwwwwwwww(Map map0) {
        }

        public Map Wwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int Wwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Wwwwwwwwwwwwwwww(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Map map0) {
            Iterator iterator0 = map0.entrySet().iterator();
            int v1;
            for(v1 = 0; iterator0.hasNext(); v1 += this.iAB.Wwwwwwwwwwwwwwwwwwwwwwwww(v, ((Map.Entry)object0))) {
                Object object0 = iterator0.next();
            }
            return v1;
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, int v, Object object0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, int v, Map map0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((Map)object0));
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Map map0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwww(((Map)object0));
        }
    }

    private static final int iAd;
    private static final int iAe;
    private static final int iAf;
    private final FieldEncoding iAg;
    final Class iAh;
    ProtoAdapter iAi;
    ProtoAdapter iAj;
    public static final ProtoAdapter iAk;
    public static final ProtoAdapter iAl;
    public static final ProtoAdapter iAm;
    public static final ProtoAdapter iAn;
    public static final ProtoAdapter iAo;
    public static final ProtoAdapter iAp;
    public static final ProtoAdapter iAq;
    public static final ProtoAdapter iAr;
    public static final ProtoAdapter iAs;
    public static final ProtoAdapter iAt;
    public static final ProtoAdapter iAu;
    public static final ProtoAdapter iAv;
    public static final ProtoAdapter iAw;
    public static final ProtoAdapter iAx;
    public static final ProtoAdapter iAy;

    static {
    }

    public ProtoAdapter(FieldEncoding fieldEncoding0, Class class0) {
    }

    public final Object Illlllllllll(byte[] arr_b) throws IOException {
        Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, "bytes == null");
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Buffer().write(arr_b));
    }

    public static ProtoAdapter Kkkkkkkkkk(Class class0) {
    }

    public static RuntimeEnumAdapter Kkkkkkkkkkk(Class class0) {
    }

    public static ProtoAdapter Kkkkkkkkkkkk(Class class0) {
    }

    public final Object Wwwwwwwwwwwwww(InputStream inputStream0) throws IOException {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
    }

    public static ProtoAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
        return ProtoAdapter.Kkkkkkkkkk(message0.getClass());
    }

    public final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) throws IOException {
        Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byteString0, "bytes == null");
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Buffer().write(byteString0));
    }

    public abstract Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader arg1) throws IOException;

    public final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedSource bufferedSource0) throws IOException {
    }

    public static ProtoAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoAdapter protoAdapter0, ProtoAdapter protoAdapter1) {
        return new MapProtoAdapter(protoAdapter0, protoAdapter1);
    }

    ProtoAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Label wireField$Label0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, int v, Object object0) throws IOException {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter arg1, Object arg2) throws IOException;

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0, Object object0) throws IOException {
        Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, "value == null");
        Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(outputStream0, "stream == null");
        BufferedSink bufferedSink0 = Okio.buffer(Okio.sink(outputStream0));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bufferedSink0, object0);
        bufferedSink0.emit();
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedSink bufferedSink0, Object object0) throws IOException {
    }

    public final ProtoAdapter cFl() {
    }

    public final ProtoAdapter cFm() {
    }

    private ProtoAdapter cFn() {

        class com.squareup.wire.ProtoAdapter.14 extends ProtoAdapter {
            final ProtoAdapter iAz;

            com.squareup.wire.ProtoAdapter.14(ProtoAdapter protoAdapter0, FieldEncoding fieldEncoding0, Class class0) {
            }

            public List Wwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
                return Collections.singletonList(this.iAz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
            }

            @Override  // com.squareup.wire.ProtoAdapter
            public int Wwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0) {
                return list0.isEmpty() ? 0 : super.Wwwwwwwwwwwwwwwwwwwwwwwww(v, list0);
            }

            @Override  // com.squareup.wire.ProtoAdapter
            public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            }

            @Override  // com.squareup.wire.ProtoAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, int v, Object object0) throws IOException {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, v, ((List)object0));
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, int v, List list0) throws IOException {
            }

            @Override  // com.squareup.wire.ProtoAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((List)object0));
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, List list0) throws IOException {
            }

            @Override  // com.squareup.wire.ProtoAdapter
            public int ed(Object object0) {
            }

            public int ed(List list0) {
            }

            @Override  // com.squareup.wire.ProtoAdapter
            public Object ee(Object object0) {
            }

            public List ee(List list0) {
            }
        }

    }

    private ProtoAdapter cFo() {
        return new ProtoAdapter(this.iAg, List.class) {
            final ProtoAdapter iAz;

            public List Wwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            }

            @Override  // com.squareup.wire.ProtoAdapter
            public int Wwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0) {
            }

            @Override  // com.squareup.wire.ProtoAdapter
            public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            }

            @Override  // com.squareup.wire.ProtoAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, int v, Object object0) throws IOException {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, int v, List list0) throws IOException {
                int v1 = list0.size();
                for(int v2 = 0; v2 < v1; ++v2) {
                    Object object0 = list0.get(v2);
                    this.iAz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, v, object0);
                }
            }

            @Override  // com.squareup.wire.ProtoAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, List list0) {
                throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
            }

            @Override  // com.squareup.wire.ProtoAdapter
            public int ed(Object object0) {
            }

            public int ed(List list0) {
            }

            @Override  // com.squareup.wire.ProtoAdapter
            public Object ee(Object object0) {
            }

            public List ee(List list0) {
            }
        };
    }

    public abstract int ed(Object arg1);

    public Object ee(Object object0) {
        return null;
    }

    public final byte[] ew(Object object0) {
    }

    static ProtoAdapter sK(String s) {
    }

    public String toString(Object object0) {
    }

    final class com.squareup.wire.ProtoAdapter.10 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.10(FieldEncoding fieldEncoding0, Class class0) {
        }

        public Float Wwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Float float0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        public int Zzzzzzzz(Float float0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }
    }


    final class com.squareup.wire.ProtoAdapter.11 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.11(FieldEncoding fieldEncoding0, Class class0) {
        }

        public Double Wwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwww(Double double0) {
            return 8;
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Double double0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }
    }


    final class com.squareup.wire.ProtoAdapter.12 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.12(FieldEncoding fieldEncoding0, Class class0) {
        }

        public String Wwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, String s) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        public int sL(String s) {
        }
    }


    final class com.squareup.wire.ProtoAdapter.13 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.13(FieldEncoding fieldEncoding0, Class class0) {
            super(fieldEncoding0, class0);
        }

        public ByteString Wwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) {
            return byteString0.size();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ByteString byteString0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }
    }


    final class com.squareup.wire.ProtoAdapter.1 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.1(FieldEncoding fieldEncoding0, Class class0) {
        }

        public Boolean Wwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Boolean boolean0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        public int dT(Boolean boolean0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }
    }


    final class com.squareup.wire.ProtoAdapter.2 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.2(FieldEncoding fieldEncoding0, Class class0) {
        }

        public int Uu(Integer integer0) {
            return ProtoWriter.Db(integer0.intValue());
        }

        public Integer Wwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Integer integer0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((Integer)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }
    }


    final class com.squareup.wire.ProtoAdapter.3 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.3(FieldEncoding fieldEncoding0, Class class0) {
        }

        public int Uu(Integer integer0) {
        }

        public Integer Wwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return protoReader0.readVarint32();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Integer integer0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }
    }


    final class com.squareup.wire.ProtoAdapter.4 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.4(FieldEncoding fieldEncoding0, Class class0) {
        }

        public int Uu(Integer integer0) {
            return ProtoWriter.Dc(ProtoWriter.encodeZigZag32(integer0.intValue()));
        }

        public Integer Wwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Integer integer0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }
    }


    final class com.squareup.wire.ProtoAdapter.5 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.5(FieldEncoding fieldEncoding0, Class class0) {
        }

        public int Uu(Integer integer0) {
        }

        public Integer Wwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return protoReader0.readFixed32();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Integer integer0) throws IOException {
            protoWriter0.writeFixed32(integer0.intValue());
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((Integer)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }
    }


    final class com.squareup.wire.ProtoAdapter.6 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.6(FieldEncoding fieldEncoding0, Class class0) {
        }

        public int OO000000000(Long long0) {
        }

        public Long Wwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Long long0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }
    }


    final class com.squareup.wire.ProtoAdapter.7 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.7(FieldEncoding fieldEncoding0, Class class0) {
        }

        public int OO000000000(Long long0) {
        }

        public Long Wwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Long long0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((Long)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }
    }


    final class com.squareup.wire.ProtoAdapter.8 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.8(FieldEncoding fieldEncoding0, Class class0) {
            super(fieldEncoding0, class0);
        }

        public int OO000000000(Long long0) {
        }

        public Long Wwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Long long0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }
    }


    final class com.squareup.wire.ProtoAdapter.9 extends ProtoAdapter {
        com.squareup.wire.ProtoAdapter.9(FieldEncoding fieldEncoding0, Class class0) {
        }

        public int OO000000000(Long long0) {
            return 8;
        }

        public Long Wwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Long long0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.OO000000000(((Long)object0));
        }
    }

}

