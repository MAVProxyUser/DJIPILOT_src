package dji.ui.model.base;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public abstract class BaseWidgetAppearances {
    private float hXX;
    private final float mLM;

    public int Vg(int v) {
        ViewAppearance viewAppearance0 = this.ebz();
        return v * viewAppearance0.getWidth() / viewAppearance0.getHeight();
    }

    public int Vh(int v) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Appearance appearance0) {
    }

    public View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutInflater layoutInflater0, ViewGroup viewGroup0) {
        return layoutInflater0.inflate(this.ebz().ebu(), viewGroup0);
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Appearance appearance0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Appearance appearance0) {
    }

    public float dXV() {
    }

    public void dz(int v, int v1) {
    }

    public abstract Appearance[] ebE();

    protected abstract ViewAppearance ebz();
}

