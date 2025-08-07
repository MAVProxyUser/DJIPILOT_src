package com.dji.industry.pilot.flighthub.center.fragment.team.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.Unbinder;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.flighthub.center.fragment.team.model.JsTeamModel;

public class FlightHubDropTeamView extends ConstraintLayout {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type FAILURE;
        public static final enum Type SUCCESS;
        private static final Type[] eyA;

        static {
        }

        private Type(String s, int v) {
        }

        public static Type valueOf(String s) {
            return (Type)Enum.valueOf(Type.class, s);
        }

        public static Type[] values() {
        }
    }

    private View bOP;
    private Type eyy;
    private JsTeamModel eyz;
    TextView mContentTv;
    ImageView mLogoImg;
    private Unbinder mUnbinder;

    public FlightHubDropTeamView(Context context0) {
    }

    public FlightHubDropTeamView(Context context0, AttributeSet attributeSet0) {
    }

    public FlightHubDropTeamView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.initView();
    }

    public FlightHubDropTeamView(Context context0, Type flightHubDropTeamView$Type0, JsTeamModel jsTeamModel0) {
    }

    private void aPl() {
    }

    private void aPm() {
        this.mLogoImg.setImageResource(0x7F080340);  // drawable:hp_sc_error
        this.mContentTv.setText(AndUtil.iY(0x7F1106B0));  // string:fh_drop_from_team_error "Failed to exit team."
    }

    private void initView() {
    }

    public void setContent(String s) {
        TextView textView0 = this.mContentTv;
        if(textView0 != null) {
            textView0.setText(s);
        }
    }
}

