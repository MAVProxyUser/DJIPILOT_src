package androidx.fragment.app;

import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;

final class BackStackRecord extends FragmentTransaction implements BackStackEntry, OpGenerator {
    static final class Op {
        Fragment amS;
        int amT;
        int amU;
        int amV;
        int amW;
        int cmd;

        Op() {
        }

        Op(int v, Fragment fragment0) {
        }
    }

    static final String TAG;
    ArrayList amA;
    int amB;
    int amC;
    int amD;
    int amE;
    int amF;
    int amG;
    boolean amH;
    boolean amI;
    boolean amJ;
    int amK;
    CharSequence amL;
    int amM;
    CharSequence amN;
    ArrayList amO;
    ArrayList amP;
    boolean amQ;
    ArrayList amR;
    final FragmentManagerImpl amp;
    static final int amq;
    static final int amr;
    static final int ams;
    static final int amt;
    static final int amu;
    static final int amv;
    static final int amw;
    static final int amx;
    static final int amy;
    static final int amz;
    int mIndex;
    String mName;

    public BackStackRecord(FragmentManagerImpl fragmentManagerImpl0) {
    }

    void IIl(boolean z) {
    }

    int IIll(boolean z) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction IIlll(boolean z) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction IIllll(boolean z) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Illllllllllllllllll(int v, int v1) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction J(int v) {
        this.amF = v;
        return this;
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction K(int v) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Kkk(String s) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Kkkkkkkkkkkk(CharSequence charSequence0) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Kkkkkkkkkkkkk(CharSequence charSequence0) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction M(int v) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction N(int v) {
    }

    void O(int v) {
    }

    boolean P(int v) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Op backStackRecord$Op0) {
    }

    Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, Fragment fragment0) {
        for(int v = 0; v < this.amA.size(); ++v) {
            Op backStackRecord$Op0 = (Op)this.amA.get(v);
            switch(backStackRecord$Op0.cmd) {
                case 3: 
                case 6: {
                    arrayList0.add(backStackRecord$Op0.amS);
                    break;
                }
                case 1: 
                case 7: {
                    arrayList0.remove(backStackRecord$Op0.amS);
                    break;
                }
                case 8: {
                    fragment0 = null;
                    break;
                }
                case 9: {
                    fragment0 = backStackRecord$Op0.amS;
                }
            }
        }
        return fragment0;
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Fragment fragment0) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Fragment fragment0, String s) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Fragment fragment0, String s, int v1) {
    }

    Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, Fragment fragment0) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Fragment fragment0) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Fragment fragment0, String s) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, String s) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Op backStackRecord$Op0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnStartEnterTransitionListener fragment$OnStartEnterTransitionListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, PrintWriter printWriter0, boolean z) {
        String s1;
        if(z) {
            printWriter0.print(s);
            printWriter0.print("mName=");
            printWriter0.print(this.mName);
            printWriter0.print(" mIndex=");
            printWriter0.print(this.mIndex);
            printWriter0.print(" mCommitted=");
            printWriter0.println(this.amJ);
            if(this.amF != 0) {
                printWriter0.print(s);
                printWriter0.print("mTransition=#");
                printWriter0.print(Integer.toHexString(this.amF));
                printWriter0.print(" mTransitionStyle=#");
                printWriter0.println(Integer.toHexString(this.amG));
            }
            if(this.amB != 0 || this.amC != 0) {
                printWriter0.print(s);
                printWriter0.print("mEnterAnim=#");
                printWriter0.print(Integer.toHexString(this.amB));
                printWriter0.print(" mExitAnim=#");
                printWriter0.println(Integer.toHexString(this.amC));
            }
            if(this.amD != 0 || this.amE != 0) {
                printWriter0.print(s);
                printWriter0.print("mPopEnterAnim=#");
                printWriter0.print(Integer.toHexString(this.amD));
                printWriter0.print(" mPopExitAnim=#");
                printWriter0.println(Integer.toHexString(this.amE));
            }
            if(this.amK != 0 || this.amL != null) {
                printWriter0.print(s);
                printWriter0.print("mBreadCrumbTitleRes=#");
                printWriter0.print(Integer.toHexString(this.amK));
                printWriter0.print(" mBreadCrumbTitleText=");
                printWriter0.println(this.amL);
            }
            if(this.amM != 0 || this.amN != null) {
                printWriter0.print(s);
                printWriter0.print("mBreadCrumbShortTitleRes=#");
                printWriter0.print(Integer.toHexString(this.amM));
                printWriter0.print(" mBreadCrumbShortTitleText=");
                printWriter0.println(this.amN);
            }
        }
        if(!this.amA.isEmpty()) {
            printWriter0.print(s);
            printWriter0.println("Operations:");
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append(s);
            stringBuilder0.append("    ");
            int v = this.amA.size();
            for(int v1 = 0; v1 < v; ++v1) {
                Op backStackRecord$Op0 = (Op)this.amA.get(v1);
                switch(backStackRecord$Op0.cmd) {
                    case 0: {
                        s1 = "NULL";
                        break;
                    }
                    case 1: {
                        s1 = "ADD";
                        break;
                    }
                    case 2: {
                        s1 = "REPLACE";
                        break;
                    }
                    case 3: {
                        s1 = "REMOVE";
                        break;
                    }
                    case 4: {
                        s1 = "HIDE";
                        break;
                    }
                    case 5: {
                        s1 = "SHOW";
                        break;
                    }
                    case 6: {
                        s1 = "DETACH";
                        break;
                    }
                    case 7: {
                        s1 = "ATTACH";
                        break;
                    }
                    case 8: {
                        s1 = "SET_PRIMARY_NAV";
                        break;
                    }
                    case 9: {
                        s1 = "UNSET_PRIMARY_NAV";
                        break;
                    }
                    default: {
                        s1 = "cmd=" + backStackRecord$Op0.cmd;
                    }
                }
                printWriter0.print(s);
                printWriter0.print("  Op #");
                printWriter0.print(v1);
                printWriter0.print(": ");
                printWriter0.print(s1);
                printWriter0.print(" ");
                printWriter0.println(backStackRecord$Op0.amS);
                if(z) {
                    if(backStackRecord$Op0.amT != 0 || backStackRecord$Op0.amU != 0) {
                        printWriter0.print(s);
                        printWriter0.print("enterAnim=#");
                        printWriter0.print(Integer.toHexString(backStackRecord$Op0.amT));
                        printWriter0.print(" exitAnim=#");
                        printWriter0.println(Integer.toHexString(backStackRecord$Op0.amU));
                    }
                    if(backStackRecord$Op0.amV != 0 || backStackRecord$Op0.amW != 0) {
                        printWriter0.print(s);
                        printWriter0.print("popEnterAnim=#");
                        printWriter0.print(Integer.toHexString(backStackRecord$Op0.amV));
                        printWriter0.print(" popExitAnim=#");
                        printWriter0.println(Integer.toHexString(backStackRecord$Op0.amW));
                    }
                }
            }
        }
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, int v, int v1) {
    }

    @Override  // androidx.fragment.app.FragmentManagerImpl$OpGenerator
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1) {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public int commit() {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public int commitAllowingStateLoss() {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public void commitNow() {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public void commitNowAllowingStateLoss() {
    }

    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, printWriter0, true);
    }

    @Override  // androidx.fragment.app.FragmentManager$BackStackEntry
    public CharSequence getBreadCrumbShortTitle() {
        return this.amM == 0 ? this.amN : this.amp.mHost.getContext().getText(this.amM);
    }

    @Override  // androidx.fragment.app.FragmentManager$BackStackEntry
    public int getBreadCrumbShortTitleRes() {
        return this.amM;
    }

    @Override  // androidx.fragment.app.FragmentManager$BackStackEntry
    public CharSequence getBreadCrumbTitle() {
    }

    @Override  // androidx.fragment.app.FragmentManager$BackStackEntry
    public int getBreadCrumbTitleRes() {
    }

    @Override  // androidx.fragment.app.FragmentManager$BackStackEntry
    public int getId() {
    }

    @Override  // androidx.fragment.app.FragmentManager$BackStackEntry
    public String getName() {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public boolean isAddToBackStackAllowed() {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public boolean isEmpty() {
        return this.amA.isEmpty();
    }

    boolean isPostponed() {
    }

    @Override  // androidx.fragment.app.FragmentTransaction
    public FragmentTransaction jK() {
    }

    public void jL() {
        ArrayList arrayList0 = this.amR;
        if(arrayList0 != null) {
            int v1 = arrayList0.size();
            for(int v = 0; v < v1; ++v) {
                ((Runnable)this.amR.get(v)).run();
            }
            this.amR = null;
        }
    }

    void jM() {
    }

    public int jN() {
        return this.amF;
    }

    public int jO() {
    }

    @Override
    public String toString() {
    }
}

