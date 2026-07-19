package com.dxc.ant2maven.migration.target;

import lombok.Getter;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

@Getter
public class TargetGraph {

    private final Map<String, TargetNode> nodes = new LinkedHashMap<>();

    public TargetNode getOrCreate(String name) {

        return nodes.computeIfAbsent(name, TargetNode::new);

    }

    public Collection<TargetNode> getTargets() {

        return nodes.values();

    }

}