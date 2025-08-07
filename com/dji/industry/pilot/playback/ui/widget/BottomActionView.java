package com.dji.industry.pilot.playback.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.uikit.menu.ActionMenu;
import java.util.Map;

public class BottomActionView extends ConstraintLayout {
    public interface Callback {
        void Wwwwwwwwwwwwwwwwwwww(MenuItem arg1);

        void Wwwwwwwwwwwwwwwwwwwwwww(Menu arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwww(Menu arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwww(Menu arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class MenuLocation extends Enum {
        public static final enum MenuLocation gkS;
        public static final enum MenuLocation gkT;
        public static final enum MenuLocation gkU;
        private static final MenuLocation[] gkV;

        static {
        }

        private MenuLocation(String s, int v) {
        }

        public static MenuLocation valueOf(String s) {
        }

        public static MenuLocation[] values() {
        }
    }

    private Map ceV;
    private SupportMenuInflater gkK;
    private ActionMenu gkL;
    private ActionMenu gkM;
    private ActionMenu gkN;
    private LinearLayout gkO;
    private LinearLayout gkP;
    private LinearLayout gkQ;
    private Callback gkR;

    public BottomActionView(Context context0) {
    }

    public BottomActionView(Context context0, AttributeSet attributeSet0) {
    }

    public BottomActionView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkkkkkkkk(int v, int v1, int v2) {
        this.gkO.removeAllViews();
        this.gkP.removeAllViews();
        this.gkQ.removeAllViews();
        this.ceV.clear();
        this.gkL = new ActionMenu(this.getContext());
        this.gkM = new ActionMenu(this.getContext());
        this.gkN = new ActionMenu(this.getContext());
        if(v != 0) {
            this.getMenuInflater().inflate(v, this.gkL);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gkO, this.gkL, MenuLocation.gkS);
            this.Wwwwwwwwwwwwwwwwwwww(this.gkL);
        }
        if(v1 != 0) {
            this.getMenuInflater().inflate(v1, this.gkM);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gkP, this.gkM, MenuLocation.gkT);
            this.Wwwwwwwwwwwwwwwwwwww(this.gkM);
        }
        if(v2 != 0) {
            this.getMenuInflater().inflate(v2, this.gkN);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gkQ, this.gkN, MenuLocation.gkU);
        }
        this.Qn();
    }

    private void Qn() {
    }

    public void Qo() {
    }

    private void Wwwwwwwwwwwwwwwwwwww(Menu menu0) {
        for(int v = 0; v < menu0.size(); ++v) {
            MenuItem menuItem0 = menu0.getItem(v);
            View view0 = (View)this.ceV.get(menuItem0);
            if(view0 != null) {
                view0.setEnabled(menuItem0.isEnabled());
                view0.setAlpha((menuItem0.isEnabled() ? 1.0f : 0.5f));
                view0.setVisibility((menuItem0.isVisible() ? 0 : 8));
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearLayout linearLayout0, Menu menu0, MenuLocation bottomActionView$MenuLocation0) {
    }

    public Callback getCallback() {
    }

    private MenuInflater getMenuInflater() {
    }

    public static void lambda$vEEh-rO55lNqHOya7ctjdLcQdmk(BottomActionView bottomActionView0, MenuItem menuItem0, View view0) {
    }

    public void setCallback(Callback bottomActionView$Callback0) {
    }
}

