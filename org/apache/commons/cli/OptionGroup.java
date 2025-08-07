package org.apache.commons.cli;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;

public class OptionGroup implements Serializable {
    private Map optionMap;
    private boolean required;
    private String selected;
    private static final long serialVersionUID;

    public OptionGroup addOption(Option option0) {
    }

    public Collection getNames() {
    }

    public Collection getOptions() {
    }

    public String getSelected() {
    }

    public boolean isRequired() {
        return this.required;
    }

    public void setRequired(boolean z) {
    }

    public void setSelected(Option option0) throws AlreadySelectedException {
        if(this.selected != null && !this.selected.equals(option0.getOpt())) {
            throw new AlreadySelectedException(this, option0);
        }
        this.selected = option0.getOpt();
    }

    @Override
    public String toString() {
    }
}

