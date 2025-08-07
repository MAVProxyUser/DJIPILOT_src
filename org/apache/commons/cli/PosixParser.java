package org.apache.commons.cli;

import java.util.Iterator;
import java.util.List;

public class PosixParser extends Parser {
    private Option currentOption;
    private boolean eatTheRest;
    private Options options;
    private List tokens;

    protected void burstToken(String s, boolean z) {
        int v = 1;
        while(v < s.length()) {
            String s1 = String.valueOf(s.charAt(v));
            if(this.options.hasOption(s1)) {
                this.tokens.add("-" + s1);
                this.currentOption = this.options.getOption(s1);
                if((this.currentOption.hasArg()) && s.length() != v + 1) {
                    this.tokens.add(s.substring(v + 1));
                    return;
                }
                ++v;
                continue;
            }
            if(z) {
                this.processNonOptionToken(s.substring(v), true);
                return;
            }
            this.tokens.add(s);
            return;
        }
    }

    @Override  // org.apache.commons.cli.Parser
    protected String[] flatten(Options options0, String[] arr_s, boolean z) {
    }

    private void gobble(Iterator iterator0) {
    }

    private void init() {
        this.eatTheRest = false;
        this.tokens.clear();
    }

    private void processNonOptionToken(String s, boolean z) {
    }

    private void processOptionToken(String s, boolean z) {
        if((z) && !this.options.hasOption(s)) {
            this.eatTheRest = true;
        }
        if(this.options.hasOption(s)) {
            this.currentOption = this.options.getOption(s);
        }
        this.tokens.add(s);
    }
}

