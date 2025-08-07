package com.dji.industry.pilot.view.diagnostics;

import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.domain.model.Diagnostics;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class MessageBoxManager implements KeyView {
    static class Holder {
        private static MessageBoxManager gKN;

        static {
        }

        static MessageBoxManager bQl() {
        }
    }

    public interface MessageBoxIconListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level arg1);

        void qr(int arg1);
    }

    public interface MessageBoxListViewListener {
        void bQf();
    }

    private static final String TAG;
    private KeyPresenter drg;
    private DJIKey dsT;
    private boolean duD;
    private List gKI;
    private Set gKJ;
    private Level gKK;
    private MessageBoxIconListener gKL;
    private MessageBoxListViewListener gKM;

    static {
        MessageBoxManager.TAG = MessageBoxManager.class.getSimpleName();
    }

    private MessageBoxManager() {
    }

    MessageBoxManager(com.dji.industry.pilot.view.diagnostics.MessageBoxManager.1 messageBoxManager$10) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0) {
        DJILog.logWriteD("MessageBoxManager", "Remove diagnostics " + diagnostics0.toString(), "MessageBoxManager");
        if(this.Wwwwwwwwwwwwwwwwwwwwwww(diagnostics0)) {
            DJILog.logWriteD("MessageBoxManager", "Filter duplicate diagnostics", "MessageBoxManager");
            return;
        }
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gKI.iterator(), diagnostics0)) {
            DJILog.logWriteD("MessageBoxManager", "Successfully removed", "MessageBoxManager");
            this.Wwwwwwwwwwwwwwwwwwwwwwww(diagnostics0);
            MessageBoxListViewListener messageBoxManager$MessageBoxListViewListener0 = this.gKM;
            if(messageBoxManager$MessageBoxListViewListener0 != null) {
                messageBoxManager$MessageBoxListViewListener0.bQf();
            }
            if(diagnostics0.apg() == this.gKK) {
                Level diagnostics$Level0 = this.bQk();
                if(diagnostics$Level0 != this.gKK) {
                    this.gKK = diagnostics$Level0;
                    MessageBoxIconListener messageBoxManager$MessageBoxIconListener0 = this.gKL;
                    if(messageBoxManager$MessageBoxIconListener0 != null) {
                        messageBoxManager$MessageBoxIconListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gKK);
                    }
                }
            }
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0) {
    }

    Diagnostics Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0) {
        List list0 = this.gKI;
        for(int v = 0; v < list0.size(); ++v) {
            Diagnostics diagnostics1 = (Diagnostics)list0.get(v);
            if(diagnostics1.getCode() == diagnostics0.getCode() && diagnostics1.getComponentIndex() == diagnostics0.getComponentIndex()) {
                return diagnostics1;
            }
        }
        return null;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterator iterator0, Diagnostics diagnostics0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageBoxIconListener messageBoxManager$MessageBoxIconListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageBoxListViewListener messageBoxManager$MessageBoxListViewListener0) {
    }

    public int bQg() {
        return this.gKI.size();
    }

    public int bQh() {
    }

    void bQi() {
    }

    void bQj() {
    }

    private Level bQk() {
    }

    public static MessageBoxManager getInstance() {
    }

    List getMessageList() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.view.diagnostics.MessageBoxManager.1 {
    }

}

