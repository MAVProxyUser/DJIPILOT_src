package org.apache.commons.net.nntp;

import java.util.HashMap;
import java.util.List;

public class Threader {
    private void buildContainer(Threadable threadable0, HashMap hashMap0) {
    }

    private ThreadContainer findRootSet(HashMap hashMap0) {
    }

    private void gatherSubjects(ThreadContainer threadContainer0) {
    }

    private void pruneEmptyContainers(ThreadContainer threadContainer0) {
        ThreadContainer threadContainer1 = threadContainer0.child;
        ThreadContainer threadContainer2 = threadContainer1.next;
        ThreadContainer threadContainer3 = null;
        while(threadContainer1 != null) {
            if(threadContainer1.threadable != null || threadContainer1.child != null) {
                if(threadContainer1.threadable == null && threadContainer1.child != null && (threadContainer1.parent != null || threadContainer1.child.next == null)) {
                    threadContainer2 = threadContainer1.child;
                    if(threadContainer3 == null) {
                        threadContainer0.child = threadContainer2;
                    }
                    else {
                        threadContainer3.next = threadContainer2;
                    }
                    ThreadContainer threadContainer4;
                    for(threadContainer4 = threadContainer2; threadContainer4.next != null; threadContainer4 = threadContainer4.next) {
                        threadContainer4.parent = threadContainer1.parent;
                    }
                    threadContainer4.parent = threadContainer1.parent;
                    threadContainer4.next = threadContainer1.next;
                }
                else {
                    if(threadContainer1.child != null) {
                        this.pruneEmptyContainers(threadContainer1);
                    }
                    threadContainer3 = threadContainer1;
                }
            }
            else if(threadContainer3 == null) {
                threadContainer0.child = threadContainer1.next;
            }
            else {
                threadContainer3.next = threadContainer1.next;
            }
            threadContainer1 = threadContainer2;
            if(threadContainer1 == null) {
                threadContainer2 = null;
                continue;
            }
            threadContainer2 = threadContainer1.next;
        }
    }

    public Threadable thread(Iterable iterable0) {
    }

    public Threadable thread(List list0) {
    }

    public Threadable thread(Threadable[] arr_threadable) {
    }
}

