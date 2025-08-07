package androidx.paging;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

final class PagedStorage extends AbstractList {
    interface Callback {
        void Illlllllllll(int arg1, int arg2);

        void Illllllllllll(int arg1, int arg2);

        void Illlllllllllll(int arg1, int arg2);

        void Wwwwwwwwwwwwwwwww(int arg1, int arg2, int arg3);

        void Wwwwwwwwwwwwwwwwww(int arg1, int arg2, int arg3);

        void aq(int arg1);

        void ar(int arg1);

        void lE();

        void lF();
    }

    private final ArrayList Nt;
    private int ayA;
    private int ayB;
    private int ayC;
    private int ayD;
    private int ayE;
    private int ayi;
    private static final List ayx;
    private int ayy;
    private int ayz;

    static {
        PagedStorage.ayx = new ArrayList();
    }

    PagedStorage() {
    }

    PagedStorage(int v, List list0, int v1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, list0, v1, 0);
    }

    private PagedStorage(PagedStorage pagedStorage0) {
    }

    public boolean Illll(int v, int v1) {
    }

    void Illlll(int v, int v1) {
    }

    boolean Illllll(int v, int v1) {
    }

    boolean Illlllll(int v, int v1) {
    }

    boolean Wwwwwwwwwwwwwww(int v, int v1, int v2) {
        return this.ayB + v2 > v && this.Nt.size() > 1 && this.ayB >= v1;
    }

    private boolean Wwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, int v1, int v2, int v3, Callback pagedStorage$Callback0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Callback pagedStorage$Callback0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1, Callback pagedStorage$Callback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, Callback pagedStorage$Callback0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, int v1, int v2, int v3, Callback pagedStorage$Callback0) {
        int v4 = (list0.size() + (v3 - 1)) / v3;
        for(int v5 = 0; v5 < v4; ++v5) {
            int v6 = v5 * v3;
            List list1 = list0.subList(v6, Math.min(list0.size(), (v5 + 1) * v3));
            if(v5 == 0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, list1, list0.size() + v1 - list1.size(), v2);
            }
            else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v6 + v, list1, null);
            }
        }
        pagedStorage$Callback0.aq(this.size());
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, int v1, int v2, Callback pagedStorage$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, Callback pagedStorage$Callback0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Callback pagedStorage$Callback0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1, Callback pagedStorage$Callback0) {
    }

    @Override
    public Object get(int v) {
    }

    int getLoadedCount() {
    }

    int getPageCount() {
    }

    int lQ() {
        return this.ayA;
    }

    PagedStorage ma() {
    }

    boolean mb() {
    }

    int mc() {
    }

    int md() {
    }

    int me() {
    }

    int mf() {
    }

    int mg() {
        return this.ayD;
    }

    int mh() {
    }

    int mi() {
    }

    int mj() {
        int v = this.ayz;
        for(int v1 = this.Nt.size() - 1; v1 >= 0; --v1) {
            List list0 = (List)this.Nt.get(v1);
            if(list0 != null && list0 != PagedStorage.ayx) {
                return v;
            }
            v += this.ayi;
        }
        return v;
    }

    Object mk() {
        return ((List)this.Nt.get(0)).get(0);
    }

    Object ml() {
    }

    @Override
    public int size() {
        return this.ayy + this.ayC + this.ayz;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("leading " + this.ayy + ", storage " + this.ayC + ", trailing " + this.md());
        for(int v = 0; v < this.Nt.size(); ++v) {
            stringBuilder0.append(" ");
            stringBuilder0.append(this.Nt.get(v));
        }
        return stringBuilder0.toString();
    }
}

