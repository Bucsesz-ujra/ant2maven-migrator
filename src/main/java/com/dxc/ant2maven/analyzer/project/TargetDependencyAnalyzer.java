package com.dxc.ant2maven.analyzer.project;

import com.dxc.ant2maven.migration.target.TargetGraph;
import com.dxc.ant2maven.migration.target.TargetNode;
import com.dxc.ant2maven.model.AntProject;
import com.dxc.ant2maven.model.BuildTarget;

public class TargetDependencyAnalyzer {

    public TargetGraph analyze(AntProject project) {

        TargetGraph graph = new TargetGraph();

        for (BuildTarget target : project.getTargets().values()) {

            TargetNode node = graph.getOrCreate(target.getName());

            for (String dependency : target.getDependencies()) {

                TargetNode dependencyNode = graph.getOrCreate(dependency);

                node.addDependency(dependencyNode);

            }

        }

        return graph;
    }

}