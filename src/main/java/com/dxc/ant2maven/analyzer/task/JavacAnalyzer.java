package com.dxc.ant2maven.analyzer.task;

import com.dxc.ant2maven.analyzer.AbstractTaskAnalyzer;
import com.dxc.ant2maven.model.BuildTask;
import com.dxc.ant2maven.migration.MigrationModel;

public class JavacAnalyzer extends AbstractTaskAnalyzer {

    @Override
    protected String getSupportedTask() {
        return "javac";
    }

    @Override
    public void analyze(BuildTask task,
                        MigrationModel model) {

        ;
    }
}
