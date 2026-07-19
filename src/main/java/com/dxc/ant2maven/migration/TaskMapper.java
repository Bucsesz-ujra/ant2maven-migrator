package com.dxc.ant2maven.migration;

import com.dxc.ant2maven.model.BuildTask;

import java.util.HashMap;
import java.util.Map;

public class TaskMapper {

    private final Map<String, PluginMapping> mappings = new HashMap<>();

    public TaskMapper() {

        mappings.put("javac",
                new PluginMapping(
                        "javac",
                        "maven-compiler-plugin",
                        "compile",
                        true));

        mappings.put("jar",
                new PluginMapping(
                        "jar",
                        "maven-jar-plugin",
                        "jar",
                        true));

        mappings.put("war",
                new PluginMapping(
                        "war",
                        "maven-war-plugin",
                        "war",
                        true));

        mappings.put("copy",
                new PluginMapping(
                        "copy",
                        "maven-resources-plugin",
                        "copy-resources",
                        true));

        mappings.put("jwsc",
                new PluginMapping(
                        "jwsc",
                        null,
                        null,
                        false));
    }

    public PluginMapping map(BuildTask task) {
        return mappings.getOrDefault(
                task.getName(),
                new PluginMapping(task.getName(), null, null, false));
    }
}