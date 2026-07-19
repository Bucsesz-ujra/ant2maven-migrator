package com.dxc.ant2maven.analyzer.project;

import com.dxc.ant2maven.analyzer.task.TaskAnalyzer;
import com.dxc.ant2maven.model.AntProject;
import com.dxc.ant2maven.migration.MigrationModel;

public interface ProjectAnalyzer extends TaskAnalyzer {

    void analyze(AntProject project, MigrationModel model);
}
