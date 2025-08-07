package dji.ui.model.base;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

public abstract class BaseDynamicWidgetAppearances extends BaseWidgetAppearances {
    private float hXX;
    private Appearance[] mLI;
    private ViewAppearance mLJ;
    private int mLK;
    private int mLL;
    private ArrayList mss;
    private View view;

    private Appearance Vf(int v) {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public int Vg(int v) {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public int Vh(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Appearance appearance0, Appearance appearance1) {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Appearance appearance0) {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutInflater layoutInflater0, ViewGroup viewGroup0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Appearance appearance0, Appearance appearance1) {
        return appearance0 == null ? appearance1.ebv() - this.ebz().ebv() + appearance1.getWidth() : appearance1.ebv() - (appearance0.ebv() + appearance0.getWidth()) + appearance1.getWidth();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, Appearance appearance0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Appearance[][] arr2_appearance, boolean z) {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Appearance appearance0) {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Appearance appearance0) {
    }

    public abstract void dD(float arg1);

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public float dXV() {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public void dz(int v, int v1) {
        ViewAppearance viewAppearance0 = this.ebz();
        int v2 = viewAppearance0.getWidth();
        float f = ((float)v1) * 1.0f / ((float)viewAppearance0.getHeight());
        float f1 = ((float)v) * 1.0f / ((float)v2);
        this.hXX = (f < f1) ? f : f1;
        this.dD(this.hXX);
    }

    public abstract float ebA();

    protected ViewAppearance ebB() {
        return null;
    }

    private void ebC() {
    }

    protected ViewAppearance ebD() {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public abstract Appearance[] ebE();

    public ArrayList ebF() {
    }

    private void ebG() {
    }

    protected Appearance[][] ebH() {
    }

    protected Appearance[][] ebI() {
    }

    public boolean ebJ() {
    }

    public void ebK() {
    }

    public Appearance[] ebL() {
    }

    private void ebM() {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public abstract ViewAppearance ebz();
}

