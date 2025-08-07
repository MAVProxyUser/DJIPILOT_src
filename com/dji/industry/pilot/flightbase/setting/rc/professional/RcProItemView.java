package com.dji.industry.pilot.flightbase.setting.rc.professional;

import android.content.Context;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import androidx.appcompat.widget.AppCompatTextView;
import antistatic.spinnerwheel.AbstractWheel;
import antistatic.spinnerwheel.OnWheelChangedListener;
import antistatic.spinnerwheel.OnWheelScrollListener;
import antistatic.spinnerwheel.WheelVerticalView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import com.dji.industry.pilot.data.model.PayloadWidgetModel.TypeEnum;
import com.dji.industry.pilot.data.repository.RemoteControllerDataRepository;
import com.dji.industry.pilot.data.service.config.ServiceConfig;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.model.AircraftModel;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.flightbase.setting.rc.professional.model.RcProFunctionHelper;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.dji.industry.pilot.view.CommonLoadingDialog;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.flightcontroller.GPIOWorkModeOnBoard;
import dji.common.flightcontroller.IOMode;
import dji.common.payload.PayloadWidget;
import dji.common.product.Model;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class RcProItemView extends AppCompatTextView implements DialogInterface.OnDismissListener, View.OnClickListener, AdapterView.OnItemClickListener, OnWheelChangedListener, OnWheelScrollListener, KeyView {
    class MapKeyComparator implements Comparator {
        final RcProItemView epS;

        MapKeyComparator(RcProItemView rcProItemView0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Integer integer1) {
            return integer0.compareTo(integer1);
        }

        @Override
        public int compare(Object object0, Object object1) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Integer)object0), ((Integer)object1));
        }
    }

    RemoteControllerRepository cNd;
    private RemoteControllerMode dLK;
    private Model dqS;
    private KeyPresenter drg;
    private DJIKey dvq;
    private ButtonAction efR;
    private DJIKey egy;
    private String eiU;
    private ButtonConfiguration eoB;
    private CommonLoadingDialog eoC;
    private String[] epA;
    private CustomizableButton epB;
    private boolean epC;
    private boolean epD;
    private PayloadWidget[] epE;
    private PayloadWidget[] epF;
    private PayloadWidget[] epG;
    private String[] epH;
    private Map epI;
    private Map epJ;
    private SparseArray epK;
    private SparseArray epL;
    private ButtonAction[] epM;
    private ButtonAction[] epN;
    private ButtonAction[] epO;
    private boolean epP;
    private String[] epQ;
    private AircraftModel epR;
    private DJIKey epl;
    private DJIKey epm;
    private DJIKey epn;
    private DJIKey epo;
    private DJIKey epp;
    private DJIKey epq;
    private DJIKey epr;
    private static final int eps;
    private String ept;
    private String[] epu;
    private IntervalWheelAdapter epv;
    private IntervalWheelAdapter epw;
    private WheelVerticalView epx;
    private WheelVerticalView epy;
    private RcProSetFuncMapDialog epz;
    AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;

    public RcProItemView(Context context0) {
    }

    public RcProItemView(Context context0, AttributeSet attributeSet0) {
    }

    public RcProItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Ccccccc(Boolean boolean0) throws Exception {
    }

    private void SY() {
    }

    private Map Wwwwwwwwwwwwwwwww(Map map0) {
        if(map0 != null && !map0.isEmpty()) {
            Map map1 = new TreeMap(new MapKeyComparator(this));
            map1.putAll(map0);
            return map1;
        }
        return null;
    }

    private void Wwwwwwwwwwwwwwwwww(Map map0) {
    }

    public void Wwwwwwwwwwwwwwwwwww(Map map0) {
    }

    private Collection Wwwwwwwwwwwwwwwwwwwwwwwwwww(CustomizableButton professionalRC$CustomizableButton0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomizableButton professionalRC$CustomizableButton0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomizableButton professionalRC$CustomizableButton0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonAction professionalRC$ButtonAction0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomizableButton professionalRC$CustomizableButton0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonAction professionalRC$ButtonAction0) {
        ButtonAction[] arr_professionalRC$ButtonAction = this.epO;
        if(arr_professionalRC$ButtonAction == null) {
            return -1;
        }
        int v1 = 0;
        for(int v = 0; v < arr_professionalRC$ButtonAction.length; ++v) {
            if(arr_professionalRC$ButtonAction[v].value() == professionalRC$ButtonAction0.value()) {
                return v1;
            }
            ++v1;
        }
        return -1;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeEnum payloadWidgetModel$TypeEnum0) {
        return payloadWidgetModel$TypeEnum0 == TypeEnum.SEEK_BAR || payloadWidgetModel$TypeEnum0 == TypeEnum.INPUT_VIEW;
    }

    @Override  // antistatic.spinnerwheel.OnWheelScrollListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractWheel abstractWheel0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonAction[] arr_professionalRC$ButtonAction, ButtonAction professionalRC$ButtonAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, ButtonAction[] arr_professionalRC$ButtonAction) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonAction[][] arr2_professionalRC$ButtonAction) {
        ArrayList arrayList0 = new ArrayList();
        int v2 = 0;
        for(int v1 = 0; v1 < arr2_professionalRC$ButtonAction.length; ++v1) {
            if(arr2_professionalRC$ButtonAction[v1].length != 0) {
                this.epK.put(v2, arr2_professionalRC$ButtonAction[v1]);
                this.epL.put(v2, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr2_professionalRC$ButtonAction[v1]));
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v2), arr2_professionalRC$ButtonAction[v1]);
                arrayList0.add(this.epu[v1]);
                ++v2;
            }
        }
        if(arrayList0.size() < 1) {
            return;
        }
        String[] arr_s = new String[arrayList0.size()];
        for(int v = 0; v < arr_s.length; ++v) {
            arr_s[v] = (String)arrayList0.get(v);
        }
        this.epu = arr_s;
    }

    private ButtonAction[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonAction[] arr_professionalRC$ButtonAction, CustomizableButton professionalRC$CustomizableButton0) {
        if(arr_professionalRC$ButtonAction != null && arr_professionalRC$ButtonAction.length > 0) {
            ArrayList arrayList0 = new ArrayList();
            Collections.addAll(arrayList0, arr_professionalRC$ButtonAction);
            Collection collection0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(professionalRC$CustomizableButton0);
            if(collection0 != null) {
                arrayList0.removeAll(collection0);
            }
            return (ButtonAction[])arrayList0.toArray(new ButtonAction[0]);
        }
        return arr_professionalRC$ButtonAction;
    }

    private String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonAction[] arr_professionalRC$ButtonAction) {
    }

    @Override  // antistatic.spinnerwheel.OnWheelScrollListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractWheel abstractWheel0) {
    }

    @Override  // antistatic.spinnerwheel.OnWheelChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractWheel abstractWheel0, int v, int v1) {
    }

    RemoteControllerDataRepository aKX() {
        return (RemoteControllerDataRepository)this.cNd;
    }

    private void aLb() {
    }

    public void aLl() {
        String s;
        if(this.epB == CustomizableButton.RS) {
            s = "RS";
        }
        else if(this.epB == CustomizableButton.LS) {
            s = "LS";
        }
        else {
            s = this.epB == null ? "" : this.epB.toString();
        }
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.efR)) {
            int v = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.efR);
            if((this.epP) && v != -1) {
                this.setText(this.epQ[v] + "(" + s + ")");
                return;
            }
            this.setText(((String)this.epJ.get(this.efR)) + " (" + s + ")");
            return;
        }
        this.setText("Undefined (" + s + ")");
    }

    private void aLm() {
    }

    private void aLn() {
    }

    private void aLo() {
    }

    private PayloadWidget[] aLp() {
    }

    private void aLq() {
        this.epC = (this.drg.getValue(this.epq) == Boolean.TRUE || this.drg.getValue(this.epr) == Boolean.TRUE) && (this.drg.getValue(this.egy).equals("Cendence SDR Remote Controller"));
        if(!this.epC && !this.epD) {
            this.fG(false);
            return;
        }
        this.fG(true);
    }

    private void aLr() {
    }

    private void asD() {
    }

    public void fG(boolean z) {
    }

    public Model getModel() {
    }

    private void init() {
        ButtonAction[][] arr2_professionalRC$ButtonAction;
        ButtonAction[] arr_professionalRC$ButtonAction5;
        ButtonAction[] arr_professionalRC$ButtonAction4;
        ButtonAction[] arr_professionalRC$ButtonAction3;
        ButtonAction[] arr_professionalRC$ButtonAction2;
        ButtonAction[] arr_professionalRC$ButtonAction1;
        if(this.isInEditMode()) {
            return;
        }
        if(this.efR == null) {
            this.efR = ButtonAction.NOT_DEFINED;
        }
        this.epu = this.getContext().getResources().getStringArray(0x7F030095);  // array:setting_ui_rcpro_function_class
        ButtonAction[] arr_professionalRC$ButtonAction = RcProFunctionHelper.eqw;
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epB)) {
            arr_professionalRC$ButtonAction1 = RcProFunctionHelper.eqp;
            arr_professionalRC$ButtonAction2 = RcProFunctionHelper.eqq;
            arr_professionalRC$ButtonAction3 = RcProFunctionHelper.eqr;
            arr_professionalRC$ButtonAction4 = RcProFunctionHelper.eqs;
            arr_professionalRC$ButtonAction5 = RcProFunctionHelper.eqt;
            this.epN = RcProFunctionHelper.eqv;
        }
        else {
            arr_professionalRC$ButtonAction1 = RcProFunctionHelper.eqh;
            arr_professionalRC$ButtonAction2 = RcProFunctionHelper.eqi;
            arr_professionalRC$ButtonAction3 = RcProFunctionHelper.eqj;
            arr_professionalRC$ButtonAction4 = ServiceConfig.isLDMEnabled() ? RcProFunctionHelper.eql : RcProFunctionHelper.eqk;
            arr_professionalRC$ButtonAction5 = RcProFunctionHelper.eqm;
            this.epN = RcProFunctionHelper.eqn;
        }
        if(this.getModel() != null && (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epB))) {
            ButtonAction[] arr_professionalRC$ButtonAction6 = new ButtonAction[arr_professionalRC$ButtonAction5.length + 1];
            System.arraycopy(arr_professionalRC$ButtonAction5, 0, arr_professionalRC$ButtonAction6, 0, arr_professionalRC$ButtonAction5.length);
            arr_professionalRC$ButtonAction6[arr_professionalRC$ButtonAction6.length - 1] = ButtonAction.Vision1;
            arr_professionalRC$ButtonAction5 = arr_professionalRC$ButtonAction6;
        }
        ButtonAction[] arr_professionalRC$ButtonAction7 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_professionalRC$ButtonAction1, this.epB);
        ButtonAction[] arr_professionalRC$ButtonAction8 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_professionalRC$ButtonAction2, this.epB);
        ButtonAction[] arr_professionalRC$ButtonAction9 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_professionalRC$ButtonAction3, this.epB);
        ButtonAction[] arr_professionalRC$ButtonAction10 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_professionalRC$ButtonAction5, this.epB);
        this.epN = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epN, this.epB);
        if(!this.epP) {
            arr2_professionalRC$ButtonAction = new ButtonAction[][]{arr_professionalRC$ButtonAction, arr_professionalRC$ButtonAction7, arr_professionalRC$ButtonAction8, arr_professionalRC$ButtonAction9, arr_professionalRC$ButtonAction4, arr_professionalRC$ButtonAction10, this.epN};
        }
        else if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epB)) {
            this.epu = this.getContext().getResources().getStringArray(0x7F030099);  // array:setting_ui_rcpro_function_class_5
            arr2_professionalRC$ButtonAction = new ButtonAction[][]{arr_professionalRC$ButtonAction, this.epO};
        }
        else {
            this.epu = this.getContext().getResources().getStringArray(0x7F030097);  // array:setting_ui_rcpro_function_class_3
            arr2_professionalRC$ButtonAction = new ButtonAction[][]{arr_professionalRC$ButtonAction, arr_professionalRC$ButtonAction7, arr_professionalRC$ButtonAction8, arr_professionalRC$ButtonAction9, arr_professionalRC$ButtonAction4, arr_professionalRC$ButtonAction10, this.epO, this.epN};
        }
        this.epJ.put(ButtonAction.NOT_DEFINED, "Undefined");
        ButtonAction[] arr_professionalRC$ButtonAction11 = ButtonAction.values();
        for(int v = 0; v < arr_professionalRC$ButtonAction11.length; ++v) {
            ButtonAction professionalRC$ButtonAction0 = arr_professionalRC$ButtonAction11[v];
            String[] arr_s = this.epA;
            if(professionalRC$ButtonAction0.value() < arr_s.length) {
                this.epJ.put(professionalRC$ButtonAction0, arr_s[professionalRC$ButtonAction0.value()]);
            }
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr2_professionalRC$ButtonAction);
        this.aLl();
        this.setOnClickListener(this);
        this.epR = this.mAircraftInteractor.acj();
        this.dLK = GlobalParamsManager.getInstance().agy();
    }

    public static void lambda$CIZhlYL2b_aQLdiNniRPYLfUD2Y(RcProItemView rcProItemView0, Boolean boolean0) {
    }

    public static void lambda$DtyLXeaWXZ0tHxSdHEcHaYo_Tsc(Boolean boolean0) {
    }

    public static void lambda$hLpD9mBDY4u93yLpAH4jfVafhDg(RcProItemView rcProItemView0) {
    }

    @Override  // android.widget.TextView
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            RxBusUtil.register(this);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStart();
        }
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // android.content.DialogInterface$OnDismissListener
    public void onDismiss(DialogInterface dialogInterface0) {
    }

    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
    }

    public void onEventRcProUserBean(ButtonConfiguration professionalRC$ButtonConfiguration0) {
    }

    @Subscribe(tags = {@Tag("tag_setting_onboard_io_model")}, thread = EventThread.MAIN_THREAD)
    public void onEventReceiveSettingIoModel(IOStatesOnBoard iOStatesOnBoard0) {
        if(iOStatesOnBoard0 != null) {
            this.epM = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epB) ? RcProFunctionHelper.equ : RcProFunctionHelper.eqo;
            int v = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epB);
            if(iOStatesOnBoard0.getIoMode() != IOMode.PWM) {
                v = iOStatesOnBoard0.getIoMode() != IOMode.GPIO || iOStatesOnBoard0.WC() != GPIOWorkModeOnBoard.PUSH_PULL_OUTPUT ? 0 : v ^ 1;
            }
            if(v) {
                this.pv(iOStatesOnBoard0.getIndex());
                if(this.epM != null && this.epM.length > 0) {
                    if((this.epP) && this.epO == null) {
                        this.epu = this.getContext().getResources().getStringArray(0x7F030098);  // array:setting_ui_rcpro_function_class_4
                        this.epK.put(6, this.epM);
                        this.epL.put(6, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epM));
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(6), this.epM);
                        this.epK.put(7, this.epO);
                        this.epL.put(7, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epO));
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(7), this.epO);
                        this.epK.put(8, this.epN);
                        this.epL.put(8, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epN));
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(8), this.epN);
                    }
                    else {
                        this.epu = this.getContext().getResources().getStringArray(0x7F030096);  // array:setting_ui_rcpro_function_class_2
                        this.epK.put(6, this.epM);
                        this.epL.put(6, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epM));
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(6), this.epM);
                        this.epK.put(7, this.epN);
                        this.epL.put(7, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epN));
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(7), this.epN);
                    }
                    this.aLl();
                }
            }
        }
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
    }

    private void pv(int v) {
        switch(v) {
            case 0: {
                this.epM = new ButtonAction[]{ButtonAction.OnBoardInterfaceZero};
                return;
            }
            case 1: {
                this.epM = new ButtonAction[]{ButtonAction.OnBoardInterfaceOne};
                return;
            }
            case 2: {
                this.epM = new ButtonAction[]{ButtonAction.OnBoardInterfaceTwo};
                return;
            }
            case 3: {
                this.epM = new ButtonAction[]{ButtonAction.OnBoardInterfaceThree};
                return;
            }
            case 4: {
                this.epM = new ButtonAction[]{ButtonAction.OnBoardInterfaceFour};
                return;
            }
            default: {
                this.epM = null;
                return;
            }
        }
    }

    public void setCurrentFunctionID(ButtonAction professionalRC$ButtonAction0) {
        if(this.efR != professionalRC$ButtonAction0) {
            this.efR = professionalRC$ButtonAction0;
            this.aLl();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

