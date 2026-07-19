package com.dxc.ant2maven.migration;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PluginMapping {

    private String antTask;

    private String plugin;

    private String goal;

    private boolean supported;
}