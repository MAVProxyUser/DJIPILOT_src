package dji.dbox.upgrade.p4.statemachine;

import android.content.Context;
import android.os.Message;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.interfaces.DJIUpgradeArrayListeners;
import dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener;
import dji.dbox.upgrade.p4.interfaces.UpdateUIListener;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.server.DJIUpServerManager.TarCallBack;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.dbox.upgrade.strategy.UpgradeStrategyContext;
import dji.log.DJILogHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus.DJIUpgradeCompleteReason;
import dji.tools.sm.IState;
import dji.tools.sm.State;
import dji.tools.sm.StateMachine;

public class DJIUpgradeStateMachine extends StateMachine {
    class CollectPackListFailState extends UpErrorState {
        final DJIUpgradeStateMachine jai;

        private CollectPackListFailState() {
        }

        CollectPackListFailState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpErrorState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpErrorState
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpErrorState
        public boolean processMessage(Message message0) {
        }
    }

    class CollectPackListState extends ConnectedP4State {
        final DJIUpgradeStateMachine jai;

        private CollectPackListState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        CollectPackListState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void enter() {
            super.enter();
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public boolean processMessage(Message message0) {
        }
    }

    class ConnectedOtherState extends MyState {
        final DJIUpgradeStateMachine jai;

        private ConnectedOtherState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        ConnectedOtherState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$MyState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$MyState
        public void exit() {
            super.exit();
        }

        @Override  // dji.tools.sm.State
        public boolean processMessage(Message message0) {
        }
    }

    class ConnectedP4State extends MyState {
        final DJIUpgradeStateMachine jai;

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$MyState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$MyState
        public void exit() {
            super.exit();
        }

        @Override  // dji.tools.sm.State
        public boolean processMessage(Message message0) {
        }
    }

    class DisConnectedState extends MyState {
        final DJIUpgradeStateMachine jai;

        private DisConnectedState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        DisConnectedState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$MyState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$MyState
        public void exit() {
        }

        @Override  // dji.tools.sm.State
        public boolean processMessage(Message message0) {
        }
    }

    class DownloadState extends ConnectedP4State {
        final DJIUpgradeStateMachine jai;

        private DownloadState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        DownloadState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public boolean processMessage(Message message0) {
            switch(message0.what) {
                case 14: 
                case 15: 
                case 16: {
                    return true;
                }
                default: {
                    return super.processMessage(message0);
                }
            }
        }
    }

    class ListenProgressState extends UpDoingState {
        final DJIUpgradeStateMachine jai;

        private ListenProgressState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        ListenProgressState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpDoingState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpDoingState
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpDoingState
        public boolean processMessage(Message message0) {
        }
    }

    class MyState extends State {
        final DJIUpgradeStateMachine jai;

        MyState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        @Override  // dji.tools.sm.State
        public void enter() {
            super.enter();
            if(DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jai) != null) {
                DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jai).update(this.getClass().getSimpleName());
            }
            DJILogHelper.getInstance().LOGI(DJIUpgradeStateMachine.cQC(), "enter " + this.getClass().getSimpleName());
        }

