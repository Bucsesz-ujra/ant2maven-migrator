package com.dxc.ant2maven.analyzer.project;

import com.dxc.ant2maven.analyzer.Analyzer;
import com.dxc.ant2maven.model.AntProject;
import com.dxc.ant2maven.migration.MigrationModel;

public class PathAnalyzer implements Analyzer {

    @Override
    public void analyze(AntProject antProject, MigrationModel model) {

        collectSourceDirectories(antProject, model);
        collectResourceDirectories(antProject, model);
    }

    private void collectSourceDirectories(AntProject antProject,
                                          MigrationModel model) {

        antProject.getSourceDirectories()
                .forEach(model.getSourceDirectories()::add);
    }

    private void collectResourceDirectories(AntProject antProject,
                                            MigrationModel model) {

        antProject.getResourceDirectories()
                .forEach(model.getResourceDirectories()::add);
    }
}