package com.dxc.ant2maven.analyzer;

import com.dxc.ant2maven.analyzer.project.ProjectAnalyzer;
import com.dxc.ant2maven.analyzer.task.TaskAnalyzer;
import com.dxc.ant2maven.model.AntProject;
import com.dxc.ant2maven.model.BuildTarget;
import com.dxc.ant2maven.model.BuildTask;
import com.dxc.ant2maven.migration.MigrationModel;

import java.util.List;
import java.util.Map;

public class AnalysisPipeline {

    List<ProjectAnalyzer> projectAnalyzers;
    Map<String, TaskAnalyzer> taskAnalyzers;

    public AnalysisPipeline(List<ProjectAnalyzer> projectAnalyzerList, Map<String, TaskAnalyzer> taskAnalyzerMap) {
        this.projectAnalyzers = projectAnalyzerList;
        this.taskAnalyzers = taskAnalyzerMap;
    }

    public MigrationModel analyze(AntProject antProject) {

        MigrationModel model = new MigrationModel();

        // project-level analysis
        for (ProjectAnalyzer analyzer : projectAnalyzers) {
            analyzer.analyze(project, model);
        }

        // task-level analysis
        for (BuildTarget target : project.getTargets().values()) {

            for (BuildTask task : target.getTasks()) {

                TaskAnalyzer analyzer =
                        taskAnalyzers.get(task.getType());

                if (analyzer != null) {
                    analyzer.analyze(task, model);
                }
            }
        }
    }
}
