package com.dxc.ant2maven.migration.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PluginMapping {

    private String plugin;

    private String goal;

    private boolean supported;

    private int confidence;

    private String notes;
}