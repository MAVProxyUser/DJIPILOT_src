package dji.midware.util;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.concurrent.TimeoutException;

public class ProcessUtils {
    static class Worker extends Thread {
        private final Process hoS;
        private Integer hoT;

        private Worker(Process process0) {
        }

        Worker(Process process0, dji.midware.util.ProcessUtils.1 processUtils$10) {
            this(process0);
        }

        static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Worker processUtils$Worker0) {
        }

        @Override
        public void run() {
        }
    }

    public static boolean Illllllllllllllllllll(String s, int v) throws UnknownHostException, IOException {
        return InetAddress.getByName(s).isReachable(v);
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, long v) throws IOException, InterruptedException, TimeoutException {
    }

    class dji.midware.util.ProcessUtils.1 {
    }

}

