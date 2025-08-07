package dji.internal.sdkagent;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SDKAgentEventIDMap {
    public class KeyList {
        public List jMh;
        public List jMi;
        final SDKAgentEventIDMap jMj;

        public KeyList() {
            this.jMh = new ArrayList();
            this.jMi = new ArrayList();
        }
    }

    public class SDKAgentEvent {
        public int index;
        final SDKAgentEventIDMap jMj;
        public String name;

        public SDKAgentEvent(SDKAgentEventIDMap sDKAgentEventIDMap0) {
        }
    }

    public String file;
    public Map jMg;
    public String version;

    public static SDKAgentEventIDMap O00(byte[] arr_b) {
    }
}

