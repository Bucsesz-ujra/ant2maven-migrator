package com.dxc.ant2maven.migration.target;

import lombok.Getter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
public class TargetNode {

    private final String name;

    private final Set<TargetNode> dependencies = new LinkedHashSet<>();

    public TargetNode(String name) {
        this.name = name;
    }

    public void addDependency(TargetNode node) {
        dependencies.add(node);
    }

}