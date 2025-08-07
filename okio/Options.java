package okio;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public final class Options extends AbstractList implements RandomAccess {
    final ByteString[] byteStrings;
    final int[] trie;

    private Options(ByteString[] arr_byteString, int[] arr_v) {
    }

    private static void buildTrieRecursive(long v, Buffer buffer0, int v1, List list0, int v2, int v3, List list1) {
    }

    @Override
    public Object get(int v) {
    }

    public ByteString get(int v) {
        return this.byteStrings[v];
    }

    private static int intCount(Buffer buffer0) {
    }

    public static Options of(ByteString[] arr_byteString) {
        if(arr_byteString.length == 0) {
            return new Options(new ByteString[0], new int[]{0, -1});
        }
        ArrayList arrayList0 = new ArrayList(Arrays.asList(arr_byteString));
        Collections.sort(arrayList0);
        ArrayList arrayList1 = new ArrayList();
        for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
            arrayList1.add(Integer.valueOf(-1));
        }
        for(int v2 = 0; v2 < arrayList0.size(); ++v2) {
            arrayList1.set(Collections.binarySearch(arrayList0, arr_byteString[v2]), Integer.valueOf(v2));
        }
        if(((ByteString)arrayList0.get(0)).size() != 0) {
            int v3 = 0;
            while(v3 < arrayList0.size()) {
                ByteString byteString0 = (ByteString)arrayList0.get(v3);
                int v4 = v3 + 1;
                while(v4 < arrayList0.size()) {
                    ByteString byteString1 = (ByteString)arrayList0.get(v4);
                    if(!byteString1.startsWith(byteString0)) {
                        break;
                    }
                    if(byteString1.size() != byteString0.size()) {
                        if(((int)(((Integer)arrayList1.get(v4)))) > ((int)(((Integer)arrayList1.get(v3))))) {
                            arrayList0.remove(v4);
                            arrayList1.remove(v4);
                            continue;
                        }
                        ++v4;
                        continue;
                    }
                    throw new IllegalArgumentException("duplicate option: " + byteString1);
                }
                ++v3;
            }
            Buffer buffer0 = new Buffer();
            Options.buildTrieRecursive(0L, buffer0, 0, arrayList0, 0, arrayList0.size(), arrayList1);
            int[] arr_v = new int[Options.intCount(buffer0)];
            for(int v = 0; v < arr_v.length; ++v) {
                arr_v[v] = buffer0.readInt();
            }
            if(buffer0.exhausted()) {
                return new Options(((ByteString[])arr_byteString.clone()), arr_v);
            }
            throw new AssertionError();
        }
        throw new IllegalArgumentException("the empty byte string is not a supported option");
    }

    @Override
    public final int size() {
    }
}

