package com.dxc.ant2maven.migration;

import java.util.ArrayList;
import java.util.List;

public class MigrationModel {

    private final List<String> sourceDirectories = new ArrayList<>();
    private final List<String> resourceDirectories = new ArrayList<>();

    private final List<DependencyCandidate> dependencies = new ArrayList<>();
    private final List<PluginCandidate> plugins = new ArrayList<>();

    private final List<MigrationIssue> issues = new ArrayList<>();

    public List<String> getSourceDirectories() {
        return sourceDirectories;
    }

    public List<String> getResourceDirectories() {
        return resourceDirectories;
    }

    public List<DependencyCandidate> getDependencies() {
        return dependencies;
    }

    public List<PluginCandidate> getPlugins() {
        return plugins;
    }

    public List<MigrationIssue> getIssues() {
        return issues;
    }
}