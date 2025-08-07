package dji.pilot.flyunlimit;

import dji.common.DJIFlyForbidError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.forbid.util.FlyforbidUtils;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.midware.data.model.P3.DataWhiteListNewRequestLicense;
import dji.midware.interfaces.DJIDataCallBack;
import dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks.CompletionCallbackWith;
import java.util.ArrayList;
import java.util.List;

public class UnlockV3Impl extends UnlockCompatFcAbstraction {
    private boolean jAU;
    private List lzk;

    @Override  // dji.pilot.flyunlimit.UnlockCompatFcAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0) {
        this.jAU = true;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, flyfrbCommonCallbacks$CompletionCallbackWith0, new ArrayList());
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnlockV3Impl unlockV3Impl0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnlockV3Impl unlockV3Impl0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0, List list0) {
        if(!this.jAU) {
            return;
        }
        DataWhiteListNewRequestLicense dataWhiteListNewRequestLicense0 = new DataWhiteListNewRequestLicense();
        dataWhiteListNewRequestLicense0.PZ(v).start(new DJIDataCallBack(dataWhiteListNewRequestLicense0, list0, v, flyfrbCommonCallbacks$CompletionCallbackWith0) {
            final CompletionCallbackWith jBd;
            final UnlockV3Impl lzl;
            final DataWhiteListNewRequestLicense lzm;
            final List lzn;
            final int val$index;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                if(this.jBd != null) {
                    NFZLogUtil.savedLOGE(("v3 requestLicensesStep fail: " + ccode0));
                    DJIFlyForbidError dJIFlyForbidError0 = FlyforbidUtils.getDJIFlyForbidError(ccode0);
                    this.jBd.onFailure(dJIFlyForbidError0);
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnlockV3Impl unlockV3Impl0, int v, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0, List list0) {
    }

    @Override  // dji.pilot.flyunlimit.UnlockCompatFcAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0) {

        class dji.pilot.flyunlimit.UnlockV3Impl.1 implements DJIDataCallBack {
            final CompletionCallbackWith jBd;
            final UnlockV3Impl lzl;

            dji.pilot.flyunlimit.UnlockV3Impl.1(UnlockV3Impl unlockV3Impl0, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.pilot.flyunlimit.UnlockCompatFcAbstraction
    public void onDestroy() {
    }
}

