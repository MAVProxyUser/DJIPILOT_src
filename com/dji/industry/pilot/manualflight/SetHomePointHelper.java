package com.dji.industry.pilot.manualflight;

import android.content.Context;
import android.content.DialogInterface;
import android.location.Location;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.utils.GpsUtils;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonAlertDialog;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;

public class SetHomePointHelper {
    private Presenter eRi;
    private static SetHomePointHelper eVr;
    private CommonAlertDialog eVs;
    private CommonAlertDialog eVt;
    private CompositeDisposable mCompositeDisposable;
    private Context mContext;

    private SetHomePointHelper(Context context0, Presenter manualContract$Presenter0) {
    }

    private void Kkkkkkk(DialogInterface dialogInterface0) {
    }

    private void OO00000000(Integer integer0) throws Exception {
        float f = (float)(((int)integer0));
        String s = this.mContext.getString(0x7F1118B3, new Object[]{f, ((float)(f * 3.2808f))});  // string:setting_menu_flyc_homepoint_now_desc "Home Point will be set to the aircraft’s 
                                                                                                  // current position. It will return to this point at a minimum altitude of %1$.1fm(%2$.1fft) 
                                                                                                  // according to your Failsafe settings. Please follow the aircraft\'s position closely 
                                                                                                  // on the map."
        this.eVs.setContent(s);
        this.eVs.setTitle("Set current aircraft position as Home Point.");
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(Location location0) {

        class com.dji.industry.pilot.manualflight.SetHomePointHelper.6 implements Consumer {
            final SetHomePointHelper eVu;

            com.dji.industry.pilot.manualflight.SetHomePointHelper.6(SetHomePointHelper setHomePointHelper0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.manualflight.SetHomePointHelper.7 implements Consumer {
            final SetHomePointHelper eVu;

            com.dji.industry.pilot.manualflight.SetHomePointHelper.7(SetHomePointHelper setHomePointHelper0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.accept(((Throwable)object0));
            }

            public void accept(Throwable throwable0) throws Exception {
                this.eVu.aDy();
            }
        }

    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {

        class com.dji.industry.pilot.manualflight.SetHomePointHelper.3 implements Function {
            final SetHomePointHelper eVu;
            final double eVv;
            final double eVw;

            com.dji.industry.pilot.manualflight.SetHomePointHelper.3(SetHomePointHelper setHomePointHelper0, double f, double f1) {
            }

            public Integer Wwwwwwwwwwwwwwwwww(Location2D location2D0) throws Exception {
                int v = -1;
                if(location2D0 != null) {
                    double f = location2D0.getLatitude();
                    double f1 = location2D0.getLongitude();
                    if((GpsUtils.checkLatitude(f)) && (GpsUtils.checkLongitude(f1))) {
                        int v1 = (int)GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eVv, this.eVw, f, f1);
                        if(v1 <= 3000) {
                            v = v1;
                        }
                    }
                }
                return v;
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SetHomePointHelper setHomePointHelper0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SetHomePointHelper setHomePointHelper0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SetHomePointHelper setHomePointHelper0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SetHomePointHelper setHomePointHelper0, Location location0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Integer integer0, Location location0) {
        if(this.eVs == null) {
            this.eVs = new CommonAlertDialog(this.mContext);
        }
        this.eVs.Wwwwwwwwwwww(false, null);
        if(z) {
            String s = this.mContext.getString(0x7F1118B4, new Object[]{((float)(((float)(((int)integer0))) * 1.0f)), ((float)(((float)(((int)integer0))) * 3.2808f))});  // string:setting_menu_flyc_homepoint_other_desc "Setting the current RC location as 
                                                                                                                                                                          // the new home point. New home point is %1$.1f m (%2$.1f ft) from the previous one. 
                                                                                                                                                                          // Confirm change?"
            this.eVs.setContent(s);
            this.eVs.setTitle("Set RC Location as Home Point");
        }
        else {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eRi.adl().subscribe(new -..Lambda.SetHomePointHelper.L8AJqto_uvKsTYieYifWPtPG4lg(this)));
        }
        this.eVs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnClickListener(z, location0) {
            final boolean dTB;
            final Location dTC;
            final SetHomePointHelper eVu;

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
                if(this.dTB) {
                    SetHomePointHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eVu, this.dTC);
                    return;
                }
                SetHomePointHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eVu);
            }
        });
        this.eVs.setOnDismissListener(new -..Lambda.SetHomePointHelper.uFyjXkIWi4oTulHJQI6tIG7rJwA(this));
        if(this.eVs != null && !this.eVs.isShowing()) {
            this.eVs.show();
        }
    }

    private void aDx() {

        class com.dji.industry.pilot.manualflight.SetHomePointHelper.5 implements Consumer {
            final SetHomePointHelper eVu;

            com.dji.industry.pilot.manualflight.SetHomePointHelper.5(SetHomePointHelper setHomePointHelper0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void aDy() {
    }

    private void aDz() {
    }

    public void bcg() {

        class com.dji.industry.pilot.manualflight.SetHomePointHelper.1 implements Consumer {
            final Location dTC;
            final SetHomePointHelper eVu;

            com.dji.industry.pilot.manualflight.SetHomePointHelper.1(SetHomePointHelper setHomePointHelper0, Location location0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
                if(((int)integer0) == -1) {
                    SetHomePointHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eVu);
                    return;
                }
                this.eVu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, integer0, this.dTC);
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Illllllllllll(((Integer)object0));
            }
        }


        class com.dji.industry.pilot.manualflight.SetHomePointHelper.2 implements Consumer {
            final SetHomePointHelper eVu;

            com.dji.industry.pilot.manualflight.SetHomePointHelper.2(SetHomePointHelper setHomePointHelper0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    public void bch() {
    }

    public void destroy() {
    }

    public static SetHomePointHelper getInstance(Context context0, Presenter manualContract$Presenter0) {
    }

    public static void lambda$uFyjXkIWi4oTulHJQI6tIG7rJwA(SetHomePointHelper setHomePointHelper0, DialogInterface dialogInterface0) {
        setHomePointHelper0.Kkkkkkk(dialogInterface0);
    }

    public static void release() {
    }
}

