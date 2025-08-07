package com.dji.industry.pilot.flightbase.setting.accessory.speaker.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.uikit.dialog.BasePopupWindow;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;

public class SpeakerInfoView extends ConstraintLayout implements View.OnClickListener, KeyView {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Action extends Enum {
        public static final enum Action RECORD;
        public static final enum Action UPLOAD;
        private static final Action[] dMW;

        static {
        }

        private Action(String s, int v) {
        }

        public static Action valueOf(String s) {
        }

        public static Action[] values() {
        }
    }

    public interface Callback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action arg1);
    }

    private PopupWindow cns;
    private Callback dMR;
    private DJIKey dMS;
    private DJIKey dMT;
    private int dMU;
    private int dMV;
    private KeyPresenter drg;
    Button mAddBtn;
    TextView mStorageView;

    public SpeakerInfoView(Context context0) {
    }

    public SpeakerInfoView(Context context0, AttributeSet attributeSet0) {
    }

    public SpeakerInfoView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void SP() {
        View view0 = LayoutInflater.from(this.getContext()).inflate(0x7F0D025E, null);  // layout:popup_speaker_add_actions
        this.cns = new BasePopupWindow(view0, -2, -2, true);
        this.cns.setBackgroundDrawable(new ColorDrawable(0));
        view0.findViewById(0x7F0A0E51).setOnClickListener(this);  // id:speaker_add_record_btn
        view0.findViewById(0x7F0A0E52).setOnClickListener(this);  // id:speaker_add_upload_btn
    }

    private void aAS() {
    }

    public void aAT() {
    }

    public Callback getCallback() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setCallback(Callback speakerInfoView$Callback0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

