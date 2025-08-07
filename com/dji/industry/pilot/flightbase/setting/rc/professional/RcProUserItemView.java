package com.dji.industry.pilot.flightbase.setting.rc.professional;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RelativeLayout;
import com.hwangjr.rxbus.RxBus;

public class RcProUserItemView extends RelativeLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Event extends Enum {
        public static final enum Event SELECTED;
        public static final enum Event UNSELECTED;
        private static final Event[] eqb;

        static {
        }

        private Event(String s, int v) {
        }

        public static Event valueOf(String s) {
        }

        public static Event[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Mode extends Enum {
        public static final enum Mode EDIT;
        public static final enum Mode NONE;
        public static final enum Mode SELECT;
        public static final enum Mode VIEW;
        private static final Mode[] eqc;

        static {
        }

        private Mode(String s, int v) {
        }

        public static Mode valueOf(String s) {
        }

        public static Mode[] values() {
        }
    }

    private EditText epX;
    private CheckBox epY;
    private Mode epZ;
    private String eqa;

    public RcProUserItemView(Context context0, AttributeSet attributeSet0) {
    }

    public void aLc() {
    }

    public void aLs() {
    }

    public void aLt() {
    }

    public Mode getMode() {
    }

    public String getOldUsername() {
    }

    public boolean getSelected() {
    }

    public String getUsername() {
    }

    private void init() {
    }

    @Override  // android.widget.CompoundButton$OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
        RxBus.aWN().post((z ? Event.SELECTED : Event.UNSELECTED));
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    public void setMode(Mode rcProUserItemView$Mode0) {
    }

    public void setUsername(String s) {
        if(s != null && !s.equals("")) {
            this.epZ = Mode.VIEW;
            this.epX.setText(s);
            this.eqa = s;
        }
        else {
            this.epZ = Mode.NONE;
        }
        this.updateView();
    }

    private void updateView() {
    }
}

