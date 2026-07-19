package com.dxc.ant2maven.ant;

import com.dxc.ant2maven.ant.xml.AntXml;
import com.dxc.ant2maven.ant.xml.AntXmlLoader;
import com.dxc.ant2maven.model.AntProject;
import com.dxc.ant2maven.model.AntProperty;
import com.dxc.ant2maven.model.BuildTarget;
import org.apache.tools.ant.Project;
import org.apache.tools.ant.ProjectHelper;
import org.apache.tools.ant.Target;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;

public class AntProjectLoader {

    private static final Logger LOG =
            LoggerFactory.getLogger(AntProjectLoader.class);

    public AntProject load(File buildFile) throws Exception {

        LOG.info("Loading build file {}", buildFile);

        Project antProject = new Project();
        antProject.init();

        ProjectHelper.configureProject(antProject, buildFile);

        AntProject project = new AntProject();

        AntXmlLoader xmlLoader = new AntXmlLoader();
        AntXml xml = xmlLoader.load(buildFile);

        project.setXml(xml);

        LOG.info("Ant project loaded successfully");
        LOG.info("References:");

        antProject.getReferences().forEach((k, v) ->
                LOG.info("{} -> {}", k, v.getClass().getName()));

        project.setBuildFile(buildFile);
        project.setDefaultTarget(antProject.getDefaultTarget());
        project.setAntProject(antProject);

        // Properties
        for (Map.Entry<String, Object> entry : antProject.getProperties().entrySet()) {

            AntProperty property = new AntProperty();

            property.setName(entry.getKey());
            property.setValue(String.valueOf(entry.getValue()));

            project.addProperty(property.getName(), property);
        }

        // Targets
        Hashtable<String, Target> targets = antProject.getTargets();

        for (Target target : targets.values()) {

            BuildTarget buildTarget = new BuildTarget();

            String name = target.getName();

            if (name == null || name.isBlank()) {
                continue;
            }

            buildTarget.setName(target.getName());
            buildTarget.setDescription(target.getDescription());

            Enumeration<String> deps = target.getDependencies();

            while (deps.hasMoreElements()) {
                buildTarget.getDependencies().add(deps.nextElement());
            }

            project.addTarget(buildTarget.getName(), buildTarget);
        }

        return project;
    }
}