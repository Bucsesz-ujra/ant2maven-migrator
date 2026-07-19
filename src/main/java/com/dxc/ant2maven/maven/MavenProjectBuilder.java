package com.dxc.ant2maven.maven;

import com.dxc.ant2maven.migration.model.MigrationReport;
import com.dxc.ant2maven.model.AntProject;

public class MavenProjectBuilder {

    public MavenProject build(
            AntProject antProject,
            MigrationReport report) {

        MavenProject project = new MavenProject();

        project.setArtifactId(
                antProject.getAntProject().getName());

        project.setPackaging("jar");

        project.setGroupId("TODO");

        for (String plugin : report.getRequiredPlugins()) {

            MavenPlugin mp = new MavenPlugin();

            mp.setArtifactId(plugin);

            switch (plugin) {

                case "maven-compiler-plugin" -> {
                    mp.setGroupId("org.apache.maven.plugins");
                    mp.setVersion("3.13.0");
                    mp.setGoal("compile");
                }

                case "maven-jar-plugin" -> {
                    mp.setGroupId("org.apache.maven.plugins");
                    mp.setVersion("3.4.2");
                    mp.setGoal("jar");
                }

                case "maven-war-plugin" -> {
                    mp.setGroupId("org.apache.maven.plugins");
                    mp.setVersion("3.4.0");
                    mp.setGoal("war");
                }

                case "maven-resources-plugin" -> {
                    mp.setGroupId("org.apache.maven.plugins");
                    mp.setVersion("3.3.1");
                    mp.setGoal("resources");
                }

                default -> {
                    mp.setGroupId("UNKNOWN");
                    mp.setVersion("");
                }
            }

            project.getPlugins().add(mp);
        }

        return project;
    }
}