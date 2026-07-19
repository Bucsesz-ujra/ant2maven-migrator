package com.dxc.ant2maven.analyzer.project;

import com.dxc.ant2maven.analyzer.Analyzer;
import com.dxc.ant2maven.model.AntProject;
import com.dxc.ant2maven.migration.MigrationModel;

public class ImportAnalyzer implements Analyzer {

    @Override
    public void analyze(AntProject antProject, MigrationModel model) {

        antProject.getImports()
                .forEach(model::addImportedBuild);
    }
}