package kotlin.jvm.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableIterable;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;

public class TypeIntrinsics {
    public static void Dx(String s) {
        throw TypeIntrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ClassCastException(s));
    }

    public static Map.Entry Wwwwwwwwwwww(Object object0, String s) {
    }

    public static Map Wwwwwwwwwwwww(Object object0, String s) {
        if(((object0 instanceof KMappedMarker)) && !(object0 instanceof KMutableMap)) {
            TypeIntrinsics.Dx(s);
        }
        return TypeIntrinsics.hh(object0);
    }

    public static Set Wwwwwwwwwwwwww(Object object0, String s) {
    }

    public static List Wwwwwwwwwwwwwww(Object object0, String s) {
    }

    public static Collection Wwwwwwwwwwwwwwww(Object object0, String s) {
    }

    public static Iterable Wwwwwwwwwwwwwwwww(Object object0, String s) {
    }

    public static ListIterator Wwwwwwwwwwwwwwwwww(Object object0, String s) {
    }

    public static Iterator Wwwwwwwwwwwwwwwwwww(Object object0, String s) {
        if(((object0 instanceof KMappedMarker)) && !(object0 instanceof KMutableIterator)) {
            TypeIntrinsics.Dx(s);
        }
        return TypeIntrinsics.gP(object0);
    }

    public static void Wwwwwwwwwwwwwwwwwwww(Object object0, String s) {
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v) {
    }

    public static ClassCastException Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassCastException classCastException0) {
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, String s) {
    }

    private static Throwable aC(Throwable throwable0) {
        return Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(throwable0, "kotlin.jvm.internal.TypeIntrinsics");
    }

    public static boolean gN(Object object0) {
        return ((object0 instanceof Iterator)) && (!(object0 instanceof KMappedMarker) || ((object0 instanceof KMutableIterator)));
    }

    public static Iterator gO(Object object0) {
    }

    public static Iterator gP(Object object0) {
    }

    public static boolean gQ(Object object0) {
    }

    public static ListIterator gR(Object object0) {
    }

    public static ListIterator gS(Object object0) {
    }

    public static boolean gT(Object object0) {
    }

    public static Iterable gU(Object object0) {
        if(((object0 instanceof KMappedMarker)) && !(object0 instanceof KMutableIterable)) {
            TypeIntrinsics.Wwwwwwwwwwwwwwwwwwww(object0, "kotlin.collections.MutableIterable");
        }
        return TypeIntrinsics.gV(object0);
    }

    public static Iterable gV(Object object0) {
    }

    public static boolean gW(Object object0) {
        return ((object0 instanceof Collection)) && (!(object0 instanceof KMappedMarker) || ((object0 instanceof KMutableCollection)));
    }

    public static Collection gX(Object object0) {
    }

    public static Collection gY(Object object0) {
    }

    public static boolean gZ(Object object0) {
    }

    public static List ha(Object object0) {
    }

    public static List hb(Object object0) {
        try {
            return (List)object0;
        }
        catch(ClassCastException classCastException0) {
            throw TypeIntrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(classCastException0);
        }
    }

    public static boolean hc(Object object0) {
    }

    public static Set hd(Object object0) {
    }

    public static Set he(Object object0) {
        try {
            return (Set)object0;
        }
        catch(ClassCastException classCastException0) {
            throw TypeIntrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(classCastException0);
        }
    }

    public static boolean hf(Object object0) {
    }

    public static Map hg(Object object0) {
    }

    public static Map hh(Object object0) {
    }

    public static boolean hi(Object object0) {
    }

    public static Map.Entry hj(Object object0) {
    }

    public static Map.Entry hk(Object object0) {
    }

    public static int hl(Object object0) {
    }
}

