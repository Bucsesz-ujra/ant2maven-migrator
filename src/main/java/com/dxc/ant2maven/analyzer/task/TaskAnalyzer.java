package com.dxc.ant2maven.analyzer.task;

import com.dxc.ant2maven.analyzer.Analyzer;
import com.dxc.ant2maven.model.BuildTask;
import com.dxc.ant2maven.migration.MigrationModel;

public interface TaskAnalyzer extends Analyzer {

    String getTaskName();

    void analyze(BuildTask task, MigrationModel model);
}
