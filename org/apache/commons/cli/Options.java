package org.apache.commons.cli;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class Options implements Serializable {
    private Map longOpts;
    private Map optionGroups;
    private List requiredOpts;
    private static final long serialVersionUID;
    private Map shortOpts;

    public Options addOption(String s, String s1, boolean z, String s2) {
    }

    public Options addOption(String s, boolean z, String s1) {
    }

    public Options addOption(Option option0) {
    }

    public Options addOptionGroup(OptionGroup optionGroup0) {
    }

    public Option getOption(String s) {
    }

    public OptionGroup getOptionGroup(Option option0) {
    }

    Collection getOptionGroups() {
    }

    public Collection getOptions() {
    }

    public List getRequiredOptions() {
    }

    public boolean hasOption(String s) {
        String s1 = Util.stripLeadingHyphens(s);
        return (this.shortOpts.containsKey(s1)) || (this.longOpts.containsKey(s1));
    }

    List helpOptions() {
    }

    @Override
    public String toString() {
    }
}