        @Override  // dji.tools.sm.State
        public void exit() {
        }
    }

    class ProgressFailState extends UpErrorState {
        final DJIUpgradeStateMachine jai;

        private ProgressFailState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        ProgressFailState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpErrorState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpErrorState
        public void exit() {
            super.exit();
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpErrorState
        public boolean processMessage(Message message0) {
            if(message0.what == 0) {
                DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwww(this.jai).pp(true);
                this.jai.transitionTo(DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwww(this.jai));
                this.jai.sendMessage(20);
            }
            return super.processMessage(message0);
        }
    }

    class UpDoingState extends ConnectedP4State {
        final DJIUpgradeStateMachine jai;

        UpDoingState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public boolean processMessage(Message message0) {
        }
    }

    class UpDownloadState extends ConnectedP4State {
        final DJIUpgradeStateMachine jai;

        UpDownloadState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public boolean processMessage(Message message0) {
        }
    }

    class UpErrorState extends ConnectedP4State {
        final DJIUpgradeStateMachine jai;

        UpErrorState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public boolean processMessage(Message message0) {
        }
    }

    class UpOverState extends ConnectedP4State {
        final DJIUpgradeStateMachine jai;

        private UpOverState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        UpOverState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void enter() {
            super.enter();
            DJIUpStatus dJIUpStatus0 = DJIUpStatusHelper.cRr();
            if(dJIUpStatus0 != null) {
                dJIUpStatus0.kT(false);
            }
            if(DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jai) != null) {
                DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jai).onUpgradeComplete();
            }
            DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jai, 11);
            if((DJIUpStatusHelper.Gi()) && !true) {
                return;
            }
            this.jai.sendMessageDelayed(11, 5000L);
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public boolean processMessage(Message message0) {
            if(message0.what == 11) {
                CollectPackListState dJIUpgradeStateMachine$CollectPackListState0 = DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jai);
                this.jai.transitionTo(dJIUpgradeStateMachine$CollectPackListState0);
                this.jai.sendMessage(11);
            }
            return super.processMessage(message0);
        }
    }

    class UpReadyState extends ConnectedP4State {
        final DJIUpgradeStateMachine jai;

        private UpReadyState() {
        }

        UpReadyState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void enter() {
            super.enter();
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$ConnectedP4State
        public boolean processMessage(Message message0) {
        }
    }

    class UploadFailEnterState extends UploadFailState {
        final DJIUpgradeStateMachine jai;

        private UploadFailEnterState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        UploadFailEnterState(dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public void exit() {
            super.exit();
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public boolean processMessage(Message message0) {
        }
    }

    class UploadFailInitState extends UploadFailState {
        final DJIUpgradeStateMachine jai;

        private UploadFailInitState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        UploadFailInitState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public boolean processMessage(Message message0) {
        }
    }

    class UploadFailPreTranState extends UploadFailState {
        final DJIUpgradeStateMachine jai;

        private UploadFailPreTranState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        UploadFailPreTranState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public boolean processMessage(Message message0) {
        }
    }

    class UploadFailQuitState extends UploadFailState {
        final DJIUpgradeStateMachine jai;

        private UploadFailQuitState() {
        }

        UploadFailQuitState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public boolean processMessage(Message message0) {
        }
    }

    class UploadFailState extends UpErrorState {
        final DJIUpgradeStateMachine jai;

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpErrorState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpErrorState
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpErrorState
        public boolean processMessage(Message message0) {
            return super.processMessage(message0);
        }
    }

    class UploadFailTraningState extends UploadFailState {
        final DJIUpgradeStateMachine jai;

        private UploadFailTraningState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        UploadFailTraningState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UploadFailState
        public boolean processMessage(Message message0) {
        }
    }

    class UploadState extends UpDoingState {
        final DJIUpgradeStateMachine jai;

        private UploadState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        UploadState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpDoingState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpDoingState
        public void exit() {
            super.exit();
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpDoingState
        public boolean processMessage(Message message0) {
        }
    }

    class ZipFailState extends UpErrorState {
        final DJIUpgradeStateMachine jai;

        private ZipFailState() {
        }

        ZipFailState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpErrorState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpErrorState
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpErrorState
        public boolean processMessage(Message message0) {
        }
    }

    class ZipState extends UpDoingState {
        final DJIUpgradeStateMachine jai;

        private ZipState(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        }

        ZipState(DJIUpgradeStateMachine dJIUpgradeStateMachine0, dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 dJIUpgradeStateMachine$10) {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpDoingState
        public void enter() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpDoingState
        public void exit() {
        }

        @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine$UpDoingState
        public boolean processMessage(Message message0) {
            switch(message0.what) {
                case 17: {
                    if(DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jai) != null) {
                        DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jai).onZipStart();
                    }
                    DJIUpTarManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new TarCallBack() {
                        final ZipState jaj;

                        @Override  // dji.dbox.upgrade.p4.server.DJIUpServerManager$TarCallBack
                        public void GU() {
                        }

                        @Override  // dji.dbox.upgrade.p4.server.DJIUpServerManager$TarCallBack
                        public void onSuccess() {
                        }

                        @Override  // dji.dbox.upgrade.p4.server.DJIUpServerManager$TarCallBack
                        public void onZipProgress(int v) {
                        }
                    });
                    return true;
                }
                case 18: {
                    this.jai.transitionTo(DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwww(this.jai));
                    return true;
                }
                case 19: {
                    DJIUpConstants.LOGD(DJIUpgradeStateMachine.cQC(), "MSG_ZipComplete");
                    if(DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jai) != null) {
                        DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jai).onZipComplete();
                    }
                    this.jai.transitionTo(DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwww(this.jai));
                    Message message1 = this.jai.obtainMessage(20, 1, 0);
                    this.jai.sendMessage(20, message1);
                    return true;
                }
                case 1000: {
                    return true;
                }
                case 1001: {
                    if(DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jai) != null) {
                        DJIUpgradeStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jai).onZipProgress(message0.arg1);
                    }
                    return true;
                }
                default: {
                    return super.processMessage(message0);
                }
            }
        }
    }

    private static final int MSG_DISCONNECTED;
    private static final String TAG;
    private Context context;
    private UpgradeStrategyContext iYJ;
    private static final int iZA;
    private static final int iZB;
    private static final int iZC;
    private static final int iZD;
    private static final int iZE;
    private static final int iZF;
    private static final int iZG;
    private static final int iZH;
    private static final int iZI;
    private static final int iZJ;
    private static final int iZK;
    private static final int iZL;
    private static final int iZM;
    private static final int iZN;
    private static final int iZO;
    private static final int iZP;
    private static final int iZQ;
    private static final int iZR;
    private static final int iZS;
    private static final int iZT;
    private static final int iZU;
    private static final int iZV;
    private static final int iZW;
    private static final int iZX;
    private static final int iZY;
    private static final int iZZ;
    private DJIUpUploadManager iZa;
    private UpdateUIListener iZb;
    private DJIUpgradeArrayListeners iZc;
    private ConnectedP4State iZd;
    private DisConnectedState iZe;
    private ConnectedOtherState iZf;
    private UpReadyState iZg;
    private UpDoingState iZh;
    private UpOverState iZi;
    private UpErrorState iZj;
    private CollectPackListState iZk;
    private DownloadState iZl;
    private ZipState iZm;
    private UploadState iZn;
    private ListenProgressState iZo;
    private CollectPackListFailState iZp;
    private ZipFailState iZq;
    private UploadFailState iZr;
    private ProgressFailState iZs;
    private UploadFailInitState iZt;
    private UploadFailEnterState iZu;
    private UploadFailPreTranState iZv;
    private UploadFailTraningState iZw;
    private UploadFailQuitState iZx;
    private DJIUpProgressManager iZy;
    private int iZz;
    private static final int jaa;
    private static final int jab;
    private static final int jac;
    private static final int jad;
    private static final int jae;
    private Ccode jaf;
    private Ccode jag;
    private boolean jah;

    static {
        DJIUpgradeStateMachine.TAG = DJIUpgradeStateMachine.class.getSimpleName();
    }

    private DJIUpgradeStateMachine() {
    }

    DJIUpgradeStateMachine(Context context0, UpgradeStrategyContext upgradeStrategyContext0) {
    }

    void Kkkk(String s, int v) {
    }

    static Ccode Wwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static Ccode Wwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static ZipState Wwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static UpOverState Wwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static ProgressFailState Wwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static int Wwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static UploadFailQuitState Wwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static UploadFailTraningState Wwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        return dJIUpgradeStateMachine0.iZw;
    }

    static UploadFailPreTranState Wwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static UploadFailEnterState Wwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static UploadFailInitState Wwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static DJIUpUploadManager Wwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static UploadState Wwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static ZipFailState Wwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static ListenProgressState Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
        return dJIUpgradeStateMachine0.iZo;
    }

    static DownloadState Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static CollectPackListFailState Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static UpgradeStrategyContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static DJIUpgradeArrayListeners Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static DisConnectedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Ccode ccode0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeCompleteReason dataCommonGetPushUpgradeStatus$DJIUpgradeCompleteReason0) {
    }

    static ConnectedOtherState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Ccode ccode0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeCompleteReason dataCommonGetPushUpgradeStatus$DJIUpgradeCompleteReason0) {
        IState iState0 = this.cQB();
        DJIUpConstants.LOGD("DJIUpgradeStateMachine", "listenProgressComplete state=" + iState0.getName());
        ListenProgressState dJIUpgradeStateMachine$ListenProgressState0 = this.iZo;
        if(iState0 != dJIUpgradeStateMachine$ListenProgressState0) {
            this.transitionTo(dJIUpgradeStateMachine$ListenProgressState0);
            this.sendMessage(24, dataCommonGetPushUpgradeStatus$DJIUpgradeCompleteReason0);
        }
        this.sendMessage(24, dataCommonGetPushUpgradeStatus$DJIUpgradeCompleteReason0);
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0, int v) {
    }

    static CollectPackListState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static Ccode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0, Ccode ccode0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeListener dJIUpgradeListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Ccode ccode0) {
        this.sendMessage(102, ccode0);
    }

    static UpdateUIListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static DJIUpUploadManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0, DJIUpUploadManager dJIUpUploadManager0) {
    }

    static Ccode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0, Ccode ccode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeStateMachine dJIUpgradeStateMachine0, String s) {
        dJIUpgradeStateMachine0.onCollectFail(s);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeListener dJIUpgradeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateUIListener updateUIListener0) {
        this.iZb = updateUIListener0;
    }

    void bGg() {
    }

    public void cOc() {
    }

    void cOe() {
    }

    protected void cPL() {
    }

    public void cQA() {
        DJIUpProgressManager dJIUpProgressManager0 = this.iZy;
        if(dJIUpProgressManager0 != null) {
            dJIUpProgressManager0.cancelTimer();
        }
    }

    private IState cQB() {
    }

    static String cQC() {
        return DJIUpgradeStateMachine.TAG;
    }

    public void cQf() {
    }

    public void cQl() {
        DJIUpgradeArrayListeners dJIUpgradeArrayListeners0 = this.iZc;
        if(dJIUpgradeArrayListeners0 != null) {
            dJIUpgradeArrayListeners0.onCollectProductTypeStart();
        }
    }

    protected void cQm() {
    }

    void cQn() {
        IState iState0 = this.cQB();
        if(iState0 != this.iZl && iState0 != this.iZm && iState0 != this.iZn && iState0 != this.iZo) {
            this.sendMessage(1);
        }
    }

    protected void cQo() {
    }

    public void cQp() {
    }

    public void cQq() {
        this.sendMessage(40);
    }

    public void cQr() {
    }

    public void cQs() {
    }

    protected void cQt() {
    }

    protected void cQu() {
        this.sendMessage(19);
    }

    void cQv() {
    }

    void cQw() {
    }

    void cQx() {
    }

    void cQy() {
    }

    void cQz() {
    }

    public Context getContext() {
    }

    public boolean isUpgrading() {
    }

    public boolean isUploading() {
    }

    private void onCollectFail(String s) {
    }

    void pr(boolean z) {
    }

    @Override  // dji.tools.sm.StateMachine
    public void start() {
        super.start();
        if(this.iZc == null) {
            this.iZc = new DJIUpgradeArrayListeners();
        }
        if(this.iZy == null) {
            this.iZy = new DJIUpProgressManager(this);
        }
    }

    void tB(String s) {
        DJIUpConstants.LOGE(DJIUpgradeStateMachine.TAG, "re collectPackList reason：" + s);
        IState iState0 = this.cQB();
        if(iState0 != this.iZl && iState0 != this.iZm && iState0 != this.iZn && iState0 != this.iZo) {
            CollectPackListState dJIUpgradeStateMachine$CollectPackListState0 = this.iZk;
            if(iState0 != dJIUpgradeStateMachine$CollectPackListState0) {
                this.transitionTo(dJIUpgradeStateMachine$CollectPackListState0);
            }
            this.sendMessage(1000);
            this.sendMessage(11);
            return;
        }
        DJIUpConstants.LOGE(DJIUpgradeStateMachine.TAG, "re collectPackList failed state=" + iState0);
    }

    void uploadComplete() {
    }

    class dji.dbox.upgrade.p4.statemachine.DJIUpgradeStateMachine.1 {
    }

}

